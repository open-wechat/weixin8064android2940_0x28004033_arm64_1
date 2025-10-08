package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppPluginAutoUpdateStruct;

/* loaded from: classes8.dex */
public final class t7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f80323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f80324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeAppPluginAutoUpdateStruct f80325f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(w7 w7Var, m6 m6Var, WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct) {
        super(2);
        this.f80323d = w7Var;
        this.f80324e = m6Var;
        this.f80325f = weAppPluginAutoUpdateStruct;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y5 err = (y5) obj;
        kotlin.jvm.internal.o.g(err, "err");
        this.f80323d.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.gameBatchReporter", "update plugin(" + this.f80324e.f79900d + ") to latest failed, ERROR(" + err + ") errMsg(" + ((String) obj2) + ')', null);
        WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct = this.f80325f;
        weAppPluginAutoUpdateStruct.f59438m = 2L;
        weAppPluginAutoUpdateStruct.k();
        return oh5.f0.f319900a;
    }
}
