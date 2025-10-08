package pq3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p3 implements eq4.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u3 f330038a;

    public p3(u3 u3Var) {
        this.f330038a = u3Var;
    }

    @Override // eq4.g0
    public void a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVisibleChange", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$2");
        SnsMethodCalculate.markStartTimeMs("access$getSeekBarBgImg$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        ImageView imageView = this.f330038a.f330080b;
        SnsMethodCalculate.markEndTimeMs("access$getSeekBarBgImg$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (imageView != null) {
            imageView.setVisibility(z16 ? 0 : 4);
        }
        SnsMethodCalculate.markEndTimeMs("onVisibleChange", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$2");
    }
}
