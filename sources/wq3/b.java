package wq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import s65.u1;

/* loaded from: classes4.dex */
public final class b implements u1 {

    /* renamed from: a */
    public final /* synthetic */ d f394302a;

    public b(d dVar) {
        this.f394302a = dVar;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$mPagUpdateListener$1");
        d dVar = this.f394302a;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        long j16 = dVar.f394312i;
        SnsMethodCalculate.markEndTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        if (j16 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            dVar.f394312i = jCurrentTimeMillis;
            SnsMethodCalculate.markEndTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        }
        SnsMethodCalculate.markStartTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        int i16 = dVar.f394311h;
        SnsMethodCalculate.markEndTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markStartTimeMs("setMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        dVar.f394311h = i16 + 1;
        SnsMethodCalculate.markEndTimeMs("setMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markStartTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        int i17 = dVar.f394311h;
        SnsMethodCalculate.markEndTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        if (i17 >= 30) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            long j17 = dVar.f394312i;
            SnsMethodCalculate.markEndTimeMs("getMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            long j18 = jCurrentTimeMillis2 - j17;
            if (j18 != 0) {
                SnsMethodCalculate.markStartTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                int i18 = dVar.f394311h;
                SnsMethodCalculate.markEndTimeMs("getMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                float f16 = (i18 * 1000.0f) / j18;
                SnsMethodCalculate.markStartTimeMs("getMFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                int i19 = dVar.f394313j;
                SnsMethodCalculate.markEndTimeMs("getMFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                if (f16 < i19) {
                    SnsMethodCalculate.markStartTimeMs("setMFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                    dVar.f394313j = (int) f16;
                    SnsMethodCalculate.markEndTimeMs("setMFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                }
            }
            SnsMethodCalculate.markStartTimeMs("setMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            dVar.f394311h = 0;
            SnsMethodCalculate.markEndTimeMs("setMFrameCount", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            SnsMethodCalculate.markStartTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            dVar.f394312i = 0L;
            SnsMethodCalculate.markEndTimeMs("setMFrameStartTime", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$mPagUpdateListener$1");
    }
}
