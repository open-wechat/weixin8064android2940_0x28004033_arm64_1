package fy;

import j23.v;
import java.util.Collection;
import ph5.c0;

/* loaded from: classes8.dex */
public final class k extends l23.q implements v {

    /* renamed from: i, reason: collision with root package name */
    public final String f234014i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String instanceName) {
        super(instanceName);
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        this.f234014i = "mbpkgs/MagicEcsPublicService.wspkg";
    }

    @Override // l23.q
    public Collection A() {
        return c0.i("MagicEcsTimeline", "MagicEcsTimelineSubscribe");
    }

    @Override // j23.t
    public String g() {
        return "MagicEcsPublicService";
    }

    @Override // l23.o
    public l23.a k() {
        return new l23.a(this.f234014i, 0L, "d9dd8d6d2f13a7f1e67e7f678837f4dc", 0L);
    }

    @Override // l23.o
    public l23.c n() {
        return new l23.c(this.f234014i, l23.b.f295316d);
    }

    @Override // l23.o
    public String s() {
        return "/index.js";
    }

    @Override // l23.o
    public String u() {
        return "ilinkres_b516b52d";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    @Override // j23.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public l23.g0 v(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "version"
            kotlin.jvm.internal.o.g(r10, r0)
            monitor-enter(r9)
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L68
            l23.f r10 = r9.t()     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.plugin.appbrand.appstorage.t1 r10 = r10.b()     // Catch: java.lang.Throwable -> L68
            r0 = 0
            if (r10 == 0) goto L1b
            java.lang.String r1 = "/plugin.js"
            com.tencent.mm.plugin.appbrand.appstorage.i1 r10 = r10.access(r1)     // Catch: java.lang.Throwable -> L68
            goto L1c
        L1b:
            r10 = r0
        L1c:
            monitor-exit(r9)
            if (r10 == 0) goto L3c
            com.tencent.mm.plugin.appbrand.appstorage.i1 r1 = com.tencent.mm.plugin.appbrand.appstorage.i1.OK
            if (r10 != r1) goto L25
            r1 = 1
            goto L26
        L25:
            r1 = 0
        L26:
            if (r1 == 0) goto L29
            goto L2a
        L29:
            r10 = r0
        L2a:
            if (r10 == 0) goto L3c
            monitor-enter(r9)
            l23.f r10 = r9.t()     // Catch: java.lang.Throwable -> L39
            monitor-exit(r9)
            java.lang.String r0 = "/plugin.js"
            l23.g0 r10 = r10.c(r0)
            return r10
        L39:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        L3c:
            java.lang.String r10 = "MagicEcsPublicServicePkgManager"
            java.lang.String r1 = "plugin not found"
            com.tencent.mm.sdk.platformtools.m2.e(r10, r1, r0)
            java.lang.Class<y33.i> r10 = y33.i.class
            bv4.m r10 = bv4.n0.c(r10)
            java.lang.String r0 = "getService(...)"
            kotlin.jvm.internal.o.f(r10, r0)
            r1 = r10
            y33.i r1 = (y33.i) r1
            java.lang.String r2 = "MagicEcsPublicService"
            java.lang.String r3 = "plugin not found"
            java.lang.String r4 = ""
            r5 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 8
            r8 = 0
            y33.i.Lb(r1, r2, r3, r4, r5, r6, r7, r8)
            l23.j0 r10 = new l23.j0
            java.lang.String r0 = ""
            r10.<init>(r0)
            return r10
        L68:
            r10 = move-exception
            goto L6d
        L6a:
            r10 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L68
            throw r10     // Catch: java.lang.Throwable -> L68
        L6d:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: fy.k.v(java.lang.String):l23.g0");
    }

    @Override // l23.o
    public String w() {
        return "MagicEcsPublicService";
    }
}
