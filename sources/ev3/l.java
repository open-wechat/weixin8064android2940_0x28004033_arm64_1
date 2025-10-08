package ev3;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundCornerFrameLayout;

/* loaded from: classes4.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f224251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(u uVar) {
        super(0);
        this.f224251d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mBrandPreludeLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mBrandPreludeLayout$2");
        FrameLayout frameLayoutY = u.y(this.f224251d);
        RoundCornerFrameLayout roundCornerFrameLayout = frameLayoutY != null ? (RoundCornerFrameLayout) frameLayoutY.findViewById(R.id.sha) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mBrandPreludeLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mBrandPreludeLayout$2");
        return roundCornerFrameLayout;
    }
}
