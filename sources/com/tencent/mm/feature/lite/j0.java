package com.tencent.mm.feature.lite;

import android.os.Bundle;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;

/* loaded from: classes12.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaseView f63267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppInfo f63268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63269f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f63270g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i40.s f63271h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f63272i;

    public j0(i iVar, WxaLiteAppBaseView wxaLiteAppBaseView, WxaLiteAppInfo wxaLiteAppInfo, WxaLiteAppStartReport wxaLiteAppStartReport, Bundle bundle, i40.s sVar) {
        this.f63272i = iVar;
        this.f63267d = wxaLiteAppBaseView;
        this.f63268e = wxaLiteAppInfo;
        this.f63269f = wxaLiteAppStartReport;
        this.f63270g = bundle;
        this.f63271h = sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r9 = this;
            com.tencent.liteapp.storage.WxaLiteAppInfo r0 = r9.f63268e
            java.lang.String r1 = r0.appId
            com.tencent.liteapp.ui.WxaLiteAppBaseView r2 = r9.f63267d
            r2.f27574r = r1
            java.lang.String r3 = r0.path
            r2.f27578v = r3
            java.lang.String r4 = r0.signatureKey
            r2.f27577u = r4
            com.tencent.mm.feature.lite.i r5 = r9.f63272i
            java.lang.String r1 = r5.hc(r3, r1, r4)
            com.tencent.liteapp.report.WxaLiteAppStartReport r3 = r9.f63269f
            com.tencent.liteapp.gen.LiteAppReporter r4 = r3.I
            if (r4 == 0) goto L27
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r4 != 0) goto L27
            com.tencent.liteapp.gen.LiteAppReporter r4 = r3.I
            r4.setVersion(r1)
        L27:
            android.os.Bundle r1 = r9.f63270g
            java.lang.String r4 = "path"
            boolean r6 = r1.containsKey(r4)
            if (r6 == 0) goto L37
            java.lang.String r4 = r1.getString(r4)
            r2.f27575s = r4
        L37:
            java.lang.String r4 = "query"
            boolean r6 = r1.containsKey(r4)
            if (r6 == 0) goto L45
            java.lang.String r4 = r1.getString(r4)
            r2.f27576t = r4
        L45:
            java.lang.String r4 = "liteappReferrerInfo"
            boolean r6 = r1.containsKey(r4)
            if (r6 == 0) goto L5c
            android.os.Parcelable r4 = r1.getParcelable(r4)
            com.tencent.liteapp.storage.LiteAppReferrerInfo r4 = (com.tencent.liteapp.storage.LiteAppReferrerInfo) r4
            com.tencent.liteapp.storage.LiteAppOpenScene r6 = r4.scene
            com.tencent.liteapp.storage.LiteAppOpenScene r7 = com.tencent.liteapp.storage.LiteAppOpenScene.LITEAPP
            if (r6 != r7) goto L5c
            java.lang.String r4 = r4.sceneId
            goto L5e
        L5c:
            java.lang.String r4 = ""
        L5e:
            java.lang.String r6 = r0.appId
            java.lang.String r7 = r2.f27575s
            java.lang.String r8 = r2.f27576t
            com.tencent.mm.plugin.lite.w.i(r4, r6, r7, r8)
            com.tencent.mm.plugin.lite.o r4 = com.tencent.mm.plugin.lite.p.f135520a
            r4.d()
            java.lang.String r6 = r0.appId
            java.lang.String r7 = r2.f27575s
            r5.Na(r6, r7)
            r5.Ed()
            java.util.List r5 = r5.f63243i
            java.lang.String r6 = r0.appId
            r7 = r5
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            boolean r6 = r7.contains(r6)
            if (r6 != 0) goto L8a
            java.lang.String r6 = r0.appId
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            r5.add(r6)
        L8a:
            r5 = 7
            r4.b(r5, r3)
            java.lang.String r3 = "forbidSharedEngineGroup"
            r4 = 0
            boolean r1 = r1.getBoolean(r3, r4)
            qf5.n r3 = qf5.n.i()
            qf5.j r3 = r3.f336590k
            r5 = 1
            if (r3 == 0) goto La0
            r3 = r5
            goto La1
        La0:
            r3 = r4
        La1:
            if (r3 == 0) goto Lb8
            boolean r3 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r3 == 0) goto Lb8
            if (r1 != 0) goto Lb8
            qf5.n r1 = qf5.n.i()
            com.tencent.mm.feature.lite.i0 r2 = new com.tencent.mm.feature.lite.i0
            r2.<init>(r9)
            r1.o(r2)
            goto Lc2
        Lb8:
            r2.f()
            i40.s r1 = r9.f63271h
            if (r1 == 0) goto Lc2
            r1.a(r2)
        Lc2:
            java.lang.String r1 = r0.path
            java.lang.String r2 = r0.appId
            java.lang.String r0 = r0.signatureKey
            java.lang.String r0 = com.tencent.mm.plugin.lite.LiteAppCenter.getAuthUrl(r1, r2, r0, r5)
            vz2.i r1 = vz2.i.INSTANCE
            r1.b(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.lite.j0.run():void");
    }
}
