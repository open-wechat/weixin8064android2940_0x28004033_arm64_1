package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppPluginAutoUpdateStruct;

/* loaded from: classes8.dex */
public final class s7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f80296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f80297e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n6 f80298f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeAppPluginAutoUpdateStruct f80299g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(w7 w7Var, m6 m6Var, n6 n6Var, WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct) {
        super(1);
        this.f80296d = w7Var;
        this.f80297e = m6Var;
        this.f80298f = n6Var;
        this.f80299g = weAppPluginAutoUpdateStruct;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n6 it = (n6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f80296d.getClass();
        StringBuilder sb6 = new StringBuilder("update plugin(");
        sb6.append(this.f80297e.f79900d);
        sb6.append(") to latest succeed, version=");
        n6 n6Var = this.f80298f;
        sb6.append(n6Var.f79930a.pkgVersion());
        sb6.append(", source=");
        sb6.append(n6Var.f79931b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.gameBatchReporter", sb6.toString(), null);
        WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct = this.f80299g;
        weAppPluginAutoUpdateStruct.f59438m = 1L;
        weAppPluginAutoUpdateStruct.k();
        return oh5.f0.f319900a;
    }
}
