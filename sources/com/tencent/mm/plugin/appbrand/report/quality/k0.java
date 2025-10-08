package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.mmdata.rpt.WxaPkgDownloadStruct;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgIntegrityChecker;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.ob;
import com.tencent.mm.plugin.appbrand.appcache.y7;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.vfs.w6;
import java.util.List;
import java.util.Map;
import wq4.u20;

/* loaded from: classes8.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QualitySession f83135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kv_14609 f83136e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k11.b f83137f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CdnLogic.WebPageProfile f83138g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f83139h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f83140i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f83141m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f83142n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f83143o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Map f83144p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(QualitySession qualitySession, kv_14609 kv_14609Var, k11.b bVar, CdnLogic.WebPageProfile webPageProfile, String str, long j16, long j17, long j18, long j19, Map map) {
        super(0);
        this.f83135d = qualitySession;
        this.f83136e = kv_14609Var;
        this.f83137f = bVar;
        this.f83138g = webPageProfile;
        this.f83139h = str;
        this.f83140i = j16;
        this.f83141m = j17;
        this.f83142n = j18;
        this.f83143o = j19;
        this.f83144p = map;
    }

    @Override // di5.a
    public Object invoke() {
        Map map;
        String str;
        Iterable iterable;
        WxaPkgDownloadStruct wxaPkgDownloadStruct = new WxaPkgDownloadStruct();
        QualitySession qualitySession = this.f83135d;
        kv_14609 kv_14609Var = this.f83136e;
        k11.b bVar = this.f83137f;
        CdnLogic.WebPageProfile webPageProfile = this.f83138g;
        String strC = this.f83139h;
        long j16 = this.f83140i;
        long j17 = this.f83141m;
        long j18 = this.f83142n;
        long j19 = this.f83143o;
        Map map2 = this.f83144p;
        if (qualitySession != null) {
            str = qualitySession.f83042d;
            map = map2;
        } else {
            map = map2;
            str = null;
        }
        wxaPkgDownloadStruct.f60100d = wxaPkgDownloadStruct.b("InstanceId", str, true);
        wxaPkgDownloadStruct.f60102e = wxaPkgDownloadStruct.b("appid", qualitySession != null ? qualitySession.f83043e : null, true);
        wxaPkgDownloadStruct.f60104f = qualitySession != null ? qualitySession.f83047i : 0L;
        wxaPkgDownloadStruct.f60106g = qualitySession != null ? qualitySession.f83044f : 0L;
        wxaPkgDownloadStruct.f60108h = qualitySession != null ? qualitySession.f83045g : 0L;
        wxaPkgDownloadStruct.f60110i = kv_14609Var.f82940o;
        wxaPkgDownloadStruct.f60112j = qualitySession != null ? qualitySession.f83046h : 0L;
        wxaPkgDownloadStruct.f60114k = kv_14609Var.f82947v;
        wxaPkgDownloadStruct.f60116l = kv_14609Var.f82948w;
        wxaPkgDownloadStruct.f60118m = wxaPkgDownloadStruct.b("moduleName", kv_14609Var.f82937i, true);
        wxaPkgDownloadStruct.f60120n = kv_14609Var.f82951z;
        wxaPkgDownloadStruct.f60122o = kv_14609Var.f82938m;
        wxaPkgDownloadStruct.f60124p = kv_14609Var.f82939n;
        int i16 = 0;
        wxaPkgDownloadStruct.f60126q = kv_14609Var.f82945t > 0 ? 1L : 0L;
        wxaPkgDownloadStruct.f60128r = kv_14609Var.f82950y > 0 ? 1L : 0L;
        String strF = bVar instanceof ob ? ((ob) bVar).f() : bVar instanceof y7 ? ((y7) bVar).g() : bVar.f179415c;
        wxaPkgDownloadStruct.f60129s = (strF != null && w6.k(strF)) ? h8.f(strF) : 0;
        wxaPkgDownloadStruct.f60130t = wxaPkgDownloadStruct.b("downloadUrl", bVar.f179418f, true);
        wxaPkgDownloadStruct.f60132v = wxaPkgDownloadStruct.b("networktype", n2.c(null, 1, null), true);
        wxaPkgDownloadStruct.f60133w = webPageProfile.redirectStart;
        wxaPkgDownloadStruct.f60134x = webPageProfile.redirectEnd;
        wxaPkgDownloadStruct.f60135y = webPageProfile.fetchStart;
        wxaPkgDownloadStruct.f60136z = webPageProfile.domainLookUpStart;
        wxaPkgDownloadStruct.A = webPageProfile.domainLookUpEnd;
        wxaPkgDownloadStruct.B = webPageProfile.connectStart;
        wxaPkgDownloadStruct.C = webPageProfile.connectEnd;
        wxaPkgDownloadStruct.D = webPageProfile.SSLconnectionStart;
        wxaPkgDownloadStruct.E = webPageProfile.SSLconnectionEnd;
        wxaPkgDownloadStruct.F = webPageProfile.requestStart;
        wxaPkgDownloadStruct.G = webPageProfile.requestEnd;
        wxaPkgDownloadStruct.H = webPageProfile.responseStart;
        wxaPkgDownloadStruct.I = webPageProfile.responseEnd;
        wxaPkgDownloadStruct.f60096J = wxaPkgDownloadStruct.b("protocol", webPageProfile.protocol, true);
        wxaPkgDownloadStruct.K = webPageProfile.rtt;
        wxaPkgDownloadStruct.L = webPageProfile.statusCode;
        wxaPkgDownloadStruct.M = webPageProfile.networkTypeEstimate;
        wxaPkgDownloadStruct.N = webPageProfile.httpRttEstimate;
        wxaPkgDownloadStruct.O = webPageProfile.transportRttEstimate;
        wxaPkgDownloadStruct.P = webPageProfile.downstreamThroughputKbpsEstimate;
        wxaPkgDownloadStruct.Q = webPageProfile.throughputKbps;
        wxaPkgDownloadStruct.R = wxaPkgDownloadStruct.b("peerIP", webPageProfile.peerIP, true);
        wxaPkgDownloadStruct.S = webPageProfile.port;
        wxaPkgDownloadStruct.T = webPageProfile.socketReused ? 1L : 0L;
        wxaPkgDownloadStruct.U = webPageProfile.sendBytesCount;
        long j26 = webPageProfile.receivedBytedCount;
        wxaPkgDownloadStruct.V = j26;
        wxaPkgDownloadStruct.W = j26;
        wxaPkgDownloadStruct.X = kv_14609Var.E;
        switch (kv_14609Var.f82946u) {
            case 1:
            case 2:
            case 3:
                wxaPkgDownloadStruct.Y = 1;
                break;
            case 4:
            case 5:
                wxaPkgDownloadStruct.Y = 3;
                break;
            case 6:
                wxaPkgDownloadStruct.Y = 4;
                break;
        }
        if (strC == null) {
            strC = WxaPkgIntegrityChecker.c(bVar instanceof ob ? ((ob) bVar).f() : bVar instanceof y7 ? ((y7) bVar).g() : bVar.f179415c);
        }
        wxaPkgDownloadStruct.Z = wxaPkgDownloadStruct.b("finalPkgMd5", strC, true);
        wxaPkgDownloadStruct.f60097a0 = kv_14609Var.F;
        u20 u20Var = bVar.f285566o;
        if (u20Var != null) {
            wxaPkgDownloadStruct.f60098b0 = u20Var.f411239f;
            wxaPkgDownloadStruct.f60099c0 = u20Var.f411238e ? 1L : 0L;
            wxaPkgDownloadStruct.f60101d0 = u20Var.f411240g;
        }
        wxaPkgDownloadStruct.f60103e0 = kv_14609Var.f82931J;
        wxaPkgDownloadStruct.f60105f0 = j16;
        wxaPkgDownloadStruct.f60107g0 = j17;
        wxaPkgDownloadStruct.f60109h0 = j18;
        wxaPkgDownloadStruct.f60111i0 = j19;
        wxaPkgDownloadStruct.f60113j0 = kv_14609Var.K;
        if (map != null) {
            String[] strArr = {"X-Cache-LookUp", "x-cache-lookup"};
            while (true) {
                if (i16 < 2) {
                    Map map3 = map;
                    iterable = (List) map3.get(strArr[i16]);
                    if (iterable == null) {
                        i16++;
                        map = map3;
                    }
                } else {
                    iterable = ph5.p0.f327427d;
                }
            }
            wxaPkgDownloadStruct.f60115k0 = wxaPkgDownloadStruct.b("xCacheLoopUp", ph5.n0.e0(iterable, ";", null, null, 0, null, null, 62, null), true);
        }
        wxaPkgDownloadStruct.f60117l0 = Math.max(0L, wxaPkgDownloadStruct.A - wxaPkgDownloadStruct.f60136z);
        wxaPkgDownloadStruct.f60119m0 = Math.max(0L, wxaPkgDownloadStruct.C - wxaPkgDownloadStruct.B);
        wxaPkgDownloadStruct.f60121n0 = Math.max(0L, wxaPkgDownloadStruct.E - wxaPkgDownloadStruct.D);
        wxaPkgDownloadStruct.f60123o0 = Math.max(0L, wxaPkgDownloadStruct.G - wxaPkgDownloadStruct.F);
        wxaPkgDownloadStruct.f60125p0 = Math.max(0L, wxaPkgDownloadStruct.I - wxaPkgDownloadStruct.H);
        wxaPkgDownloadStruct.f60127q0 = kv_14609Var.L ? 1L : 0L;
        wxaPkgDownloadStruct.k();
        return oh5.f0.f319900a;
    }
}
