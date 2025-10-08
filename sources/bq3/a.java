package bq3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.jzy);
        configHelperRoot.view(R.id.jzx).desc(R.string.j1w);
        configHelperRoot.view(R.id.k0w).desc(R.string.j3g);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.kd8);
        configHelperRoot2.view(R.id.kdk).desc(R.string.j1w);
        configHelperRoot2.view(R.id.kdl).desc(R.string.j3g);
    }
}
