package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;

/* loaded from: classes8.dex */
public class a3 extends hb {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ x2 f79610s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(x2 x2Var, String str, int i16, String str2, String str3, int i17, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, int i18, ICommLibReader iCommLibReader, QualitySession qualitySession, com.tencent.luggage.sdk.launching.p pVar, boolean z16, boolean z17) {
        super(str, i16, str2, str3, i17, wxaAttributes$WxaVersionInfo, i18, iCommLibReader, qualitySession, pVar, z16, z17);
        this.f79610s = x2Var;
        boolean z18 = x2Var.A;
        x5 x5Var = this.f79784n;
        if (x5Var instanceof n8) {
            ((n8) x5Var).f79944q = z18;
        }
        g(x2Var.d());
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.hb
    public void j(int i16) {
        com.tencent.mm.ipcinvoker.r rVar;
        if (this.f79610s.f80451h == null || (rVar = ((j1) this.f79610s.f80451h).f79813d) == null) {
            return;
        }
        AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
        appBrandPrepareTask$PrepareResult.f79516h = i16;
        appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_DOWNLOAD_PROGRESS;
        rVar.a(appBrandPrepareTask$PrepareResult);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.hb
    public void k() {
        com.tencent.mm.ipcinvoker.r rVar;
        super.k();
        x2 x2Var = this.f79610s;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "preDownload, appId %s, versionType %d", x2Var.f80462r, Integer.valueOf(x2Var.f80464s));
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        x2Var.f80456o = System.currentTimeMillis();
        if (x2Var.f80451h == null || (rVar = ((j1) x2Var.f80451h).f79813d) == null) {
            return;
        }
        AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
        appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_NEED_DOWNLOAD;
        appBrandPrepareTask$PrepareResult.f79517i = System.currentTimeMillis();
        rVar.a(appBrandPrepareTask$PrepareResult);
    }
}
