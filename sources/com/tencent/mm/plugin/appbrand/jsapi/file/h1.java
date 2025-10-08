package com.tencent.mm.plugin.appbrand.jsapi.file;

/* loaded from: classes8.dex */
public final class h1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 99;
    private static final String NAME = "openDocument";

    /* renamed from: n, reason: collision with root package name */
    public static long f76292n = -1;

    /* renamed from: g, reason: collision with root package name */
    public String f76293g;

    /* renamed from: h, reason: collision with root package name */
    public fa1.a f76294h;

    /* renamed from: i, reason: collision with root package name */
    public final c93.b f76295i = new f1(this);

    /* renamed from: m, reason: collision with root package name */
    public final c93.b f76296m = new g1(this);

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r11, org.json.JSONObject r12, int r13) {
        /*
            r10 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = com.tencent.mm.plugin.appbrand.jsapi.file.h1.f76292n
            long r2 = r0 - r2
            r4 = 1000(0x3e8, double:4.94E-321)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L1a
            java.lang.String r12 = "fail:document viewer already starting"
            java.lang.String r12 = r10.o(r12)
            r11.a(r13, r12)
            return
        L1a:
            com.tencent.mm.plugin.appbrand.jsapi.file.h1.f76292n = r0
            android.content.Context r0 = r11.getF139119d()
            if (r0 == 0) goto Lf9
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 != 0) goto L28
            goto Lf9
        L28:
            java.lang.String r1 = "showMenu"
            boolean r1 = r12.optBoolean(r1)
            java.lang.String r2 = "filePath"
            java.lang.String r2 = r12.optString(r2)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r3 == 0) goto L44
            java.lang.String r12 = "fail:invalid data"
            java.lang.String r12 = r10.o(r12)
            r11.a(r13, r12)
            return
        L44:
            com.tencent.mm.plugin.appbrand.appstorage.t1 r3 = r11.getFileSystem()
            com.tencent.mm.vfs.r6 r3 = r3.getAbsoluteFile(r2)
            if (r3 != 0) goto L58
            java.lang.String r12 = "fail:file doesn't exist"
            java.lang.String r12 = r10.o(r12)
            r11.a(r13, r12)
            return
        L58:
            java.lang.String r4 = r11.getAppId()
            r10.f76293g = r4
            java.lang.String r2 = wm5.c.c(r2)
            com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest r4 = new com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest
            r4.<init>()
            r5 = 0
            if (r3 != 0) goto L6b
            goto Lcc
        L6b:
            com.tencent.mm.plugin.appbrand.appstorage.t1 r6 = r11.getFileSystem()
            if (r6 != 0) goto L72
            goto Lcc
        L72:
            java.lang.String r6 = r3.o()
            if (r6 != 0) goto L7b
            java.lang.String r7 = ""
            goto L7c
        L7b:
            r7 = r6
        L7c:
            boolean r7 = r7.endsWith(r2)
            if (r7 != 0) goto Lc8
            java.lang.String r7 = "MicroMsg.AppBrand.JsApiOpenDocument"
            java.lang.String r8 = "create new temp file for suffix"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r5)
            java.lang.String r5 = r3.getName()
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r2}
            java.lang.String r7 = "%s.%s"
            java.lang.String r5 = java.lang.String.format(r7, r5)
            com.tencent.mm.plugin.appbrand.appstorage.t1 r7 = r11.getFileSystem()
            com.tencent.mm.vfs.r6 r5 = r7.allocTempFile(r5)
            if (r5 == 0) goto Lc8
            boolean r7 = r5.m()
            if (r7 != 0) goto Laa
            r5.k()     // Catch: java.io.IOException -> Laa
        Laa:
            java.lang.String r7 = r5.o()
            com.tencent.mm.vfs.w6.c(r6, r7)
            boolean r6 = r5.m()
            if (r6 == 0) goto Lc8
            long r6 = r5.z()
            long r8 = r3.z()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto Lc8
            java.lang.String r5 = r5.o()
            goto Lcc
        Lc8:
            java.lang.String r5 = r3.o()
        Lcc:
            r4.f76236d = r5
            r4.f76237e = r2
            java.lang.String r2 = r10.f76293g
            r4.f76238f = r2
            r4.f76239g = r1
            java.lang.String r1 = "fileType"
            java.lang.String r12 = r12.optString(r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            if (r1 != 0) goto Le4
            r4.f76237e = r12
        Le4:
            com.tencent.mm.plugin.appbrand.jsapi.file.d1 r12 = new com.tencent.mm.plugin.appbrand.jsapi.file.d1
            r12.<init>(r10, r11, r0, r13)
            com.tencent.mm.plugin.appbrand.ipc.d.b(r0, r4, r12)
            java.lang.String r12 = r11.getAppId()
            com.tencent.mm.plugin.appbrand.jsapi.file.e1 r13 = new com.tencent.mm.plugin.appbrand.jsapi.file.e1
            r13.<init>(r10, r11)
            com.tencent.mm.plugin.appbrand.x0.a(r12, r13)
            return
        Lf9:
            java.lang.String r12 = "fail"
            java.lang.String r12 = r10.o(r12)
            r11.a(r13, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.file.h1.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }
}
