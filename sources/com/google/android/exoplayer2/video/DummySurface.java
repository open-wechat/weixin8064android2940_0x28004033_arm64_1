package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;
import j9.a;
import j9.d0;
import k9.c;
import k9.d;

/* loaded from: classes13.dex */
public final class DummySurface extends Surface {

    /* renamed from: f, reason: collision with root package name */
    public static boolean f25797f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f25798g;

    /* renamed from: d, reason: collision with root package name */
    public final d f25799d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f25800e;

    public DummySurface(d dVar, SurfaceTexture surfaceTexture, boolean z16, c cVar) {
        super(surfaceTexture);
        this.f25799d = dVar;
    }

    public static synchronized boolean a(Context context) {
        if (!f25798g) {
            int i16 = d0.f278579a;
            boolean z16 = false;
            if (i16 >= 24) {
                String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                if (strEglQueryString != null && strEglQueryString.contains("EGL_EXT_protected_content") && !(i16 == 24 && "samsung".equals(d0.f278581c)) && (i16 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance"))) {
                    z16 = true;
                }
            }
            f25797f = z16;
            f25798g = true;
        }
        return f25797f;
    }

    public static DummySurface b(Context context, boolean z16) {
        if (d0.f278579a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
        boolean z17 = false;
        a.d(!z16 || a(context));
        d dVar = new d();
        dVar.start();
        dVar.f287729h = new Handler(dVar.getLooper(), dVar);
        synchronized (dVar) {
            dVar.f287729h.obtainMessage(1, z16 ? 1 : 0, 0).sendToTarget();
            while (dVar.f287733o == null && dVar.f287732n == null && dVar.f287731m == null) {
                try {
                    dVar.wait();
                } catch (InterruptedException unused) {
                    z17 = true;
                }
            }
        }
        if (z17) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = dVar.f287732n;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = dVar.f287731m;
        if (error == null) {
            return dVar.f287733o;
        }
        throw error;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f25799d) {
            if (!this.f25800e) {
                this.f25799d.f287729h.sendEmptyMessage(3);
                this.f25800e = true;
            }
        }
    }
}
