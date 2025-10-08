package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class v extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.kud);
        configHelperRoot.view(R.id.kuc);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.csb);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).clickAs(R.id.csa).desc(R.string.boo);
        root(R.id.kua).view(R.id.kuc).type(viewType);
        view(R.id.cdj, R.id.cdj).desc(R.string.gxy).disableChildren().type(viewType);
    }
}
