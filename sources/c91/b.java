package c91;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityCGISpeedStruct;
import com.tencent.mm.plugin.appbrand.networking.i;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.report.quality.h;
import com.tencent.mm.sdk.platformtools.a3;
import de5.j;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import wq4.hu;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class b implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f21010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f21011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f21012f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f21013g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f21014h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f0 f21015i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ hu f21016m;

    public b(c cVar, long j16, long j17, long j18, h0 h0Var, f0 f0Var, hu huVar) {
        this.f21010d = cVar;
        this.f21011e = j16;
        this.f21012f = j17;
        this.f21013g = j18;
        this.f21014h = h0Var;
        this.f21015i = f0Var;
        this.f21016m = huVar;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "";
    }

    @Override // java.lang.Runnable
    public void run() {
        kd kdVar;
        WeAppQualityCGISpeedStruct weAppQualityCGISpeedStruct = new WeAppQualityCGISpeedStruct();
        weAppQualityCGISpeedStruct.f59523g = this.f21011e;
        weAppQualityCGISpeedStruct.f59524h = this.f21012f;
        weAppQualityCGISpeedStruct.f59525i = this.f21013g;
        weAppQualityCGISpeedStruct.f59526j = weAppQualityCGISpeedStruct.b("networkType", n2.b(a3.f181960a), true);
        h0 h0Var = this.f21014h;
        weAppQualityCGISpeedStruct.f59527k = ((yf5) h0Var.f292782d) != null ? r2.computeSize() : -1L;
        weAppQualityCGISpeedStruct.f59528l = this.f21015i.f292775d;
        yf5 yf5Var = (yf5) h0Var.f292782d;
        weAppQualityCGISpeedStruct.f59529m = (yf5Var == null || (kdVar = yf5Var.BaseResponse) == null) ? Integer.MIN_VALUE : kdVar.f403044d;
        c cVar = this.f21010d;
        weAppQualityCGISpeedStruct.f59530n = cVar.a();
        weAppQualityCGISpeedStruct.f59531o = i.a();
        hu huVar = this.f21016m;
        weAppQualityCGISpeedStruct.f59532p = huVar != null ? huVar.f401051t : 0L;
        h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        String strF = cVar.f();
        String str = "";
        if (strF == null) {
            strF = "";
        }
        String strG = cVar.g();
        if (strG == null) {
            strG = "";
        }
        try {
            QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(strF, true);
            String str2 = qualitySessionRuntimeB != null ? qualitySessionRuntimeB.f83042d : null;
            if (str2 != null) {
                str = str2;
            }
        } catch (IllegalStateException unused) {
        }
        hVar.c(strF, strG, weAppQualityCGISpeedStruct, str);
    }
}
