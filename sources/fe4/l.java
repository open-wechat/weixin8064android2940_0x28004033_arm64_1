package fe4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class l extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.d5_);
        configHelperRoot.view(R.id.oxh).disableChildren();
        configHelperRoot.focusFirst(R.id.oxh);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f44277jl);
        configHelperRoot2.view(R.id.cgi).disable();
        configHelperRoot2.view(R.id.mfy).disable();
        configHelperRoot2.view(R.id.lkc).disable();
        configHelperRoot2.view(R.id.oct).disable();
        configHelperRoot2.view(R.id.juu).disableChildren().clickAs(R.id.btf).desc(j.f228422d).checkOn(k.f228423d);
        root(R.id.f39264gp).view(R.id.oct).disable();
    }
}
