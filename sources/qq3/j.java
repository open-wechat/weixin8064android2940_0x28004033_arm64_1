package qq3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMNeat7extView;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class j extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final String B3(View layout) {
        SnsMethodCalculate.markStartTimeMs("handleDescRead", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility");
        o.g(layout, "layout");
        String string = ((MMNeat7extView) layout.findViewById(R.id.f40666cu2)).getContentDescription().toString();
        SnsMethodCalculate.markEndTimeMs("handleDescRead", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility");
        return string;
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        SnsMethodCalculate.markStartTimeMs("initConfig", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility");
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.ctm);
        configHelperRoot.view(R.id.cuh).desc(new d(this)).disableChildren();
        configHelperRoot.view(R.id.haa).desc(new e(this)).disableChildren();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f45514ct1);
        configHelperRoot2.view(R.id.cuh).desc(new f(this)).disableChildren();
        configHelperRoot2.view(R.id.haa).desc(new g(this)).disableChildren();
        configHelperRoot2.view(R.id.hab).desc(new h(this)).disableChildren();
        configHelperRoot2.view(R.id.hac).desc(new i(this)).disableChildren();
        SnsMethodCalculate.markEndTimeMs("initConfig", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility");
    }
}
