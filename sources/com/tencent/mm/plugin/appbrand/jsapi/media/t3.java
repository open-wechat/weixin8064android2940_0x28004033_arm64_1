package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes10.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f77212e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f77213f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w3 f77214g;

    public t3(w3 w3Var, String str, boolean z16, boolean z17) {
        this.f77214g = w3Var;
        this.f77211d = str;
        this.f77212e = z16;
        this.f77213f = z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r9 = this;
            boolean r0 = r9.f77212e
            r1 = 1
            java.lang.String r2 = r9.f77211d
            if (r0 == 0) goto L2a
            java.lang.String r0 = com.tencent.mm.plugin.appbrand.jsapi.media.l7.c(r2)
            if (r0 == 0) goto L39
            boolean r3 = r0.equals(r2)
            if (r3 != 0) goto L39
            qy1.d r3 = qy1.d.g()
            com.tencent.mm.repairer.config.webview.RepairerConfigMPKeepUserCommentInExifInfo r4 = new com.tencent.mm.repairer.config.webview.RepairerConfigMPKeepUserCommentInExifInfo
            r4.<init>()
            int r3 = r3.c(r4)
            if (r3 != r1) goto L3a
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.x.T(r2)
            com.tencent.mm.sdk.platformtools.x.H0(r3, r0)
            goto L3a
        L2a:
            boolean r0 = r9.f77213f
            if (r0 == 0) goto L39
            java.lang.String r0 = com.tencent.mm.plugin.appbrand.jsapi.media.l7.e(r2, r1)
            boolean r3 = r0.equals(r2)
            if (r3 != 0) goto L39
            goto L3a
        L39:
            r0 = r2
        L3a:
            boolean r3 = r2.equals(r0)
            if (r3 == 0) goto L4d
            java.lang.String r0 = com.tencent.mm.plugin.appbrand.jsapi.media.l7.b(r0)
            boolean r3 = r2.equals(r0)
            if (r3 != 0) goto L4d
            com.tencent.mm.vfs.w6.h(r2)
        L4d:
            com.tencent.mm.plugin.appbrand.jsapi.media.l7.a(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r5 = ".jpg"
            boolean r5 = r0.endsWith(r5)
            if (r5 != 0) goto L67
            java.lang.String r5 = "jpg"
            goto L68
        L67:
            r5 = 0
        L68:
            java.lang.String r6 = "originalPath:%s, path:%s"
            java.lang.Object[] r7 = new java.lang.Object[]{r2, r0}
            java.lang.String r8 = "MicroMsg.JsApiChooseMedia"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r6, r7)
            com.tencent.mm.plugin.appbrand.jsapi.media.w3 r6 = r9.f77214g
            com.tencent.mm.plugin.appbrand.jsapi.media.JsApiChooseMedia$ChooseRequest r7 = com.tencent.mm.plugin.appbrand.jsapi.media.w3.j(r6)
            java.lang.String r7 = r7.f76804d
            com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject r0 = com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager.b(r7, r0, r5, r1)
            if (r0 == 0) goto L98
            long r1 = r0.f71705i
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r3.add(r1)
            java.lang.String r0 = r0.f71700d
            r4.add(r0)
            com.tencent.mm.plugin.appbrand.jsapi.media.s3 r0 = new com.tencent.mm.plugin.appbrand.jsapi.media.s3
            r0.<init>(r9, r4, r3)
            com.tencent.mm.sdk.platformtools.x3.h(r0)
            return
        L98:
            java.lang.String r0 = "handle image from mm-sight camera, get null obj from path: %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.e(r8, r0, r1)
            com.tencent.mm.plugin.appbrand.jsapi.media.JsApiChooseMedia$ChooseResult r0 = com.tencent.mm.plugin.appbrand.jsapi.media.w3.I(r6)
            r1 = -2
            r0.f76817d = r1
            com.tencent.mm.plugin.appbrand.jsapi.media.JsApiChooseMedia$ChooseResult r0 = com.tencent.mm.plugin.appbrand.jsapi.media.w3.I(r6)
            com.tencent.mm.plugin.appbrand.jsapi.media.w3.C(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.media.t3.run():void");
    }
}
