package nx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i extends u {

    /* renamed from: s1, reason: collision with root package name */
    public String f315153s1;

    /* renamed from: t1, reason: collision with root package name */
    public String f315154t1;

    /* renamed from: u1, reason: collision with root package name */
    public long f315155u1;

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompGetHBCoverBtnInfo");
        StringBuffer stringBuffer = new StringBuffer("[disableWording:");
        stringBuffer.append(this.f315153s1);
        stringBuffer.append(", hbCoverId:");
        stringBuffer.append(this.f315154t1);
        stringBuffer.append(", disableTime:");
        stringBuffer.append(this.f315155u1);
        stringBuffer.append("]");
        String string = stringBuffer.toString();
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompGetHBCoverBtnInfo");
        return string;
    }
}
