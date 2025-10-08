package com.tencent.mm.plugin.game.luggage.jsapi;

/* loaded from: classes.dex */
public class s4 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ String f131328d;

    /* renamed from: e */
    public final /* synthetic */ zc.b f131329e;

    public s4(u4 u4Var, String str, zc.b bVar) {
        this.f131328d = str;
        this.f131329e = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.ipcinvoker.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r7) throws java.io.IOException {
        /*
            r6 = this;
            android.os.Bundle r7 = (android.os.Bundle) r7
            java.lang.String r0 = "backRet"
            boolean r0 = r7.getBoolean(r0)
            r1 = 0
            zc.b r2 = r6.f131329e
            if (r0 == 0) goto La4
            java.lang.String r0 = "backIsFile"
            r3 = 0
            boolean r0 = r7.getBoolean(r0, r3)
            java.lang.String r4 = "backFileName"
            java.lang.String r7 = r7.getString(r4)
            if (r0 == 0) goto La0
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 != 0) goto La0
            java.lang.Object[] r0 = new java.lang.Object[]{r7}
            java.lang.String r4 = "MicroMsg.JsApiSetGameData"
            java.lang.String r5 = "store data to file. fileName:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r0)
            xi4.c r0 = xi4.c.c()
            r0.getClass()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 != 0) goto La0
            java.lang.String r0 = r6.f131328d
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r4 == 0) goto L43
            goto La0
        L43:
            byte[] r4 = r0.getBytes()
            int r4 = r4.length
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = xi4.d.d1()
            r4.append(r5)
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            com.tencent.mm.vfs.r6 r4 = new com.tencent.mm.vfs.r6
            java.lang.String r5 = xi4.d.d1()
            r4.<init>(r5)
            boolean r5 = r4.m()
            if (r5 == 0) goto L70
            boolean r5 = r4.w()
            if (r5 != 0) goto L73
        L70:
            r4.H()
        L73:
            byte[] r0 = r0.getBytes()     // Catch: java.io.IOException -> L81
            java.io.OutputStream r7 = com.tencent.mm.vfs.w6.L(r7, r3)     // Catch: java.io.IOException -> L81
            r7.write(r0)     // Catch: java.io.IOException -> L7f
            goto L9b
        L7f:
            r0 = move-exception
            goto L84
        L81:
            r7 = move-exception
            r0 = r7
            r7 = r1
        L84:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "savePageCache: "
            r3.<init>(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "MicroMsg.WebViewDataCenter"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r1)
        L9b:
            if (r7 == 0) goto La0
            r7.close()     // Catch: java.io.IOException -> La0
        La0:
            r2.a()
            goto La9
        La4:
            java.lang.String r7 = "exceed_size"
            r2.c(r7, r1)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.jsapi.s4.a(java.lang.Object):void");
    }
}
