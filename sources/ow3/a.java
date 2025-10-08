package ow3;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import iw3.i;
import kotlin.jvm.internal.o;
import oy1.e;
import rg0.j1;
import wk5.i0;

/* loaded from: classes4.dex */
public final class a implements i {

    /* renamed from: a */
    public SnsCoverReportStruct f322758a;

    /* renamed from: b */
    public boolean f322759b;

    public final void a(String info) {
        SnsMethodCalculate.markStartTimeMs("addCoverInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        o.g(info, "info");
        SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
        if (snsCoverReportStruct != null) {
            snsCoverReportStruct.p(i0.r(info, ",", ";", false));
        }
        SnsMethodCalculate.markEndTimeMs("addCoverInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public void b(String info) {
        SnsMethodCalculate.markStartTimeMs("addImageInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        o.g(info, "info");
        SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
        if (snsCoverReportStruct != null) {
            snsCoverReportStruct.f57605j = snsCoverReportStruct.b("ImageInfo", i0.r(info, ",", ";", false), true);
        }
        SnsMethodCalculate.markEndTimeMs("addImageInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public void c(String info) {
        SnsMethodCalculate.markStartTimeMs("addVideoInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        o.g(info, "info");
        SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
        if (snsCoverReportStruct != null) {
            snsCoverReportStruct.f57606k = snsCoverReportStruct.b("VideoInfo", i0.r(info, ",", ";", false), true);
        }
        SnsMethodCalculate.markEndTimeMs("addVideoInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("markFirstFrameLoad", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
        if ((snsCoverReportStruct != null ? snsCoverReportStruct.f57616u : 0L) <= 0 && snsCoverReportStruct != null) {
            snsCoverReportStruct.f57616u = System.currentTimeMillis();
        }
        SnsMethodCalculate.markEndTimeMs("markFirstFrameLoad", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("markFirstPlay", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
        if ((snsCoverReportStruct != null ? snsCoverReportStruct.f57618w : 0L) <= 0 && snsCoverReportStruct != null) {
            snsCoverReportStruct.f57618w = System.currentTimeMillis();
        }
        SnsMethodCalculate.markEndTimeMs("markFirstPlay", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("markFold", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
        if ((snsCoverReportStruct != null ? snsCoverReportStruct.f57611p : 0) <= 0) {
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57611p = 1;
            }
            SnsMethodCalculate.markEndTimeMs("markFold", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        } else {
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57611p = snsCoverReportStruct != null ? snsCoverReportStruct.f57611p : 1;
            }
            SnsMethodCalculate.markEndTimeMs("markFold", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        }
    }

    public void g(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("markIsLocal", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
        if (snsCoverReportStruct != null) {
            snsCoverReportStruct.f57608m = z16 ? 1 : -1;
        }
        SnsMethodCalculate.markEndTimeMs("markIsLocal", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public final void h(Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("markLikeClick", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57612q = bool.booleanValue() ? 1 : 0;
            }
            SnsCoverReportStruct snsCoverReportStruct2 = this.f322758a;
            if (snsCoverReportStruct2 != null) {
                snsCoverReportStruct2.f57613r = this.f322759b != zBooleanValue ? 1 : 0;
            }
        }
        SnsMethodCalculate.markEndTimeMs("markLikeClick", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public final void i(s1 coverInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("markPageIn", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        o.g(coverInfo, "coverInfo");
        if (this.f322758a != null) {
            j(z16);
        }
        this.f322759b = coverInfo.field_isLike;
        SnsCoverReportStruct snsCoverReportStruct = new SnsCoverReportStruct();
        this.f322758a = snsCoverReportStruct;
        snsCoverReportStruct.f57599d = 2;
        snsCoverReportStruct.f57601f = snsCoverReportStruct.b("UserName", coverInfo.getUserName(), true);
        SnsCoverReportStruct snsCoverReportStruct2 = this.f322758a;
        if (snsCoverReportStruct2 != null) {
            snsCoverReportStruct2.f57602g = o.b(coverInfo.getUserName(), j1.u().d().l(2, null)) ? 1 : 0;
        }
        SnsCoverReportStruct snsCoverReportStruct3 = this.f322758a;
        if (snsCoverReportStruct3 != null) {
            snsCoverReportStruct3.f57603h = coverInfo.field_type;
        }
        if (snsCoverReportStruct3 != null) {
            Long lD0 = coverInfo.D0();
            o.f(lD0, "getSnsObjId(...)");
            snsCoverReportStruct3.f57604i = lD0.longValue();
        }
        SnsCoverReportStruct snsCoverReportStruct4 = this.f322758a;
        if (snsCoverReportStruct4 != null) {
            snsCoverReportStruct4.f57614s = System.currentTimeMillis();
        }
        SnsMethodCalculate.markEndTimeMs("markPageIn", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }

    public final void j(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("markPageOut", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        SnsMethodCalculate.markStartTimeMs("enableCoverPreviewReport", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_cover_preview_report_enable, true);
        m2.j("MicroMsg.SnsCoverConfig", "enableUserPageReport:" + zNa, null);
        SnsMethodCalculate.markEndTimeMs("enableCoverPreviewReport", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        if (zNa) {
            SnsCoverReportStruct snsCoverReportStruct = this.f322758a;
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57600e = z16 ? 1 : 2;
            }
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57615t = System.currentTimeMillis();
            }
            SnsCoverReportStruct snsCoverReportStruct2 = this.f322758a;
            if (snsCoverReportStruct2 != null) {
                snsCoverReportStruct2.k();
            }
        }
        SnsMethodCalculate.markEndTimeMs("markPageOut", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
    }
}
