package vb1;

import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.utils.e5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.j2;
import h21.k0;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f380751d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f380751d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        y yVar = this.f380751d.f380752d;
        AppBrandSysConfigWC appBrandSysConfigWCE = yVar.e();
        Object value = ((oh5.n) yVar.f380794n).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        h21.r rVar = (h21.r) value;
        ia1.a aVar = new ia1.a();
        aVar.f268694d = false;
        aVar.f268695e = com.tencent.mm.plugin.appbrand.config.a.c(appBrandSysConfigWCE);
        h21.e eVar = rVar.f258355q;
        int i16 = eVar.f258148a;
        if (i16 > 0) {
            aVar.f268696f = i16;
        }
        int i17 = eVar.f258149b;
        if (i17 > 0) {
            aVar.f268697g = i17;
        }
        int i18 = eVar.f258150c;
        if (i18 > 0) {
            aVar.f268698h = i18;
        }
        int i19 = eVar.f258151d;
        if (i19 > 0) {
            aVar.f268699i = i19;
        }
        aVar.f268700m = appBrandSysConfigWCE.F;
        aVar.f268701n = appBrandSysConfigWCE.I;
        aVar.f268702o = appBrandSysConfigWCE.G;
        aVar.f268703p = appBrandSysConfigWCE.H;
        aVar.f268704q = appBrandSysConfigWCE.P;
        aVar.f268705r = appBrandSysConfigWCE.Q;
        aVar.f268706s = appBrandSysConfigWCE.R;
        aVar.f268707t = appBrandSysConfigWCE.S;
        aVar.f268708u = appBrandSysConfigWCE.T;
        aVar.f268709v = appBrandSysConfigWCE.U;
        AppBrandGlobalSystemConfig.HttpSetting httpSetting = appBrandSysConfigWCE.Y.f72796s;
        int i26 = httpSetting.f72821d;
        if (i26 == 1) {
            ArrayList arrayList2 = httpSetting.f72822e;
            if (arrayList2 != null) {
                aVar.f268710w = arrayList2;
            }
        } else if (i26 == 2 && (arrayList = httpSetting.f72823f) != null) {
            aVar.f268711x = arrayList;
        }
        aVar.E = i26;
        aVar.f268712y = new ArrayList();
        aVar.f268713z = appBrandSysConfigWCE.Y.f72784h;
        aVar.A = appBrandSysConfigWCE.K;
        aVar.G = appBrandSysConfigWCE.L;
        aVar.B = j2.a(a3.f181960a, k0.a());
        m2.j("MicroMsg.WAMagicBrushFrameConfigAdapter", "runtime(%s).getNetworkConfig.userAgentString = [ %s ]", yVar.c(), aVar.B);
        o61.a aVar2 = (o61.a) uc.f.a(o61.a.class);
        if (aVar2 != null) {
            aVar.C = ((e5) aVar2).a(rVar.K);
        } else {
            m2.s("", "getNetworkConfig, referrerHelper is null", null);
        }
        aVar.D = com.tencent.mm.plugin.appbrand.config.a.a(appBrandSysConfigWCE);
        aVar.F = false;
        aVar.H = g0.a(appBrandSysConfigWCE.f258277r.f71036d);
        if (wd.a.f390555a != null) {
            String strJ = qy1.d.g().j("clicfg_appbrand_network_check_user_trust_ca", "", true, true);
            m2.j("MicroMsg.WAMagicBrushFrameConfigAdapter", "exptCheckCA = %s", strJ);
            if (x8.K0(strJ) || !strJ.equalsIgnoreCase("false")) {
                m2.j("MicroMsg.WAMagicBrushFrameConfigAdapter", "exptCheckCA has no delegate", null);
            } else {
                aVar.I = false;
            }
        }
        return aVar;
    }
}
