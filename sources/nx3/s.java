package nx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s extends u {

    /* renamed from: s1, reason: collision with root package name */
    public int f315219s1;

    /* renamed from: t1, reason: collision with root package name */
    public int f315220t1;

    /* renamed from: u1, reason: collision with root package name */
    public long f315221u1;

    /* renamed from: v1, reason: collision with root package name */
    public String f315222v1;

    /* renamed from: w1, reason: collision with root package name */
    public String f315223w1;

    /* renamed from: x1, reason: collision with root package name */
    public String f315224x1;

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompSmartPhoneBtnInfo");
        StringBuffer stringBuffer = new StringBuffer("[sid:");
        stringBuffer.append(this.f315219s1);
        stringBuffer.append(", compId:");
        stringBuffer.append(this.f315220t1);
        stringBuffer.append(", aid:");
        stringBuffer.append(this.f315221u1);
        stringBuffer.append(", traceId:");
        stringBuffer.append(this.f315222v1);
        stringBuffer.append(", pageId:");
        stringBuffer.append(this.f315224x1);
        stringBuffer.append(", uxinfo:");
        stringBuffer.append(this.f315223w1);
        stringBuffer.append("]");
        String string = stringBuffer.toString();
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompSmartPhoneBtnInfo");
        return string;
    }
}
