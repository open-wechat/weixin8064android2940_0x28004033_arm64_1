package com.tencent.mm.plugin.webview.core;

/* loaded from: classes2.dex */
public final class i1 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f171819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f171820e;

    public i1(kotlin.jvm.internal.c0 c0Var, com.tencent.mm.ipcinvoker.r rVar) {
        this.f171819d = c0Var;
        this.f171820e = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    @Override // com.tencent.mm.modelbase.h3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int callback(int r4, int r5, java.lang.String r6, com.tencent.mm.modelbase.o r7, com.tencent.mm.modelbase.n1 r8) {
        /*
            r3 = this;
            kotlin.jvm.internal.c0 r8 = r3.f171819d
            boolean r0 = r8.f292771d
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            r0 = 1
            r8.f292771d = r0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "onCgiBack, errType="
            r8.<init>(r2)
            r8.append(r4)
            java.lang.String r2 = ", errCode="
            r8.append(r2)
            r8.append(r5)
            java.lang.String r2 = ", errMsg="
            r8.append(r2)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            java.lang.String r8 = "MicroMsg.WebViewAdHelper"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r8, r6, r2)
            com.tencent.mm.ipcinvoker.r r6 = r3.f171820e
            if (r4 != 0) goto L8c
            if (r5 != 0) goto L8c
            com.tencent.mm.modelbase.n r4 = r7.f66621b
            com.tencent.mm.protobuf.f r4 = r4.f66604a
            boolean r5 = r4 instanceof wq4.wi3
            if (r5 == 0) goto L8c
            java.lang.String r5 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetWuidResp"
            kotlin.jvm.internal.o.e(r4, r5)
            wq4.wi3 r4 = (wq4.wi3) r4
            java.lang.String r5 = r4.f413447e
            if (r5 == 0) goto L50
            boolean r5 = wk5.n0.K(r5)
            if (r5 == 0) goto L4f
            goto L50
        L4f:
            r0 = r1
        L50:
            if (r0 != 0) goto L77
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "onCgiBack wuid="
            r5.<init>(r7)
            java.lang.String r7 = r4.f413447e
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r5, r2)
            com.tencent.mm.ipcinvoker.type.IPCString r5 = new com.tencent.mm.ipcinvoker.type.IPCString
            java.lang.String r4 = r4.f413447e
            r5.<init>(r4)
            r6.a(r5)
            com.tencent.mm.plugin.webview.core.m1 r4 = com.tencent.mm.plugin.webview.core.m1.f171855a
            r5 = 1
            r4.b(r5)
            goto L9b
        L77:
            java.lang.String r4 = "onCgiBack wuid is null"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r4, r2)
            com.tencent.mm.ipcinvoker.type.IPCString r4 = new com.tencent.mm.ipcinvoker.type.IPCString
            r4.<init>()
            r6.a(r4)
            com.tencent.mm.plugin.webview.core.m1 r4 = com.tencent.mm.plugin.webview.core.m1.f171855a
            r5 = 2
            r4.b(r5)
            goto L9b
        L8c:
            com.tencent.mm.ipcinvoker.type.IPCString r4 = new com.tencent.mm.ipcinvoker.type.IPCString
            r4.<init>()
            r6.a(r4)
            com.tencent.mm.plugin.webview.core.m1 r4 = com.tencent.mm.plugin.webview.core.m1.f171855a
            r5 = 3
            r4.b(r5)
        L9b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.i1.callback(int, int, java.lang.String, com.tencent.mm.modelbase.o, com.tencent.mm.modelbase.n1):int");
    }
}
