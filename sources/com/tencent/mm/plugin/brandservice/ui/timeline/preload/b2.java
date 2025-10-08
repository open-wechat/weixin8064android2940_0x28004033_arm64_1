package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class b2 extends jl1.c {

    /* renamed from: a */
    public final /* synthetic */ Map f88828a;

    /* renamed from: b */
    public final /* synthetic */ String f88829b;

    /* renamed from: c */
    public final /* synthetic */ fl1.o f88830c;

    /* renamed from: d */
    public final /* synthetic */ String f88831d;

    /* renamed from: e */
    public final /* synthetic */ fl1.o f88832e;

    /* renamed from: f */
    public final /* synthetic */ String f88833f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f88834g;

    public b2(Map map, String str, fl1.o oVar, String str2, fl1.o oVar2, String str3, di5.l lVar) {
        this.f88828a = map;
        this.f88829b = str;
        this.f88830c = oVar;
        this.f88831d = str2;
        this.f88832e = oVar2;
        this.f88833f = str3;
        this.f88834g = lVar;
    }

    @Override // jl1.c, jl1.b
    public void a(Object obj, jl1.e downloadResult) {
        kotlin.jvm.internal.o.g(downloadResult, "downloadResult");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", "fetchBizPkg download success: " + downloadResult.f280863a + ", fileName: " + this.f88833f + ", webId: " + this.f88832e.f231278b, null);
        this.f88834g.invoke(Boolean.valueOf(ll1.g.c(false, downloadResult.f280863a, downloadResult.f280865c, this.f88832e, this.f88830c, this.f88831d, downloadResult.f280864b)));
    }

    @Override // jl1.b
    public boolean b(Object obj, int i16, HashMap headers) {
        String str;
        com.tencent.mm.network.h2 connection = (com.tencent.mm.network.h2) obj;
        kotlin.jvm.internal.o.g(connection, "connection");
        kotlin.jvm.internal.o.g(headers, "headers");
        com.tencent.mm.plugin.brandservice.webprefetcher.debug.b.c(headers, "fetchBizPkg");
        if (i16 != 200) {
            return false;
        }
        List list = (List) headers.get("content-type");
        if (list == null || (str = (String) ph5.n0.V(list)) == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        a2 a2Var = kotlin.jvm.internal.o.b(lowerCase, "application/wxprefetcher") ? a2.f88820i : a2.f88819h;
        sj4.e eVar = sj4.e.f356835g;
        sj4.f fVar = a2Var == a2.f88820i ? sj4.f.f356842i : sj4.f.f356841h;
        String str2 = this.f88829b;
        fl1.o oVar = this.f88830c;
        int iJ = oVar.j();
        int iE = oVar.e();
        int iS = oVar.s();
        String str3 = this.f88831d;
        fl1.o oVar2 = this.f88832e;
        sj4.g.a(eVar, fVar, str2, iJ, iE, iS, str3, oVar2.f231277a);
        oVar2.l().putAll(headers);
        oVar2.l().put("status", ph5.b0.c(String.valueOf(i16)));
        oVar2.z(a2Var, this.f88829b);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    @Override // jl1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.Object r4) {
        /*
            r3 = this;
            com.tencent.mm.network.h2 r4 = (com.tencent.mm.network.h2) r4
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.o.g(r4, r0)
            java.util.Map r0 = r3.f88828a
            if (r0 == 0) goto L3b
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r4.e(r2, r1)
            goto L13
        L3b:
            com.tencent.mm.plugin.webview.core.p1 r0 = com.tencent.mm.plugin.webview.core.r1.f171936a
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = r0.a()
            if (r0 == 0) goto L54
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.plugin.webview.core.s1.a()
            java.lang.String r1 = "debugCookie"
            r2 = -1
            int r0 = r0.getInt(r1, r2)
            r1 = 1
            if (r0 != r1) goto L54
            goto L55
        L54:
            r1 = 0
        L55:
            if (r1 == 0) goto L60
            java.lang.String r0 = com.tencent.mm.plugin.brandservice.webprefetcher.debug.b.b()
            java.lang.String r1 = "Cookie"
            r4.e(r1, r0)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.b2.c(java.lang.Object):void");
    }
}
