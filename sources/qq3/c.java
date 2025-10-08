package qq3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        SnsMethodCalculate.markStartTimeMs("initConfig", "com.tencent.mm.plugin.sns.accessibility.SnsTimeLineUIAccessibility");
        root(R.layout.csp).view(R.id.h9t).disable();
        root(R.layout.cra).view(R.id.n7l).desc(R.string.j5m);
        ViewSetter viewSetterView = view(R.id.f39634r2, R.id.f39634r2);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        viewSetterView.desc(R.string.j9m);
        viewSetterView.expand(0, 12, 20, 12);
        ViewSetter viewSetterView2 = view(R.id.f39581pi, R.id.f39581pi);
        viewSetterView2.type(viewType);
        viewSetterView2.desc(R.string.j9y);
        view(R.id.f39589pt, R.id.f39589pt).desc(R.string.jd9);
        view(R.id.r_, R.id.r_).desc(R.string.jf_);
        view(R.id.n96, R.id.f41785hc1).desc(R.string.f46395ul);
        view(R.id.n96, R.id.f41784hc0).desc(R.string.f46395ul);
        SnsMethodCalculate.markEndTimeMs("initConfig", "com.tencent.mm.plugin.sns.accessibility.SnsTimeLineUIAccessibility");
    }
}
