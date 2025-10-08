package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemContactCGIStruct;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import java.util.Locale;

/* loaded from: classes8.dex */
public class v4 implements h21.i4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f80386a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f80387b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f80388c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f80389d;

    public v4(x4 x4Var, String str, int i16, long j16) {
        this.f80389d = x4Var;
        this.f80386a = str;
        this.f80387b = i16;
        this.f80388c = j16;
    }

    @Override // h21.i4
    public void a(h21.h4 h4Var, Object obj) {
        h21.b5 b5Var = (h21.b5) obj;
        b71.j jVar = b71.j.NO_UPDATE;
        if (b5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "onGetContact with username(%s) maybeNew == NULL", this.f80386a);
            try {
                this.f80389d.f80494h.a(jVar, 0, null, null, null);
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", e16, "onGetContact with username(%s) maybeNew == NULL", this.f80386a);
                return;
            }
        }
        if (b5Var.F0() == null) {
            String str = String.format(Locale.US, "onGetContact with username(%s), maybeNew.versionInfo == NULL", this.f80386a);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", str, null);
            try {
                this.f80389d.f80494h.a(jVar, 0, null, null, null);
                return;
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", e17, str, new Object[0]);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "[appversion] onGetContact(%s), result %s, old.version %d, maybeNew.ver %d", this.f80386a, h4Var, Integer.valueOf(this.f80387b), Integer.valueOf(b5Var.F0().f73023d));
        fl.i0 i0Var = h4Var.ordinal() != 3 ? fl.i0.ok : fl.i0.common_fail;
        h21.h4 h4Var2 = h21.h4.RET_HIT_FREQUENCY_LIMIT;
        if (h4Var2 != h4Var) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            WeAppQualitySystemContactCGIStruct weAppQualitySystemContactCGIStructA = com.tencent.mm.plugin.appbrand.report.quality.s.a(this.f80389d.f80495i);
            long j16 = this.f80388c;
            weAppQualitySystemContactCGIStructA.f59823k = j16;
            weAppQualitySystemContactCGIStructA.f59824l = jCurrentTimeMillis;
            weAppQualitySystemContactCGIStructA.f59821i = jCurrentTimeMillis - j16;
            weAppQualitySystemContactCGIStructA.f59825m = i0Var;
            weAppQualitySystemContactCGIStructA.f59826n = fl.h0.async;
            weAppQualitySystemContactCGIStructA.f59827o = com.tencent.mm.plugin.appbrand.report.quality.s.c();
            weAppQualitySystemContactCGIStructA.f59829q = weAppQualitySystemContactCGIStructA.b("NetworkTypeStr", com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a), true);
            weAppQualitySystemContactCGIStructA.k();
            r31.b bVar = r31.b.f341769a;
            x4 x4Var = this.f80389d;
            bVar.a(x4Var.f80495i.f83042d, x4Var.f80488b, "ContactCGI", this.f80388c, jCurrentTimeMillis, null);
        }
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = this.f80389d.f80493g;
        if (h4Var2 == h4Var && b5Var.F0().f73023d <= wxaAttributes$WxaVersionInfo.f73023d) {
            x4 x4Var2 = this.f80389d;
            if (x4Var2.f80499m) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "skip dispatch noUpdate for username:%s, appId:%s", this.f80386a, x4Var2.f80488b);
                return;
            }
        }
        if (b5Var.F0().f73025f != 0) {
            this.f80389d.f80494h.a(jVar, 0, null, null, null);
            return;
        }
        if (wxaAttributes$WxaVersionInfo.f73023d >= b5Var.F0().f73023d) {
            this.f80389d.f80494h.a(jVar, wxaAttributes$WxaVersionInfo.f73023d, wxaAttributes$WxaVersionInfo.f73024e, b5Var.field_passThroughInfo, b5Var.field_stablePassThroughInfo);
            return;
        }
        this.f80389d.f80494h.a(b71.j.UPDATING, b5Var.F0().f73023d, b5Var.F0().f73024e, b5Var.field_passThroughInfo, b5Var.field_stablePassThroughInfo);
        rd5.u0 u0Var = rd5.t0.f344539d;
        ((rd5.t0) u0Var).h(new u4(this, b5Var), "MicroMsg.AppBrand.Launching.ContactSilentSyncProcess|download|" + this.f80386a);
    }
}
