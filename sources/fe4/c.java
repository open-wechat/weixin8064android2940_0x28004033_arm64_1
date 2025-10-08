package fe4;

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
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.d59);
        configHelperRoot.view(R.id.o_w).disable();
        configHelperRoot.view(R.id.p_x).disable();
        configHelperRoot.view(R.id.f43769pa4).descFormat(R.string.f49234kf4).valueByString(R.string.kf9).valueByView(R.id.f42318jl3);
        ViewSetter viewSetterExpand = configHelperRoot.view(R.id.ac_).expand(12, 12, 12, 12);
        ViewType viewType = ViewType.Button;
        viewSetterExpand.type(viewType).desc(R.id.aca);
        configHelperRoot.view(R.id.f43768pa3).expand(12, 12, 12, 12).type(viewType);
        configHelperRoot.focusFirst(R.id.f43769pa4);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.d5b);
        configHelperRoot2.view(R.id.acc).descFormat(R.string.jpo).valueByView(R.id.f43810pf5).valueByView(R.id.acd).valueByView(R.id.h0a).valueByView(R.id.h0b).type(viewType);
        configHelperRoot2.view(R.id.ixo).disable();
        view(R.id.f42346jq4, R.id.f43810pf5).disable();
        ViewSetter viewSetterDesc = view(R.id.f42346jq4, R.id.pbn).desc(new a(this));
        ViewType viewType2 = ViewType.TextView;
        viewSetterDesc.type(viewType2);
        configHelperRoot2.view(R.id.iw9).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.d58);
        configHelperRoot3.view(R.id.acc).descFormat(R.string.jpo).valueByView(R.id.f43810pf5).valueByView(R.id.acd).valueByView(R.id.h0a).valueByView(R.id.h0b).type(viewType);
        configHelperRoot3.view(R.id.itw).disable();
        view(R.id.ach, R.id.f43810pf5).disable();
        view(R.id.ach, R.id.pbn).desc(new b(this)).type(viewType2);
        configHelperRoot3.view(R.id.f40941e15).expand(12, 12, 12, 12).type(viewType);
        configHelperRoot3.view(R.id.f40938e12).expand(12, 12, 12, 12).type(viewType);
        configHelperRoot3.view(R.id.itx).descFormat(R.string.klb).valueByView(R.id.ity).valueByView(R.id.itx).expand(12, 12, 12, 12).type(viewType);
        root(R.layout.d96).view(R.id.keyboard_animation_action).type(viewType).descFormat(R.string.l0_).valueByKey("keyboard_title_key");
        root(R.layout.btw).view(R.id.iwt).type(viewType).desc(R.string.b9a);
        root(R.layout.f44003b9).view(R.id.f39223fq).desc(R.string.krj);
    }
}
