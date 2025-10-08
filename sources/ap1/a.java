package ap1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public class a extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.bxp).disable(R.id.jlt);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.z7);
        configHelperRoot.disable(R.id.root_view);
        configHelperRoot.disable(R.id.c2k);
        configHelperRoot.disable(R.id.b6);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.c32);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        configHelperRoot.view(R.id.c34).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.d85);
        configHelperRoot2.view(R.id.pbn).type(ViewType.TextView).descFormat(R.string.b_z).valueByView(R.id.pf5).valueByView(R.id.pbn).valueByString(R.string.b9x);
        configHelperRoot2.disable(R.id.pf5);
    }
}
