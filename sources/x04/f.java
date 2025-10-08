package x04;

import br.q;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import vj.u7;

/* loaded from: classes4.dex */
public final class f extends c {
    @Override // x04.c
    public Object a(SnsPublishLivePhotoItem snsPublishLivePhotoItem, Continuation continuation) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("doWorkImpl", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoCheckChain");
        e("CheckChain doWork start >> threadName: " + Thread.currentThread().getName());
        boolean zI = snsPublishLivePhotoItem.i();
        StringBuilder sb6 = new StringBuilder("doWorkImpl >> mediaId: ");
        sb6.append(snsPublishLivePhotoItem.f());
        sb6.append(" parseFinish: ");
        sb6.append(zI);
        sb6.append(" duration: ");
        SnsMethodCalculate.markStartTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        long j16 = snsPublishLivePhotoItem.f161348i;
        SnsMethodCalculate.markEndTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        sb6.append(j16);
        sb6.append(" path: ");
        sb6.append(snsPublishLivePhotoItem.h());
        e(sb6.toString());
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(snsPublishLivePhotoItem.h(), true);
        e("doWorkImpl >> mediaInfo: " + bVarC);
        ((q) ((u7) n0.c(u7.class))).getClass();
        long jC = oo.b.f321161a.c();
        int i16 = bVarC.f152630a;
        if (i16 != 0 && i16 <= jC) {
            String strG = snsPublishLivePhotoItem.g();
            o.d(strG);
            SnsMethodCalculate.markStartTimeMs("makeOkResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
            v04.d dVar = new v04.d(strG, 0, "is check finish");
            SnsMethodCalculate.markEndTimeMs("makeOkResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult$Companion");
            SnsMethodCalculate.markEndTimeMs("doWorkImpl", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoCheckChain");
            return dVar;
        }
        d("duration is invalid");
        String strG2 = snsPublishLivePhotoItem.g();
        o.d(strG2);
        StringBuilder sb7 = new StringBuilder("duration error :");
        SnsMethodCalculate.markStartTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        long j17 = snsPublishLivePhotoItem.f161348i;
        SnsMethodCalculate.markEndTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
        sb7.append(j17);
        v04.d dVar2 = new v04.d(strG2, 1, sb7.toString());
        SnsMethodCalculate.markEndTimeMs("doWorkImpl", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoCheckChain");
        return dVar2;
    }

    @Override // x04.c
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoCheckChain");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoCheckChain");
        return "SnsLivePhotoChain.CheckChain";
    }

    @Override // x04.c
    public long c() {
        SnsMethodCalculate.markStartTimeMs("getTimeoutMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoCheckChain");
        SnsMethodCalculate.markEndTimeMs("getTimeoutMs", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoCheckChain");
        return 1000L;
    }
}
