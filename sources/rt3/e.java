package rt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class e extends f {

    /* renamed from: e, reason: collision with root package name */
    public q84 f349554e;

    @Override // rt3.f
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.MediaPreloadItem");
        StringBuilder sb6 = new StringBuilder("MediaItem[");
        sb6.append(super.toString());
        sb6.append(", mediaId=");
        q84 q84Var = this.f349554e;
        sb6.append(q84Var != null ? q84Var.f408099d : null);
        sb6.append(", mediaType=");
        q84 q84Var2 = this.f349554e;
        sb6.append(q84Var2 != null ? Integer.valueOf(q84Var2.S) : null);
        sb6.append(']');
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.MediaPreloadItem");
        return string;
    }
}
