package sf3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class k extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.e1f);
        ViewSetter viewSetterCheckOn = configHelperRoot.view(R.id.tx2).clickAs(R.id.n_y).checkOn(g.f355713d);
        ViewType viewType = ViewType.CheckBox;
        viewSetterCheckOn.type(viewType);
        configHelperRoot.view(R.id.tz_).clickAs(R.id.nxq).checkOn(h.f355714d).type(viewType);
        configHelperRoot.view(R.id.kdq).clickAs(R.id.kdu).checkOn(i.f355715d).type(viewType);
        configHelperRoot.disable(R.id.kdu);
        configHelperRoot.view(R.id.tk_).clickAs(R.id.ke3).checkOn(j.f355716d).type(viewType);
        configHelperRoot.disable(R.id.ke3);
    }
}
