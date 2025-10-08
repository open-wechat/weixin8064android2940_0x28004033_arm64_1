package i04;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.MethodAnalyseReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.y2;
import iw1.d0;
import iw1.e0;
import rg0.j1;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f266005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f266006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f266007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f266008g;

    public e(String str, String str2, long j16, String str3) {
        this.f266005d = str;
        this.f266006e = str2;
        this.f266007f = j16;
        this.f266008g = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate$markEndTimeMs$1");
        MethodAnalyseReportStruct methodAnalyseReportStruct = new MethodAnalyseReportStruct();
        int i17 = 1;
        methodAnalyseReportStruct.f56308d = methodAnalyseReportStruct.b("MethodName", this.f266005d + '#' + this.f266006e, true);
        methodAnalyseReportStruct.f56309e = (int) this.f266007f;
        methodAnalyseReportStruct.f56312h = methodAnalyseReportStruct.b("MethodTrace", this.f266008g, true);
        SnsMethodCalculate.markStartTimeMs("enableAsmImprove", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        int iR = j1.u().d().r(y2.USERINFO_SNS_ASM_INT_SYNC, 0);
        if (iR == 1) {
            SnsMethodCalculate.markEndTimeMs("enableAsmImprove", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
            i16 = i17;
        } else if (iR != 2) {
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_asm_enable, false);
            SnsMethodCalculate.markEndTimeMs("enableAsmImprove", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
            i16 = zNa;
        } else {
            i17 = 0;
            SnsMethodCalculate.markEndTimeMs("enableAsmImprove", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
            i16 = i17;
        }
        methodAnalyseReportStruct.f56313i = i16;
        methodAnalyseReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate$markEndTimeMs$1");
    }
}
