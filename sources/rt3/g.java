package rt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g extends f {

    /* renamed from: e, reason: collision with root package name */
    public String f349559e;

    @Override // rt3.f
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.UrlPreloadItem");
        String str = "UrlItem[" + super.toString() + ", url=" + this.f349559e + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.UrlPreloadItem");
        return str;
    }
}
