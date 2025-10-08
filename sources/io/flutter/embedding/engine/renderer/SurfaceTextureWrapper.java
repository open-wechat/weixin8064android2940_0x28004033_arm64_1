package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import io.flutter.Log;

/* loaded from: classes12.dex */
public class SurfaceTextureWrapper {
    private boolean attached;
    private boolean newFrameAvailable;
    private Runnable onFrameConsumed;
    private boolean released;
    private SurfaceTexture surfaceTexture;

    public SurfaceTextureWrapper(SurfaceTexture surfaceTexture) {
        this(surfaceTexture, null);
    }

    public void attachToGLContext(int i16) {
        synchronized (this) {
            if (this.released) {
                return;
            }
            if (this.attached) {
                this.surfaceTexture.detachFromGLContext();
            }
            Log.i("SurfaceTextureWrapper", "attachToGLContext " + this.surfaceTexture);
            try {
                this.surfaceTexture.attachToGLContext(i16);
            } catch (Exception e16) {
                Log.w("SurfaceTextureWrapper", "attachToGLContext with exception: " + e16);
            }
            this.attached = true;
        }
    }

    public void detachFromGLContext() {
        synchronized (this) {
            Log.i("SurfaceTextureWrapper", "detachFromGLContext " + this.surfaceTexture);
            if (this.attached && !this.released) {
                try {
                    this.surfaceTexture.detachFromGLContext();
                } catch (Exception e16) {
                    Log.w("SurfaceTextureWrapper", "detachFromGLContext with exception " + e16);
                }
                this.attached = false;
            }
        }
    }

    public void getTransformMatrix(float[] fArr) {
        this.surfaceTexture.getTransformMatrix(fArr);
    }

    public void markDirty() {
        synchronized (this) {
            this.newFrameAvailable = true;
        }
    }

    public void release() {
        synchronized (this) {
            if (!this.released) {
                Log.i("SurfaceTextureWrapper", "release " + this.surfaceTexture);
                this.surfaceTexture.release();
                this.released = true;
                this.attached = false;
            }
        }
    }

    public boolean shouldUpdate() {
        boolean z16;
        synchronized (this) {
            z16 = this.newFrameAvailable;
        }
        return z16;
    }

    public SurfaceTexture surfaceTexture() {
        return this.surfaceTexture;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: all -> 0x002b, DONT_GENERATE, TryCatch #1 {, blocks: (B:5:0x0004, B:7:0x000a, B:9:0x0013, B:13:0x0029, B:12:0x0018), top: B:20:0x0004, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateTexImage() {
        /*
            r4 = this;
            java.lang.String r0 = "updateTexImage with exception"
            monitor-enter(r4)
            r1 = 0
            r4.newFrameAvailable = r1     // Catch: java.lang.Throwable -> L2b
            boolean r1 = r4.released     // Catch: java.lang.Throwable -> L2b
            if (r1 != 0) goto L29
            android.graphics.SurfaceTexture r1 = r4.surfaceTexture     // Catch: java.lang.Exception -> L17 java.lang.Throwable -> L2b
            r1.updateTexImage()     // Catch: java.lang.Exception -> L17 java.lang.Throwable -> L2b
            java.lang.Runnable r1 = r4.onFrameConsumed     // Catch: java.lang.Exception -> L17 java.lang.Throwable -> L2b
            if (r1 == 0) goto L29
            r1.run()     // Catch: java.lang.Exception -> L17 java.lang.Throwable -> L2b
            goto L29
        L17:
            r1 = move-exception
            java.lang.String r2 = "SurfaceTextureWrapper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            r3.append(r1)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L2b
            io.flutter.Log.e(r2, r0)     // Catch: java.lang.Throwable -> L2b
        L29:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2b
            return
        L2b:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.renderer.SurfaceTextureWrapper.updateTexImage():void");
    }

    public SurfaceTextureWrapper(SurfaceTexture surfaceTexture, Runnable runnable) {
        this.newFrameAvailable = false;
        this.surfaceTexture = surfaceTexture;
        this.released = false;
        this.onFrameConsumed = runnable;
    }
}
