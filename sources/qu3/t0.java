package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public String f340377a;

    /* renamed from: b, reason: collision with root package name */
    public final String f340378b;

    /* renamed from: c, reason: collision with root package name */
    public String f340379c;

    /* renamed from: d, reason: collision with root package name */
    public String f340380d;

    public t0(String snsId, String weappUserName, String prerenderWeappPath, String weappPath) {
        kotlin.jvm.internal.o.g(snsId, "snsId");
        kotlin.jvm.internal.o.g(weappUserName, "weappUserName");
        kotlin.jvm.internal.o.g(prerenderWeappPath, "prerenderWeappPath");
        kotlin.jvm.internal.o.g(weappPath, "weappPath");
        this.f340377a = snsId;
        this.f340378b = weappUserName;
        this.f340379c = prerenderWeappPath;
        this.f340380d = weappPath;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$PreRenderCache");
        String str = "[snsId is " + this.f340377a + ", weappUserName is " + this.f340378b + ", prerenderWeappPath is " + this.f340379c + ", weappPath is " + this.f340380d + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper$PreRenderCache");
        return str;
    }
}
