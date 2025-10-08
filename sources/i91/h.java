package i91;

import com.tencent.luggage.sdk.launching.p;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemLaunchCGIStruct;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.report.quality.s;
import com.tencent.mm.sdk.platformtools.a3;
import fl.o0;
import fl.p0;
import gl.d4;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.o;
import wq4.lv3;

/* loaded from: classes8.dex */
public final class h extends a {

    /* renamed from: f, reason: collision with root package name */
    public final String f268562f;

    /* renamed from: g, reason: collision with root package name */
    public final int f268563g;

    /* renamed from: h, reason: collision with root package name */
    public final int f268564h;

    /* renamed from: i, reason: collision with root package name */
    public final String f268565i;

    /* renamed from: j, reason: collision with root package name */
    public final AppBrandStatObject f268566j;

    /* renamed from: k, reason: collision with root package name */
    public final AppBrandLaunchReferrer f268567k;

    /* renamed from: l, reason: collision with root package name */
    public final String f268568l;

    /* renamed from: m, reason: collision with root package name */
    public final String f268569m;

    /* renamed from: n, reason: collision with root package name */
    public final String f268570n;

    /* renamed from: o, reason: collision with root package name */
    public final p f268571o;

    /* renamed from: p, reason: collision with root package name */
    public final String f268572p;

    /* renamed from: q, reason: collision with root package name */
    public final int f268573q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.modelbase.f f268574r;

    public h(String str, int i16, int i17, String str2, AppBrandStatObject appBrandStatObject, AppBrandLaunchReferrer appBrandLaunchReferrer, String str3, String str4, String str5, p pVar, String str6, int i18) {
        this.f268562f = str;
        this.f268563g = i16;
        this.f268564h = i17;
        this.f268565i = str2;
        this.f268566j = appBrandStatObject;
        this.f268567k = appBrandLaunchReferrer;
        this.f268568l = str3;
        this.f268569m = str4;
        this.f268570n = str5;
        this.f268571o = pVar;
        this.f268572p = str6;
        this.f268573q = i18;
    }

    @Override // he.b
    public int b() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    @Override // he.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i91.h.c():java.lang.Object");
    }

    @Override // i91.a
    public void d(QualitySession qualitySession) {
        lv3 lv3Var;
        o.g(qualitySession, "qualitySession");
        if (this.f268574r == null) {
            return;
        }
        WeAppQualitySystemLaunchCGIStruct weAppQualitySystemLaunchCGIStructB = s.b(qualitySession);
        String str = weAppQualitySystemLaunchCGIStructB.f59858e;
        if (str == null || str.length() == 0) {
            com.tencent.mm.modelbase.f fVar = this.f268574r;
            weAppQualitySystemLaunchCGIStructB.f59858e = weAppQualitySystemLaunchCGIStructB.b("AppId", (fVar == null || (lv3Var = (lv3) fVar.f66523d) == null) ? null : lv3Var.f404435m, true);
        }
        weAppQualitySystemLaunchCGIStructB.f59870q = weAppQualitySystemLaunchCGIStructB.b(d4.COL_USERNAME, this.f268562f, true);
        weAppQualitySystemLaunchCGIStructB.f59871r = 1L;
        weAppQualitySystemLaunchCGIStructB.f59868o = s.c();
        weAppQualitySystemLaunchCGIStructB.f59872s = weAppQualitySystemLaunchCGIStructB.b("NetworkTypeStr", n2.b(a3.f181960a), true);
        weAppQualitySystemLaunchCGIStructB.f59867n = o0.sync;
        long j16 = this.f260735b;
        weAppQualitySystemLaunchCGIStructB.f59864k = j16;
        long j17 = this.f260736c;
        weAppQualitySystemLaunchCGIStructB.f59865l = j17;
        weAppQualitySystemLaunchCGIStructB.f59862i = j17 - j16;
        weAppQualitySystemLaunchCGIStructB.f59869p = 0L;
        com.tencent.mm.modelbase.f fVar2 = this.f268574r;
        o.d(fVar2);
        int i16 = fVar2.f66520a;
        com.tencent.mm.modelbase.f fVar3 = this.f268574r;
        o.d(fVar3);
        int i17 = fVar3.f66521b;
        com.tencent.mm.modelbase.f fVar4 = this.f268574r;
        o.d(fVar4);
        if (ha1.a.a(i16, i17, fVar4.f66523d)) {
            com.tencent.mm.modelbase.f fVar5 = this.f268574r;
            o.d(fVar5);
            com.tencent.mm.protobuf.f fVar6 = fVar5.f66523d;
            o.d(fVar6);
            if (((lv3) fVar6).f404430e == null) {
                weAppQualitySystemLaunchCGIStructB.f59866m = p0.bundle_null;
            } else {
                com.tencent.mm.modelbase.f fVar7 = this.f268574r;
                o.d(fVar7);
                com.tencent.mm.protobuf.f fVar8 = fVar7.f66523d;
                o.d(fVar8);
                if (((lv3) fVar8).f404430e.f401144d == null) {
                    weAppQualitySystemLaunchCGIStructB.f59866m = p0.jsapi_control_bytes_null;
                } else {
                    weAppQualitySystemLaunchCGIStructB.f59866m = p0.ok;
                }
            }
        } else {
            weAppQualitySystemLaunchCGIStructB.f59866m = p0.common_fail;
        }
        weAppQualitySystemLaunchCGIStructB.k();
    }

    @Override // he.b
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.modelbase.f a(int i16) {
        FutureTask futureTask = this.f260734a;
        if (futureTask == null) {
            throw new IllegalStateException();
        }
        if (futureTask.isDone()) {
            b.a(5);
        } else {
            b.a(6);
        }
        return (com.tencent.mm.modelbase.f) super.a(i16);
    }
}
