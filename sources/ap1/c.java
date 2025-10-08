package ap1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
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
        root(R.layout.f44751za).disable(android.R.id.list);
        root(R.layout.f44758zh).view(R.id.kqs).disableChildren().desc(new b(this));
        root(R.layout.f44752zb).disable(R.id.c3_);
        ViewSetter viewSetterView = root(R.layout.z_).view(R.id.aa_);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).desc(R.string.b9a);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44753zc);
        configHelperRoot.disable(R.id.c3s);
        configHelperRoot.disable(R.id.c3c);
        configHelperRoot.view(R.id.c4j).type(viewType).desc(R.string.b4l);
        configHelperRoot.view(R.id.c3a).type(viewType).desc(R.string.hpz);
        configHelperRoot.view(R.id.c5o).type(viewType);
        configHelperRoot.view(R.id.c3z).type(viewType);
        configHelperRoot.view(R.id.c1e).type(viewType).desc(R.string.b_e).disableChildren();
        configHelperRoot.view(R.id.c36).descFormat(R.string.b_y).valueByView(R.id.c37).valueByView(R.id.c36);
        root(R.layout.c7o).view(R.id.ohv).type(viewType).desc(R.string.b9a);
        root(R.layout.a3s).view(R.id.ohv).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f44757zg);
        ViewSetter viewSetterView2 = configHelperRoot2.view(R.id.nrq);
        ViewType viewType2 = ViewType.TextView;
        viewSetterView2.type(viewType2);
        configHelperRoot2.view(R.id.nrp).type(viewType2);
        root(2306886).disable(2306886);
        root(2306885).disable(2306885);
        focusOrder().next(android.R.id.text1);
    }
}
