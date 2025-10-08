package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class t6 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f155776a;

    public t6(u6 u6Var) {
        this.f155776a = new WeakReference(u6Var);
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$IOnSceneEndCallback");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$IOnSceneEndCallback");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0065 A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #0 {all -> 0x006c, blocks: (B:5:0x0011, B:7:0x0015, B:9:0x0023, B:11:0x002b, B:13:0x0037, B:14:0x0065), top: B:21:0x0011 }] */
    @Override // com.tencent.mm.plugin.sns.model.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r7, int r8, java.lang.Object r9) {
        /*
            r6 = this;
            java.lang.String r0 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet"
            java.lang.String r1 = "onCallback"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$IOnSceneEndCallback"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r3 = 0
            java.lang.String r4 = "AdLandingPagePureImageComponet"
            if (r7 != 0) goto L65
            if (r8 != 0) goto L65
            boolean r7 = r9 instanceof byte[]     // Catch: java.lang.Throwable -> L6c
            if (r7 == 0) goto L65
            wq4.oc3 r7 = new wq4.oc3     // Catch: java.lang.Throwable -> L6c
            r7.<init>()     // Catch: java.lang.Throwable -> L6c
            byte[] r9 = (byte[]) r9     // Catch: java.lang.Throwable -> L6c
            r7.parseFrom(r9)     // Catch: java.lang.Throwable -> L6c
            java.lang.ref.WeakReference r8 = r6.f155776a     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L74
            java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> L6c
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u6 r8 = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u6) r8     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L74
            java.lang.String r9 = r8.x()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r5 = r7.f406446f     // Catch: java.lang.Throwable -> L6c
            boolean r9 = r9.equals(r5)     // Catch: java.lang.Throwable -> L6c
            if (r9 == 0) goto L74
            java.lang.String r9 = "request new qr image imgUrl completed"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r3)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r7 = r7.f406444d     // Catch: java.lang.Throwable -> L6c
            java.lang.String r9 = "access$002"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)     // Catch: java.lang.Throwable -> L6c
            r8.f155810x = r7     // Catch: java.lang.Throwable -> L6c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r7 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u6.L(r8)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r9 = "access$100"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)     // Catch: java.lang.Throwable -> L6c
            nx3.x r5 = r8.N()     // Catch: java.lang.Throwable -> L6c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)     // Catch: java.lang.Throwable -> L6c
            int r9 = r5.f315125e     // Catch: java.lang.Throwable -> L6c
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s6 r0 = new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s6     // Catch: java.lang.Throwable -> L6c
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L6c
            r8 = 0
            mx3.t0.c(r7, r8, r9, r8, r0)     // Catch: java.lang.Throwable -> L6c
            goto L74
        L65:
            java.lang.String r7 = "request new qr image imgUrl failed"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r3)     // Catch: java.lang.Throwable -> L6c
            goto L74
        L6c:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r3)
        L74:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.t6.b(int, int, java.lang.Object):void");
    }
}
