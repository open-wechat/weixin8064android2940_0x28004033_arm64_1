package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppPluginAutoUpdateStruct;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import wq4.u20;

/* loaded from: classes8.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m6 f79614d;

    /* renamed from: e */
    public final /* synthetic */ QualitySession f79615e;

    /* renamed from: f */
    public final /* synthetic */ u20 f79616f;

    /* renamed from: g */
    public final /* synthetic */ String f79617g;

    /* renamed from: h */
    public final /* synthetic */ b8 f79618h;

    /* renamed from: i */
    public final /* synthetic */ n6 f79619i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(m6 m6Var, QualitySession qualitySession, u20 u20Var, String str, b8 b8Var, n6 n6Var) {
        super(0);
        this.f79614d = m6Var;
        this.f79615e = qualitySession;
        this.f79616f = u20Var;
        this.f79617g = str;
        this.f79618h = b8Var;
        this.f79619i = n6Var;
    }

    @Override // di5.a
    public Object invoke() {
        WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct = new WeAppPluginAutoUpdateStruct();
        QualitySession qualitySession = this.f79615e;
        weAppPluginAutoUpdateStruct.f59429d = weAppPluginAutoUpdateStruct.b("AppId", qualitySession.f83043e, true);
        weAppPluginAutoUpdateStruct.f59430e = qualitySession.f83047i;
        int i16 = qualitySession.f83044f;
        weAppPluginAutoUpdateStruct.f59431f = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.j.demo : fl.j.debug : fl.j.release;
        weAppPluginAutoUpdateStruct.f59432g = qualitySession.f83045g;
        m6 m6Var = this.f79614d;
        weAppPluginAutoUpdateStruct.f59433h = weAppPluginAutoUpdateStruct.b("PluginAppid", m6Var.f79900d, true);
        weAppPluginAutoUpdateStruct.f59434i = fl.k.release;
        weAppPluginAutoUpdateStruct.f59435j = weAppPluginAutoUpdateStruct.b("networkType", com.tencent.mm.plugin.appbrand.report.n2.c(null, 1, null), true);
        weAppPluginAutoUpdateStruct.f59436k = weAppPluginAutoUpdateStruct.b("InstanceId", this.f79617g, true);
        weAppPluginAutoUpdateStruct.f59437l = qualitySession.f83046h;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicReference atomicReference = new AtomicReference();
        h6 h6Var = v6.f80392a;
        String str = m6Var.f79900d;
        String str2 = m6Var.f79901e;
        int i17 = m6Var.f79902f;
        int i18 = m6Var.f79903g;
        s6 s6Var = (s6) m6Var.f79904h;
        m6 m6Var2 = new m6(str, str2, i17, i18, new s6(s6Var.f80293a, true, s6Var.f80295c), false);
        String str3 = this.f79617g;
        x7 x7Var = new x7(str3, atomicInteger, atomicReference);
        String str4 = qualitySession.f83042d;
        b8 b8Var = this.f79618h;
        m6 m6Var3 = this.f79614d;
        h6.a(h6Var, m6Var2, new y7(b8Var, m6Var3, this.f79619i, weAppPluginAutoUpdateStruct), new z7(b8Var, m6Var3, str3, atomicInteger, atomicReference, weAppPluginAutoUpdateStruct), null, null, this.f79616f, null, x7Var, null, str4, 344, null);
        return oh5.f0.f319900a;
    }
}
