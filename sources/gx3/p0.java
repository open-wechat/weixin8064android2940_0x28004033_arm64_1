package gx3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f256891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256892f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f256893g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f256894h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f256895i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(String str, int i16, String str2, boolean z16, String str3, boolean z17) {
        super(0);
        this.f256890d = str;
        this.f256891e = i16;
        this.f256892f = str2;
        this.f256893g = z16;
        this.f256894h = str3;
        this.f256895i = z17;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startLoad$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startLoad$1");
        Object objD = r0.d();
        String str = this.f256890d;
        int i16 = this.f256891e;
        String str2 = this.f256892f;
        boolean z16 = this.f256893g;
        String str3 = this.f256894h;
        boolean z17 = this.f256895i;
        synchronized (objD) {
            try {
                r0 r0Var = r0.f256900a;
                SnsMethodCalculate.markStartTimeMs("access$checkSessionValid", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                boolean zI = r0Var.i();
                SnsMethodCalculate.markEndTimeMs("access$checkSessionValid", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                if (zI) {
                    SnsMethodCalculate.markStartTimeMs("access$getData", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    a aVarL = r0Var.l(str);
                    SnsMethodCalculate.markEndTimeMs("access$getData", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    if (aVarL != null) {
                        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startLoad$1");
                    } else {
                        a aVar = new a(str, i16, str2, z16, j.f256855d, str3);
                        if (r0.e().contains(aVarL)) {
                            m2.s("MicroMsg.Image.SnsImageLoadReporter", "startLoad already contain snsid:" + str3 + " mediaId:" + str, null);
                            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startLoad$1");
                        } else {
                            SnsMethodCalculate.markStartTimeMs("setAd", "com.tencent.mm.plugin.sns.report.Data");
                            aVar.f256824i = z17;
                            SnsMethodCalculate.markEndTimeMs("setAd", "com.tencent.mm.plugin.sns.report.Data");
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            SnsMethodCalculate.markStartTimeMs("setStartLoadTick", "com.tencent.mm.plugin.sns.report.Data");
                            aVar.f256830o = jElapsedRealtime;
                            SnsMethodCalculate.markEndTimeMs("setStartLoadTick", "com.tencent.mm.plugin.sns.report.Data");
                            SnsMethodCalculate.markStartTimeMs("access$getCurrentSession$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                            String str4 = r0.f256906g;
                            SnsMethodCalculate.markEndTimeMs("access$getCurrentSession$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                            SnsMethodCalculate.markStartTimeMs("setSession", "com.tencent.mm.plugin.sns.report.Data");
                            kotlin.jvm.internal.o.g(str4, "<set-?>");
                            aVar.f256831p = str4;
                            SnsMethodCalculate.markEndTimeMs("setSession", "com.tencent.mm.plugin.sns.report.Data");
                            r0.e().add(aVar);
                            m2.j("MicroMsg.Image.SnsImageLoadReporter", "startLoad snsId:" + str3 + ", mediaId:" + str + ", requestType:" + i16 + ", fromScene:" + str2 + ", isBatchDownload:" + z16 + ", isAd:" + z17 + ", reportDataList.size:" + r0.e().size(), null);
                            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startLoad$1");
                        }
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startLoad$1");
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startLoad$1");
            }
        }
        return oh5.f0.f319900a;
    }
}
