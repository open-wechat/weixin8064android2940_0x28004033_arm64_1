package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public class c6 extends z2 {
    public c6(Context context, nx3.u uVar, ViewGroup viewGroup) {
        super(context, uVar, viewGroup);
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = uVar.H;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        this.f155650t.b("pkg", mVarG == null ? "" : mVarG.field_packageName);
        this.f155650t.b("appid", uVar.H);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void W() {
        /*
            r8 = this;
            java.lang.String r0 = "onBtnClick"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageOpenAppBtnComp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            nx3.u r2 = r8.V()
            java.lang.Class<ds.i0> r3 = ds.i0.class
            bv4.m r4 = bv4.n0.c(r3)
            ds.i0 r4 = (ds.i0) r4
            java.lang.String r5 = r2.H
            cs.c r4 = (cs.c) r4
            r4.getClass()
            android.content.Context r4 = r8.f155306d
            boolean r5 = com.tencent.mm.pluginsdk.model.app.w.q(r4, r5)
            if (r5 == 0) goto L93
            bv4.m r5 = bv4.n0.c(r3)
            ds.i0 r5 = (ds.i0) r5
            java.lang.String r2 = r2.H
            cs.c r5 = (cs.c) r5
            r5.getClass()
            com.tencent.mm.pluginsdk.model.app.m r2 = com.tencent.mm.pluginsdk.model.app.w.g(r2)
            if (r2 == 0) goto L8f
            java.lang.String r5 = r2.field_packageName
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L8f
            java.lang.String r5 = r2.field_packageName
            bv4.m r3 = bv4.n0.c(r3)
            ds.i0 r3 = (ds.i0) r3
            cs.c r3 = (cs.c) r3
            java.lang.String r2 = r3.ya(r4, r2)
            java.lang.String r3 = "openApp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r1)
            r6 = 0
            if (r4 == 0) goto L86
            boolean r7 = android.text.TextUtils.isEmpty(r5)
            if (r7 == 0) goto L5c
            goto L86
        L5c:
            android.content.pm.PackageManager r7 = r4.getPackageManager()     // Catch: java.lang.Exception -> L75
            android.content.Intent r5 = r7.getLaunchIntentForPackage(r5)     // Catch: java.lang.Exception -> L75
            if (r5 == 0) goto L82
            boolean r7 = r4 instanceof android.app.Activity     // Catch: java.lang.Exception -> L75
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.b6 r7 = new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.b6     // Catch: java.lang.Exception -> L75
            r7.<init>(r8, r4, r5, r2)     // Catch: java.lang.Exception -> L75
            iv4.a.a(r7)     // Catch: java.lang.Exception -> L75
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r1)
            r6 = 1
            goto L89
        L75:
            r2 = move-exception
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.c4.c(r2)
            r4 = 0
            java.lang.String r5 = "AdLandingPageOpenAppBtnComp"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r2, r4)
        L82:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r1)
            goto L89
        L86:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r1)
        L89:
            if (r6 == 0) goto L8f
            r8.N()
            goto L96
        L8f:
            super.W()
            goto L96
        L93:
            super.W()
        L96:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.c6.W():void");
    }
}
