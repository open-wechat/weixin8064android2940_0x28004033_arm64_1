package p41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.appbrand.utils.f4;

/* loaded from: classes8.dex */
public class e implements f4 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandCameraView f324147a;

    public e(AppBrandCameraView appBrandCameraView) {
        this.f324147a = appBrandCameraView;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0033 A[RETURN] */
    @Override // com.tencent.mm.plugin.appbrand.utils.f4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.plugin.appbrand.utils.e4 r5, com.tencent.mm.plugin.appbrand.utils.e4 r6) {
        /*
            r4 = this;
            int r5 = com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView.f75648x0
            com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView r5 = r4.f324147a
            android.content.Context r0 = r5.getContext()
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r1 = "accelerometer_rotation"
            r2 = 0
            int r0 = android.provider.Settings.System.getInt(r0, r1, r2)
            r1 = 1
            if (r0 != 0) goto L18
            r0 = r1
            goto L19
        L18:
            r0 = r2
        L19:
            if (r0 == 0) goto L34
            android.content.Context r0 = r5.f75650d
            boolean r3 = r0 instanceof android.app.Activity
            if (r3 != 0) goto L22
            goto L30
        L22:
            android.app.Activity r0 = (android.app.Activity) r0
            int r3 = r0.getRequestedOrientation()
            if (r3 == 0) goto L30
            int r0 = r0.getRequestedOrientation()
            if (r0 != r1) goto L31
        L30:
            r2 = r1
        L31:
            if (r2 == 0) goto L34
            return
        L34:
            com.tencent.mm.plugin.appbrand.utils.e4 r0 = com.tencent.mm.plugin.appbrand.utils.e4.LANDSCAPE
            com.tencent.mm.plugin.appbrand.utils.e4 r1 = com.tencent.mm.plugin.appbrand.utils.e4.REVERSE_LANDSCAPE
            if (r6 != r0) goto L43
            com.tencent.mm.plugin.appbrand.utils.e4 r2 = r5.U
            if (r2 != r1) goto L43
            r5.U = r6
            com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView.d(r5)
        L43:
            if (r6 != r1) goto L4e
            com.tencent.mm.plugin.appbrand.utils.e4 r1 = r5.U
            if (r1 != r0) goto L4e
            r5.U = r6
            com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView.d(r5)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p41.e.a(com.tencent.mm.plugin.appbrand.utils.e4, com.tencent.mm.plugin.appbrand.utils.e4):void");
    }
}
