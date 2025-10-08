package g43;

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
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.bw5);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.jkg);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).desc(R.string.kmv);
        configHelperRoot.view(R.id.jkk).type(viewType).descFormat(R.string.l0b).valueByView(R.id.jkm).valueByView(R.id.f43771pb0).valueByView(R.id.f42318jl3);
        configHelperRoot.focusFirst(R.id.jkg);
        configHelperRoot.disable(R.id.jkm);
        configHelperRoot.disable(R.id.f43771pb0);
        configHelperRoot.disable(R.id.f42318jl3);
        configHelperRoot.disable(R.id.paz);
        root(R.layout.c2f).disable(R.id.f42318jl3);
        root(R.layout.bvt).view(R.id.j9i).desc(a.f236040d);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f45286bw0);
        configHelperRoot2.view(R.id.j9t).type(viewType).desc(new b(this));
        configHelperRoot2.disable(R.id.j9s);
        root(R.layout.f44003b9).view(R.id.f39223fq).desc(R.string.krj);
    }
}
