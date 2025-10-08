package x04;

import br.q;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import vj.u7;
import yo.s0;
import yo.u0;

/* loaded from: classes4.dex */
public final class e extends c {
    @Override // x04.c
    public Object a(SnsPublishLivePhotoItem snsPublishLivePhotoItem, Continuation continuation) {
        v04.d dVar;
        SnsMethodCalculate.markStartTimeMs("doWorkImpl", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoAnalyzeChain");
        e("analyzeChain doWork start >> threadName: " + Thread.currentThread().getName());
        boolean zI = snsPublishLivePhotoItem.i();
        StringBuilder sb6 = new StringBuilder("doWorkImpl >> mediaId: ");
        sb6.append(snsPublishLivePhotoItem.f());
        sb6.append(" parseFinish: ");
        sb6.append(zI);
        sb6.append(" parsePath: ");
        String strH = snsPublishLivePhotoItem.h();
        o.d(strH);
        sb6.append(strH);
        e(sb6.toString());
        if (zI) {
            e("analyzeChain doWork finish");
            String strG = snsPublishLivePhotoItem.g();
            o.d(strG);
            SnsMethodCalculate.markStartTimeMs("makeOkResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
            v04.d dVar2 = new v04.d(strG, 0, "is parsed finish");
            SnsMethodCalculate.markEndTimeMs("makeOkResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
            SnsMethodCalculate.markEndTimeMs("doWorkImpl", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoAnalyzeChain");
            return dVar2;
        }
        u7 u7Var = (u7) n0.c(u7.class);
        long jF = snsPublishLivePhotoItem.f();
        String strH2 = snsPublishLivePhotoItem.h();
        o.d(strH2);
        String strB = snsPublishLivePhotoItem.b();
        o.d(strB);
        u0 u0VarDa = ((q) u7Var).da(jF, strH2, strB);
        StringBuilder sb7 = new StringBuilder("parse result >> rsp: ");
        s0 s0Var = u0VarDa.f438078a;
        sb7.append(s0Var.f438063a);
        sb7.append(" errCode: ");
        sb7.append(s0Var.f438064b);
        e(sb7.toString());
        if (s0Var.f438063a) {
            SnsMethodCalculate.markStartTimeMs("setParseState", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            snsPublishLivePhotoItem.f161352p = 1;
            SnsMethodCalculate.markEndTimeMs("setParseState", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            long j16 = u0VarDa.f438083f;
            SnsMethodCalculate.markStartTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            snsPublishLivePhotoItem.f161348i = j16;
            SnsMethodCalculate.markEndTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            SnsMethodCalculate.markStartTimeMs("setCoverTimeStampMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            snsPublishLivePhotoItem.f161347h = u0VarDa.f438084g;
            SnsMethodCalculate.markEndTimeMs("setCoverTimeStampMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            String strG2 = snsPublishLivePhotoItem.g();
            o.d(strG2);
            SnsMethodCalculate.markStartTimeMs("makeOkResult$default", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
            SnsMethodCalculate.markStartTimeMs("makeOkResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
            dVar = new v04.d(strG2, 0, "");
            SnsMethodCalculate.markEndTimeMs("makeOkResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
            SnsMethodCalculate.markEndTimeMs("makeOkResult$default", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
        } else {
            SnsMethodCalculate.markStartTimeMs("setParseState", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            snsPublishLivePhotoItem.f161352p = 2;
            SnsMethodCalculate.markEndTimeMs("setParseState", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
            String strG3 = snsPublishLivePhotoItem.g();
            o.d(strG3);
            dVar = new v04.d(strG3, 2, s0Var.toString());
        }
        SnsMethodCalculate.markEndTimeMs("doWorkImpl", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoAnalyzeChain");
        return dVar;
    }

    @Override // x04.c
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoAnalyzeChain");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoAnalyzeChain");
        return "SnsLivePhotoChain.AnalyzeChain";
    }

    @Override // x04.c
    public long c() {
        SnsMethodCalculate.markStartTimeMs("getTimeoutMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoAnalyzeChain");
        SnsMethodCalculate.markEndTimeMs("getTimeoutMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoAnalyzeChain");
        return 5000L;
    }
}
