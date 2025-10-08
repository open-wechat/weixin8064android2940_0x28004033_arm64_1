package i91;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemGetDownloadCGIStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appstorage.j;
import com.tencent.mm.plugin.appbrand.launching.v3;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.report.quality.s;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fl.j0;
import fl.k0;
import gl.d4;
import kotlin.jvm.internal.o;
import wq4.fz4;

/* loaded from: classes8.dex */
public final class g extends a {

    /* renamed from: f, reason: collision with root package name */
    public final String f268557f;

    /* renamed from: g, reason: collision with root package name */
    public final String f268558g;

    /* renamed from: h, reason: collision with root package name */
    public final String f268559h;

    /* renamed from: i, reason: collision with root package name */
    public final String f268560i;

    /* renamed from: j, reason: collision with root package name */
    public com.tencent.mm.modelbase.f f268561j;

    public g(String str, String str2, String str3, String str4) {
        this.f268557f = str;
        this.f268558g = str2;
        this.f268559h = str3;
        this.f268560i = str4;
    }

    @Override // he.b
    public Object a(int i16) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) super.a(i16);
        if (fVar != null) {
            b.a(7);
        }
        return fVar;
    }

    @Override // he.b
    public int b() {
        return 1;
    }

    @Override // he.b
    public Object c() {
        WxaPkgWrappingInfo wxaPkgWrappingInfoB;
        b.a(4);
        StringBuilder sb6 = new StringBuilder("preFetch: pkg download info, appId[");
        String str = this.f268559h;
        sb6.append(str);
        sb6.append("] username[");
        String str2 = this.f268558g;
        sb6.append(str2);
        sb6.append("] enterPath[");
        String str3 = this.f268557f;
        sb6.append(str3);
        sb6.append(']');
        m2.j("MicroMsg.AppBrand.PreFetchGetDownloadInfoTask", sb6.toString(), null);
        boolean z16 = x8.f182599a;
        this.f260735b = System.currentTimeMillis();
        j jVar = (j) h9.Ma(j.class);
        String strG0 = jVar != null ? jVar.G0(str2) : null;
        int i16 = (x8.K0(strG0) || (wxaPkgWrappingInfoB = v3.b(strG0, 1)) == null) ? 0 : wxaPkgWrappingInfoB.pkgVersion;
        m2.j("MicroMsg.AppBrand.PreFetchGetDownloadInfoTask", "preFetch: appId[" + str + "] username[" + str2 + "], localPkgVer=" + i16, null);
        String str4 = str == null ? "" : str;
        if (str3 == null) {
            str3 = "";
        }
        String str5 = str2 != null ? str2 : "";
        fz4 fz4Var = new fz4();
        fz4Var.f399525e = str4;
        fz4Var.f399526f = i16;
        fz4Var.f399527g = str3;
        fz4Var.f399529i = true;
        fz4Var.f399524d = str5;
        fz4Var.f399528h = 0;
        this.f268561j = new f(fz4Var, this.f268560i).q();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f260736c = jCurrentTimeMillis;
        long j16 = jCurrentTimeMillis - this.f260735b;
        StringBuilder sb7 = new StringBuilder("preFetch: appId[");
        sb7.append(str);
        sb7.append("] username[");
        sb7.append(str2);
        sb7.append("] cost[");
        sb7.append(j16);
        sb7.append(" ms] ret is?=[");
        sb7.append(this.f268561j == null);
        sb7.append("], errCode=[");
        com.tencent.mm.modelbase.f fVar = this.f268561j;
        sb7.append(fVar != null ? fVar.f66521b : -1);
        sb7.append("], errType=[");
        com.tencent.mm.modelbase.f fVar2 = this.f268561j;
        sb7.append(fVar2 != null ? fVar2.f66520a : -1);
        sb7.append(']');
        m2.j("MicroMsg.AppBrand.PreFetchGetDownloadInfoTask", sb7.toString(), null);
        return this.f268561j;
    }

    @Override // i91.a
    public void d(QualitySession qualitySession) {
        o.g(qualitySession, "qualitySession");
        if (this.f268561j == null) {
            return;
        }
        long j16 = this.f260736c - this.f260735b;
        WeAppQualitySystemGetDownloadCGIStruct weAppQualitySystemGetDownloadCGIStruct = new WeAppQualitySystemGetDownloadCGIStruct();
        weAppQualitySystemGetDownloadCGIStruct.f59830d = weAppQualitySystemGetDownloadCGIStruct.b("InstanceId", qualitySession.f83042d, true);
        String str = weAppQualitySystemGetDownloadCGIStruct.f59831e;
        if (str == null) {
            str = "";
        }
        weAppQualitySystemGetDownloadCGIStruct.f59831e = weAppQualitySystemGetDownloadCGIStruct.b("AppId", str, true);
        weAppQualitySystemGetDownloadCGIStruct.f59832f = qualitySession.f83047i;
        weAppQualitySystemGetDownloadCGIStruct.f59833g = j0.a(qualitySession.f83044f);
        weAppQualitySystemGetDownloadCGIStruct.f59834h = qualitySession.f83045g;
        weAppQualitySystemGetDownloadCGIStruct.f59835i = j16;
        weAppQualitySystemGetDownloadCGIStruct.f59836j = qualitySession.f83046h;
        weAppQualitySystemGetDownloadCGIStruct.f59837k = weAppQualitySystemGetDownloadCGIStruct.f59837k;
        weAppQualitySystemGetDownloadCGIStruct.f59838l = weAppQualitySystemGetDownloadCGIStruct.f59838l;
        weAppQualitySystemGetDownloadCGIStruct.f59839m = ha1.a.b(this.f268561j) ? k0.ok : k0.common_fail;
        weAppQualitySystemGetDownloadCGIStruct.f59840n = s.c();
        weAppQualitySystemGetDownloadCGIStruct.f59844r = weAppQualitySystemGetDownloadCGIStruct.b("NetworkTypeStr", n2.b(a3.f181960a), true);
        weAppQualitySystemGetDownloadCGIStruct.f59841o = weAppQualitySystemGetDownloadCGIStruct.b(d4.COL_USERNAME, this.f268558g, true);
        weAppQualitySystemGetDownloadCGIStruct.f59842p = 1L;
        weAppQualitySystemGetDownloadCGIStruct.f59843q = this.f260737d ? 1L : 0L;
        weAppQualitySystemGetDownloadCGIStruct.k();
    }
}
