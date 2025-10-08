package tw3;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SnsFinderKeyWordsReportStruct;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.f0;
import nz.r;

/* loaded from: classes15.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f367538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f367539e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f367540f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f367541g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f367542h;

    public e(long j16, int i16, String str, int i17, f0 f0Var) {
        this.f367538d = j16;
        this.f367539e = i16;
        this.f367540f = str;
        this.f367541g = i17;
        this.f367542h = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$buildKeywordSpan$2$1");
        a2 a2VarIc = l4.ic();
        long j16 = this.f367538d;
        SnsInfo snsInfoE1 = a2VarIc != null ? a2VarIc.e1(j16) : null;
        if (snsInfoE1 == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$buildKeywordSpan$2$1");
            return;
        }
        int i16 = snsInfoE1.isAd() ? 2 : d3.d4(snsInfoE1.getUserName()) ? 3 : 1;
        SnsFinderKeyWordsReportStruct snsFinderKeyWordsReportStruct = new SnsFinderKeyWordsReportStruct();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        snsFinderKeyWordsReportStruct.f57655d = snsFinderKeyWordsReportStruct.b("SessionID", ay1.c.g().d(), true);
        snsFinderKeyWordsReportStruct.f57656e = snsFinderKeyWordsReportStruct.b("FeedID", String.valueOf(j16), true);
        snsFinderKeyWordsReportStruct.f57657f = snsFinderKeyWordsReportStruct.b("FeedUin", snsInfoE1.getUserName(), true);
        snsFinderKeyWordsReportStruct.f57658g = snsFinderKeyWordsReportStruct.b("CreatedCommentID", String.valueOf(this.f367539e), true);
        snsFinderKeyWordsReportStruct.f57659h = snsFinderKeyWordsReportStruct.b("HotWord", this.f367540f, true);
        snsFinderKeyWordsReportStruct.f57660i = 1;
        snsFinderKeyWordsReportStruct.f57661j = this.f367541g;
        snsFinderKeyWordsReportStruct.f57662k = 2L;
        snsFinderKeyWordsReportStruct.f57663l = i16;
        snsFinderKeyWordsReportStruct.f57664m = this.f367542h.f292775d;
        snsFinderKeyWordsReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$buildKeywordSpan$2$1");
    }
}
