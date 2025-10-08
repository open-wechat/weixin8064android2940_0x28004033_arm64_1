package wl0;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public final class c implements Camera.AutoFocusCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f393326d;

    public c(d dVar) {
        this.f393326d = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // android.hardware.Camera.AutoFocusCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onAutoFocus(boolean r3, android.hardware.Camera r4) {
        /*
            r2 = this;
            wl0.d r3 = r2.f393326d
            r3.getClass()
            r4 = 0
            vn.h r0 = r3.f393327e     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L14
            vn.d1 r0 = r0.f384825a     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L14
            boolean r0 = r0.f384766c     // Catch: java.lang.Exception -> L47
            r1 = 1
            if (r0 != r1) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            if (r1 != 0) goto L4e
            vn.h r0 = r3.f393327e     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L24
            vn.d1 r0 = r0.f384825a     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L24
            android.hardware.Camera$Parameters r0 = r0.c()     // Catch: java.lang.Exception -> L47
            goto L25
        L24:
            r0 = r4
        L25:
            if (r0 == 0) goto L2c
            java.lang.String r1 = r0.getFocusMode()     // Catch: java.lang.Exception -> L47
            goto L2d
        L2c:
            r1 = r4
        L2d:
            if (r1 == 0) goto L4e
            java.lang.String r1 = r3.f393328f     // Catch: java.lang.Exception -> L47
            if (r1 == 0) goto L4e
            r0.setFocusMode(r1)     // Catch: java.lang.Exception -> L47
            r3.f393328f = r4     // Catch: java.lang.Exception -> L47
            vn.h r3 = r3.f393327e     // Catch: java.lang.Exception -> L47
            if (r3 == 0) goto L3f
            vn.d1 r3 = r3.f384825a     // Catch: java.lang.Exception -> L47
            goto L40
        L3f:
            r3 = r4
        L40:
            if (r3 != 0) goto L43
            goto L4e
        L43:
            r3.f(r0)     // Catch: java.lang.Exception -> L47
            goto L4e
        L47:
            java.lang.String r3 = "MicroMsg.Camera.Camera1FocusHelper"
            java.lang.String r0 = "auto focus return while camera is release"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r4)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.c.onAutoFocus(boolean, android.hardware.Camera):void");
    }
}
