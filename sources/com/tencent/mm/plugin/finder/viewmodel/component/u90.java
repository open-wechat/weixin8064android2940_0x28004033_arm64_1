package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class u90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x90 f127998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f127999e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u90(x90 x90Var, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f127998d = x90Var;
        this.f127999e = h0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r8) {
        /*
            r7 = this;
            com.tencent.mm.network.h2 r8 = (com.tencent.mm.network.h2) r8
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.o.g(r8, r0)
            r0 = 0
            r8.f67895k = r0
            java.lang.String r1 = "POST"
            r8.f67893i = r1
            r1 = 1
            r8.f67897m = r1
            r8.f67904t = r1
            java.lang.String r2 = "Content-Type"
            java.lang.String r3 = "application/json"
            r8.e(r2, r3)
            kotlin.jvm.internal.h0 r2 = r7.f127999e
            java.lang.Object r3 = r2.f292782d
            org.json.JSONObject r3 = (org.json.JSONObject) r3
            java.lang.String r3 = r3.toString()
            int r3 = r3.length()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "Content-Length"
            r8.e(r4, r3)
            java.lang.Object r2 = r2.f292782d
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.nio.charset.Charset r3 = wk5.c.f393260a
            byte[] r2 = r2.getBytes(r3)
            java.lang.String r3 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r8.f67894j = r2
            int r2 = r8.b()
            r3 = 200(0xc8, float:2.8E-43)
            java.lang.String r4 = "FinderWifiHintUIC"
            com.tencent.mm.plugin.finder.viewmodel.component.x90 r5 = r7.f127998d
            r6 = 0
            if (r2 != r3) goto Lb5
            java.io.InputStream r8 = r8.getInputStream()     // Catch: java.lang.Throwable -> L9e
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L9e
            java.lang.String r8 = wm5.d.d(r8, r2)     // Catch: java.lang.Throwable -> L9e
            if (r8 == 0) goto L6e
            int r2 = r8.length()     // Catch: java.lang.Throwable -> L9e
            if (r2 != 0) goto L6c
            goto L6e
        L6c:
            r2 = r0
            goto L6f
        L6e:
            r2 = r1
        L6f:
            if (r2 != 0) goto Lc8
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9e
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r8 = "businessParameter"
            java.lang.Object r8 = r2.get(r8)     // Catch: java.lang.Throwable -> L9e
            if (r8 == 0) goto L95
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "needFreeFlow"
            java.lang.Object r8 = r8.get(r2)     // Catch: java.lang.Throwable -> L9e
            boolean r2 = r8 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto L8d
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L9e
            goto L8e
        L8d:
            r8 = r6
        L8e:
            if (r8 == 0) goto L95
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L9e
            goto L96
        L95:
            r8 = r0
        L96:
            if (r8 == 0) goto L9b
            r5.f128276h = r1     // Catch: java.lang.Throwable -> L9e
            goto Lc8
        L9b:
            r5.f128276h = r0     // Catch: java.lang.Throwable -> L9e
            goto Lc8
        L9e:
            r8 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "json error e="
            r0.<init>(r1)
            java.lang.String r8 = r8.getMessage()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r8, r6)
            goto Lc8
        Lb5:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "http request err "
            r8.<init>(r1)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r8, r6)
            r5.f128276h = r0
        Lc8:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.u90.invoke(java.lang.Object):java.lang.Object");
    }
}
