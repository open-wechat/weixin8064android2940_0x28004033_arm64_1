package rk1;

import dc0.s;
import di5.p;
import kh4.h0;

/* loaded from: classes6.dex */
public final class g implements s {

    /* renamed from: a */
    public final /* synthetic */ h0 f346731a;

    /* renamed from: b */
    public final /* synthetic */ p f346732b;

    /* renamed from: c */
    public final /* synthetic */ String f346733c;

    public g(h0 h0Var, p pVar, String str) {
        this.f346731a = h0Var;
        this.f346732b = pVar;
        this.f346733c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002e  */
    @Override // dc0.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = r10.f346733c
            di5.p r1 = r10.f346732b
            java.lang.Class<dc0.t> r2 = dc0.t.class
            bv4.m r2 = bv4.n0.c(r2)
            dc0.t r2 = (dc0.t) r2
            dc0.q r2 = (dc0.q) r2
            r2.getClass()
            cm4.x r2 = cm4.h.f25327b
            r3 = 0
            r2.g(r3)
            r2 = 1
            if (r11 == 0) goto L23
            int r4 = r11.length()
            if (r4 != 0) goto L21
            goto L23
        L21:
            r4 = r3
            goto L24
        L23:
            r4 = r2
        L24:
            if (r4 != 0) goto L2e
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r4 = vs4.c.a()
            if (r4 == 0) goto L53
        L2e:
            java.lang.String r11 = "brandService"
            com.tencent.mm.sdk.platformtools.r4 r11 = com.tencent.mm.sdk.platformtools.r4.M(r11)
            java.lang.String r4 = "GameCenterJsPath"
            java.lang.String r11 = r11.s(r4)
            if (r11 != 0) goto L3e
            java.lang.String r11 = ""
        L3e:
            int r4 = r11.length()
            if (r4 <= 0) goto L45
            goto L46
        L45:
            r2 = r3
        L46:
            if (r2 == 0) goto L4d
            java.lang.String r11 = com.tencent.mm.vfs.w6.N(r11)
            goto L53
        L4d:
            java.lang.String r11 = "gamecenter_jscore.js"
            java.lang.String r11 = zc1.h.e(r11)
        L53:
            rk1.f r2 = new rk1.f     // Catch: java.lang.Exception -> L62
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L62
            com.tencent.mm.plugin.appbrand.jsruntime.r r4 = rk1.j.f346740e     // Catch: java.lang.Exception -> L62
            if (r4 == 0) goto L9d
            com.tencent.mm.plugin.appbrand.jsruntime.n r4 = (com.tencent.mm.plugin.appbrand.jsruntime.n) r4     // Catch: java.lang.Exception -> L62
            r4.evaluateJavascript(r11, r2)     // Catch: java.lang.Exception -> L62
            goto L9d
        L62:
            r11 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r3 = "MicroMsg.GamePrefetchJsCoreAdapter"
            java.lang.String r4 = "[game-web-prefetch] inject gamecenter_jscore.js excpetion"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r11, r4, r2)
            kh4.c0 r2 = new kh4.c0
            r2.<init>()
            kh4.h0 r3 = r10.f346731a
            r3.a(r2)
            java.lang.String r2 = rk1.j.f346742g
            java.lang.String r3 = rk1.j.f346743h
            java.lang.String r4 = r11.getMessage()
            if (r4 == 0) goto L8c
            r5 = 44
            r6 = 46
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r11 = wk5.i0.s(r4, r5, r6, r7, r8, r9)
            goto L8d
        L8c:
            r11 = 0
        L8d:
            ql3.f r4 = ql3.f.INSTANCE
            r5 = 20821(0x5155, float:2.9176E-41)
            java.lang.Object[] r11 = new java.lang.Object[]{r2, r3, r11}
            r4.c(r5, r11)
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r1.invoke(r11, r0)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rk1.g.a(java.lang.String):void");
    }
}
