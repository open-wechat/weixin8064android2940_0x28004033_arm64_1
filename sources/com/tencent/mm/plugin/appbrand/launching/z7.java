package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppPluginAutoUpdateStruct;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class z7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b8 f80571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f80572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f80573f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f80574g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f80575h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WeAppPluginAutoUpdateStruct f80576i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(b8 b8Var, m6 m6Var, String str, AtomicInteger atomicInteger, AtomicReference atomicReference, WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct) {
        super(2);
        this.f80571d = b8Var;
        this.f80572e = m6Var;
        this.f80573f = str;
        this.f80574g = atomicInteger;
        this.f80575h = atomicReference;
        this.f80576i = weAppPluginAutoUpdateStruct;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y5 err = (y5) obj;
        kotlin.jvm.internal.o.g(err, "err");
        this.f80571d.getClass();
        StringBuilder sb6 = new StringBuilder("update plugin(");
        m6 m6Var = this.f80572e;
        sb6.append(m6Var.f79900d);
        sb6.append(") to latest failed, ERROR(");
        sb6.append(err);
        sb6.append(") errMsg(");
        sb6.append((String) obj2);
        sb6.append(')');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.defaultBatchReporter", sb6.toString(), null);
        h0 h0Var = AppBrandPluginUpdateStatusChangeIPCMessage.f79484n;
        String instanceId = this.f80573f;
        kotlin.jvm.internal.o.f(instanceId, "$instanceId");
        h0Var.a(instanceId, b71.j.UPDATE_FAILED, m6Var.f79900d, this.f80574g.get(), (String) this.f80575h.get());
        WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct = this.f80576i;
        weAppPluginAutoUpdateStruct.f59438m = 2L;
        weAppPluginAutoUpdateStruct.k();
        return oh5.f0.f319900a;
    }
}
