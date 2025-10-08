package q73;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class d extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.c3c);
        configHelperRoot.view(R.id.hf7).descFormat(R.string.h1w).valueByView(R.id.hf8);
        configHelperRoot.view(R.id.n0_).desc(a.f333579d);
        configHelperRoot.view(R.id.n0a).disable();
        configHelperRoot.view(R.id.hef).disable();
        configHelperRoot.view(R.id.hf6).disable();
        root(R.layout.bvq).view(R.id.jcb).descFormat(R.string.h2_).valueByView(R.id.a_m);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.c3_);
        configHelperRoot2.view(R.id.jwd).descFormat(R.string.h1t).valueByView(R.id.h7c);
        configHelperRoot2.view(R.id.h7c).disable();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.c38);
        configHelperRoot3.view(R.id.gdh).desc(new b(this));
        configHelperRoot3.view(R.id.f41548ge1).desc(new c(this));
    }
}
