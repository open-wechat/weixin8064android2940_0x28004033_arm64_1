package com.tencent.mm.plugin.appbrand.page;

import java.util.List;

/* loaded from: classes8.dex */
public class k5 implements da1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r4 f81709a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qd f81710b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f81711c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f81712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f81713e;

    public k5(l5 l5Var, r4 r4Var, qd qdVar, String str, boolean z16) {
        this.f81713e = l5Var;
        this.f81709a = r4Var;
        this.f81710b = qdVar;
        this.f81711c = str;
        this.f81712d = z16;
    }

    @Override // da1.c
    public void a(List list) {
        this.f81709a.c("downloadPackageList", list);
    }

    @Override // da1.c
    public void b(da1.f fVar) {
        l5 l5Var = this.f81713e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "modularizingNewPageNavigation.onLoadResult(%s), appId:%s, type:%s, url:%s", fVar, l5Var.getAppId(), this.f81710b, this.f81711c);
        int iOrdinal = fVar.ordinal();
        boolean z16 = this.f81712d;
        if (iOrdinal == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(937, z16 ? 6 : 2);
            l5Var.d0(new f5(this));
        } else if (iOrdinal == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(937, z16 ? 7 : 3);
            l5Var.d0(new j5(this));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(937, z16 ? 8 : 4);
            l5Var.d0(new g5(this));
        }
    }
}
