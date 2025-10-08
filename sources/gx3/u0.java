package gx3;

import android.text.Layout;
import com.tencent.mm.autogen.mmdata.rpt.WC_MOMENTS_INPUT_ARER_LOGStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class u0 {

    /* renamed from: j, reason: collision with root package name */
    public static final t0 f256913j = new t0(null);

    /* renamed from: k, reason: collision with root package name */
    public static final LinkedList f256914k = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public int f256918d;

    /* renamed from: e, reason: collision with root package name */
    public int f256919e;

    /* renamed from: f, reason: collision with root package name */
    public int f256920f;

    /* renamed from: h, reason: collision with root package name */
    public int f256922h;

    /* renamed from: i, reason: collision with root package name */
    public int f256923i;

    /* renamed from: a, reason: collision with root package name */
    public String f256915a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f256916b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f256917c = "";

    /* renamed from: g, reason: collision with root package name */
    public String f256921g = "";

    public static final /* synthetic */ LinkedList a() {
        SnsMethodCalculate.markStartTimeMs("access$getReporterList$cp", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        LinkedList linkedList = f256914k;
        SnsMethodCalculate.markEndTimeMs("access$getReporterList$cp", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        return linkedList;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("doReport", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        WC_MOMENTS_INPUT_ARER_LOGStruct wC_MOMENTS_INPUT_ARER_LOGStruct = new WC_MOMENTS_INPUT_ARER_LOGStruct();
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59268d = this.f256918d;
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59274j = this.f256920f;
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59273i = this.f256919e;
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59276l = this.f256922h;
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59275k = wC_MOMENTS_INPUT_ARER_LOGStruct.b("contextScreenHeightRatio", this.f256921g, true);
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59271g = wC_MOMENTS_INPUT_ARER_LOGStruct.b("commentID", this.f256917c, true);
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59270f = wC_MOMENTS_INPUT_ARER_LOGStruct.b("feedID", this.f256916b, true);
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59269e = wC_MOMENTS_INPUT_ARER_LOGStruct.b("sessionID", this.f256915a, true);
        wC_MOMENTS_INPUT_ARER_LOGStruct.f59272h = this.f256923i;
        wC_MOMENTS_INPUT_ARER_LOGStruct.k();
        SnsMethodCalculate.markStartTimeMs("removeReporter", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        a().remove(this);
        SnsMethodCalculate.markEndTimeMs("removeReporter", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        SnsMethodCalculate.markEndTimeMs("doReport", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
    }

    public final void c(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("prepareDoReport", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        this.f256918d = i16;
        this.f256923i = i17;
        SnsMethodCalculate.markStartTimeMs("offerReporter", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        a().offerFirst(this);
        SnsMethodCalculate.markEndTimeMs("offerReporter", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter$Companion");
        SnsMethodCalculate.markEndTimeMs("prepareDoReport", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
    }

    public final void d(Layout layout) {
        SnsMethodCalculate.markStartTimeMs("setTextReportData", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        if (layout == null) {
            SnsMethodCalculate.markEndTimeMs("setTextReportData", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
            return;
        }
        int height = layout.getHeight();
        int i16 = nk.b(a3.f181960a).y;
        int length = layout.getText().length();
        int lineCount = layout.getLineCount();
        SnsMethodCalculate.markStartTimeMs("setTextReportData", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        this.f256919e = length;
        this.f256920f = lineCount;
        this.f256921g = String.valueOf(height / i16);
        SnsMethodCalculate.markEndTimeMs("setTextReportData", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
        SnsMethodCalculate.markEndTimeMs("setTextReportData", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
    }
}
