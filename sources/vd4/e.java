package vd4;

import android.media.ImageReader;

/* loaded from: classes13.dex */
public final class e implements ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f381008d;

    public e(h hVar) {
        this.f381008d = hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // android.media.ImageReader.OnImageAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onImageAvailable(android.media.ImageReader r8) {
        /*
            r7 = this;
            vd4.h r0 = r7.f381008d
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.f381065f
            boolean r1 = r1.get()
            r2 = 0
            java.lang.String r3 = "MicroMsg.EncodeWindowSurfaceRenderer"
            if (r1 == 0) goto L13
            java.lang.String r8 = "current is release .not allow to acquireLatestImage"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r8, r2)
            return
        L13:
            android.media.Image r8 = r8.acquireLatestImage()
            if (r8 == 0) goto L3d
            nd4.c0 r1 = nd4.c0.f310397a     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L38
            java.nio.ByteBuffer r1 = r1.a(r8)     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L38
            int r4 = r8.getWidth()     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L38
            int r5 = r8.getHeight()     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L38
            r6 = 0
            vd4.h.o(r0, r1, r4, r5, r6)     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L38
            goto L3d
        L2c:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L38
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)     // Catch: java.lang.Throwable -> L38
        L34:
            r8.close()
            goto L40
        L38:
            r0 = move-exception
            r8.close()
            throw r0
        L3d:
            if (r8 == 0) goto L40
            goto L34
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vd4.e.onImageAvailable(android.media.ImageReader):void");
    }
}
