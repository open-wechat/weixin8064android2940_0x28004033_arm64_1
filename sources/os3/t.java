package os3;

import android.os.Bundle;
import yb0.r2;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f322163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f322164e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r2 f322165f;

    public t(Bundle bundle, com.tencent.mm.plugin.webview.permission.v vVar, r2 r2Var) {
        this.f322163d = bundle;
        this.f322164e = vVar;
        this.f322165f = r2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000f, B:6:0x0018, B:9:0x001d, B:11:0x0026, B:10:0x0021), top: B:16:0x000f }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r6 = this;
            java.lang.String r0 = "SnsAd.WebViewStubCallback"
            java.lang.String r1 = "run"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback$onCallback$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r3 = 0
            android.os.Bundle r4 = r6.f322163d
            if (r4 == 0) goto L21
            java.lang.String r5 = "jsapi_preverify_fun_list"
            boolean r5 = r4.containsKey(r5)     // Catch: java.lang.Throwable -> L2e
            if (r5 == 0) goto L21
            com.tencent.mm.plugin.webview.permission.v r5 = r6.f322164e     // Catch: java.lang.Throwable -> L2e
            if (r5 != 0) goto L1d
            goto L21
        L1d:
            r5.i(r4)     // Catch: java.lang.Throwable -> L2e
            goto L26
        L21:
            java.lang.String r4 = "has JSAPI_CONTROL_BYTES wvPerm"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)     // Catch: java.lang.Throwable -> L2e
        L26:
            yb0.r2 r4 = r6.f322165f     // Catch: java.lang.Throwable -> L2e
            gj4.m r4 = (gj4.m) r4     // Catch: java.lang.Throwable -> L2e
            r4.p()     // Catch: java.lang.Throwable -> L2e
            goto L33
        L2e:
            java.lang.String r4 = "In onCallback method, it happens something unwanted!"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)
        L33:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: os3.t.run():void");
    }
}
