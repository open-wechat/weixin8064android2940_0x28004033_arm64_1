package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppPluginAutoUpdateStruct;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import wq4.u20;

/* loaded from: classes8.dex */
public final class u7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m6 f80358d;

    /* renamed from: e */
    public final /* synthetic */ u20 f80359e;

    /* renamed from: f */
    public final /* synthetic */ QualitySession f80360f;

    /* renamed from: g */
    public final /* synthetic */ w7 f80361g;

    /* renamed from: h */
    public final /* synthetic */ n6 f80362h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(m6 m6Var, u20 u20Var, QualitySession qualitySession, w7 w7Var, n6 n6Var) {
        super(0);
        this.f80358d = m6Var;
        this.f80359e = u20Var;
        this.f80360f = qualitySession;
        this.f80361g = w7Var;
        this.f80362h = n6Var;
    }

    @Override // di5.a
    public Object invoke() {
        WeAppPluginAutoUpdateStruct weAppPluginAutoUpdateStruct = new WeAppPluginAutoUpdateStruct();
        QualitySession qualitySession = this.f80360f;
        weAppPluginAutoUpdateStruct.f59429d = weAppPluginAutoUpdateStruct.b("AppId", qualitySession.f83043e, true);
        weAppPluginAutoUpdateStruct.f59430e = qualitySession.f83047i;
        int i16 = qualitySession.f83044f;
        weAppPluginAutoUpdateStruct.f59431f = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.j.demo : fl.j.debug : fl.j.release;
        weAppPluginAutoUpdateStruct.f59432g = qualitySession.f83045g;
        m6 m6Var = this.f80358d;
        weAppPluginAutoUpdateStruct.f59433h = weAppPluginAutoUpdateStruct.b("PluginAppid", m6Var.f79900d, true);
        weAppPluginAutoUpdateStruct.f59434i = fl.k.release;
        weAppPluginAutoUpdateStruct.f59435j = weAppPluginAutoUpdateStruct.b("networkType", com.tencent.mm.plugin.appbrand.report.n2.c(null, 1, null), true);
        weAppPluginAutoUpdateStruct.f59436k = weAppPluginAutoUpdateStruct.b("InstanceId", qualitySession.f83042d, true);
        weAppPluginAutoUpdateStruct.f59437l = qualitySession.f83046h;
        h6 h6Var = v6.f80392a;
        String str = m6Var.f79900d;
        String str2 = m6Var.f79901e;
        int i17 = m6Var.f79902f;
        int i18 = m6Var.f79903g;
        s6 s6Var = (s6) m6Var.f79904h;
        m6 m6Var2 = new m6(str, str2, i17, i18, new s6(s6Var.f80293a, true, s6Var.f80295c), false);
        n6 n6Var = this.f80362h;
        w7 w7Var = this.f80361g;
        h6.a(h6Var, m6Var2, new s7(w7Var, m6Var, n6Var, weAppPluginAutoUpdateStruct), new t7(w7Var, m6Var, weAppPluginAutoUpdateStruct), null, null, this.f80359e, null, null, null, qualitySession.f83042d, com.tencent.mm.plugin.appbrand.jsapi.sensor.u.CTRL_INDEX, null);
        return oh5.f0.f319900a;
    }
}
