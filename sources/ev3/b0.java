package ev3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import mx3.k1;

/* loaded from: classes4.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public int f224228a;

    /* renamed from: b, reason: collision with root package name */
    public int f224229b;

    @k1(resType = 2)
    private String bottomImageUrl;

    @k1(resType = 2)
    private String bottomImageUrlDark;

    /* renamed from: c, reason: collision with root package name */
    public int f224230c;

    @k1(resType = 5)
    private AdClickActionInfo clickActionInfo;

    /* renamed from: d, reason: collision with root package name */
    public int f224231d;

    @k1(resType = 2)
    private String topicUrl;

    @k1(resType = 2)
    private String topicUrlDark;

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getBottomImageUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        String str = this.bottomImageUrl;
        SnsMethodCalculate.markEndTimeMs("getBottomImageUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getBottomImageUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        String str = this.bottomImageUrlDark;
        SnsMethodCalculate.markEndTimeMs("getBottomImageUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        return str;
    }

    public final AdClickActionInfo c() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        return adClickActionInfo;
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("getTopicUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        String str = this.topicUrl;
        SnsMethodCalculate.markEndTimeMs("getTopicUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        return str;
    }

    public final String e() {
        SnsMethodCalculate.markStartTimeMs("getTopicUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        String str = this.topicUrlDark;
        SnsMethodCalculate.markEndTimeMs("getTopicUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        return str;
    }

    public final void f(String str) {
        SnsMethodCalculate.markStartTimeMs("setBottomImageUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        this.bottomImageUrl = str;
        SnsMethodCalculate.markEndTimeMs("setBottomImageUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
    }

    public final void g(String str) {
        SnsMethodCalculate.markStartTimeMs("setBottomImageUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        this.bottomImageUrlDark = str;
        SnsMethodCalculate.markEndTimeMs("setBottomImageUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
    }

    public final void h(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        this.clickActionInfo = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
    }

    public final void i(String str) {
        SnsMethodCalculate.markStartTimeMs("setTopicUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        this.topicUrl = str;
        SnsMethodCalculate.markEndTimeMs("setTopicUrl", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
    }

    public final void j(String str) {
        SnsMethodCalculate.markStartTimeMs("setTopicUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
        this.topicUrlDark = str;
        SnsMethodCalculate.markEndTimeMs("setTopicUrlDark", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.TopicInfo");
    }
}
