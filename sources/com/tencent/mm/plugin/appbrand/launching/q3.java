package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import java.util.HashSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConcurrentSkipListSet f80176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f80177e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f80178f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HashSet f80179g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f80180h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BatchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1 f80181i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f80182m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f80183n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k3 f80184o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ y6 f80185p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(ConcurrentSkipListSet concurrentSkipListSet, m6 m6Var, o3 o3Var, HashSet hashSet, AtomicBoolean atomicBoolean, BatchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1 batchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1, String str, di5.l lVar, k3 k3Var, y6 y6Var) {
        super(1);
        this.f80176d = concurrentSkipListSet;
        this.f80177e = m6Var;
        this.f80178f = o3Var;
        this.f80179g = hashSet;
        this.f80180h = atomicBoolean;
        this.f80181i = batchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1;
        this.f80182m = str;
        this.f80183n = lVar;
        this.f80184o = k3Var;
        this.f80185p = y6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n6 response = (n6) obj;
        kotlin.jvm.internal.o.g(response, "response");
        ConcurrentSkipListSet concurrentSkipListSet = this.f80176d;
        IPkgInfo iPkgInfo = response.f79930a;
        boolean zAdd = concurrentSkipListSet.add(iPkgInfo);
        StringBuilder sb6 = new StringBuilder("waitForPkg ");
        m6 request = this.f80177e;
        sb6.append(request);
        sb6.append(" onSuccess(");
        sb6.append(iPkgInfo.pkgVersion());
        sb6.append('|');
        q6 q6Var = response.f79931b;
        sb6.append(q6Var);
        sb6.append(") added(");
        sb6.append(zAdd);
        sb6.append(')');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.BatchGetCodePkgExecutor", sb6.toString(), null);
        if (zAdd) {
            kotlin.jvm.internal.o.f(request, "$request");
            o3 o3Var = this.f80178f;
            o3Var.getClass();
            String strPkgPath = iPkgInfo.pkgPath();
            kotlin.jvm.internal.o.d(strPkgPath);
            if (o3Var.f79975b.size() == 1) {
                if (kotlin.jvm.internal.o.b(q6Var, p6.f80008a)) {
                    long jL = com.tencent.mm.vfs.w6.l(strPkgPath);
                    o3Var.f79974a.invoke(new WxaPkgLoadProgress(100, jL, jL));
                }
            } else if (o3Var.f79976c.size() > 0) {
                long jL2 = com.tencent.mm.vfs.w6.l(strPkgPath);
                o3Var.a(request, new WxaPkgLoadProgress(100, jL2, jL2));
            }
            if (concurrentSkipListSet.size() == this.f80179g.size()) {
                if (!this.f80180h.getAndSet(true)) {
                    dead();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.BatchGetCodePkgExecutor", "session(" + this.f80182m + ") waitForPkg all completed", null);
                    this.f80183n.invoke(ph5.n0.Q0(concurrentSkipListSet));
                    k3 k3Var = this.f80184o;
                    if (k3Var != null) {
                        k3Var.b();
                    }
                }
            } else if (q6Var instanceof o6) {
                y6 y6Var = this.f80185p;
                n3 n3Var = y6Var instanceof n3 ? (n3) y6Var : null;
                if (n3Var != null) {
                    n3Var.d(request);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
