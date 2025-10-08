package ev3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import mx3.k1;
import mx3.l1;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a */
    public int f224273a;

    /* renamed from: b */
    public int f224274b;

    @k1
    private y brandPreludeInfo;

    /* renamed from: c */
    public int f224275c;

    @l1
    private List<b0> topicInfoList;

    /* JADX WARN: Removed duplicated region for block: B:231:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x022c A[EDGE_INSN: B:299:0x022c->B:235:0x022c BREAK  A[LOOP:0: B:229:0x020a->B:292:0x035e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x035e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final ev3.v c(java.util.Map r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ev3.v.c(java.util.Map, java.lang.String):ev3.v");
    }

    public final y a() {
        SnsMethodCalculate.markStartTimeMs("getBrandPreludeInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        y yVar = this.brandPreludeInfo;
        SnsMethodCalculate.markEndTimeMs("getBrandPreludeInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        return yVar;
    }

    public final List b() {
        SnsMethodCalculate.markStartTimeMs("getTopicInfoList", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        List<b0> list = this.topicInfoList;
        SnsMethodCalculate.markEndTimeMs("getTopicInfoList", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        return list;
    }

    public final void d(y yVar) {
        SnsMethodCalculate.markStartTimeMs("setBrandPreludeInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        this.brandPreludeInfo = yVar;
        SnsMethodCalculate.markEndTimeMs("setBrandPreludeInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
    }

    public final void e(List list) {
        SnsMethodCalculate.markStartTimeMs("setTopicInfoList", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
        this.topicInfoList = list;
        SnsMethodCalculate.markEndTimeMs("setTopicInfoList", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicInfo");
    }
}
