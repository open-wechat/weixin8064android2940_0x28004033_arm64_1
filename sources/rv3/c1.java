package rv3;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f350058d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(k1 k1Var) {
        super(0);
        this.f350058d = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$mStateSettingLinkTitle$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$mStateSettingLinkTitle$2");
        FrameLayout frameLayoutY = k1.y(this.f350058d);
        TextView textView = frameLayoutY != null ? (TextView) frameLayoutY.findViewById(R.id.s6n) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$mStateSettingLinkTitle$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$mStateSettingLinkTitle$2");
        return textView;
    }
}
