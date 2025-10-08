package fe4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.d72);
        configHelperRoot.view(R.id.iw2).descFormat(R.string.l0_).valueByView(R.id.iw3);
        configHelperRoot.disable(R.id.iw3);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.iuu);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).descFormat(R.string.l0_).valueByView(R.id.iuv);
        configHelperRoot.view(R.id.ivw).desc(new d(this));
        configHelperRoot.disable(R.id.ivz);
        configHelperRoot.view(R.id.ivl).descFormat(R.string.l0_).valueByView(R.id.ivm);
        configHelperRoot.disable(R.id.ivm);
        configHelperRoot.disable(R.id.ivk);
        configHelperRoot.view(R.id.iw4).type(viewType).descFormat(R.string.l0_).valueByView(R.id.iw5);
        configHelperRoot.disable(R.id.iw5);
        configHelperRoot.view(R.id.ium).type(viewType).descFormat(R.string.l0b).valueByView(R.id.iur).valueByView(R.id.jl3).valueByView(R.id.iwv);
        root(R.layout.c2f).disable(R.id.jl3);
        configHelperRoot.disable(R.id.iur);
        configHelperRoot.disable(R.id.iuq);
        configHelperRoot.disable(R.id.iut);
        configHelperRoot.disable(R.id.ius);
        configHelperRoot.disable(R.id.iww);
        root(R.layout.bt_).view(R.id.hzi).type(viewType).descFormat(R.string.klb).valueByView(R.id.iuz).valueByView(R.id.iux);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.btk);
        configHelperRoot2.disable(R.id.iwx);
        configHelperRoot2.view(R.id.ix9).type(viewType).descFormat(R.string.l0_).valueByView(R.id.ix8);
        configHelperRoot2.view(R.id.ix1).type(viewType).descFormat(R.string.kwz).valueByView(R.id.ix2).valueByView(R.id.ix4).valueByView(R.id.ix0).valueByView(R.id.ix3);
        configHelperRoot.view(R.id.iv9).type(viewType).descFormat(R.string.l0_).valueByView(R.id.iv_);
        configHelperRoot.view(R.id.iv6).type(viewType).descFormat(R.string.l0_).valueByView(R.id.iv7);
        configHelperRoot.view(R.id.iva).type(viewType).descFormat(R.string.l0_).valueByView(R.id.ivb);
        root(R.layout.b9).view(R.id.fq).desc(R.string.krj);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.d76);
        configHelperRoot3.view(R.id.iu_).type(viewType).descFormat(R.string.l0b).valueByView(R.id.pf5).valueByView(R.id.iu9).valueByView(R.id.h0a);
        configHelperRoot3.disable(R.id.iu9);
        configHelperRoot3.disable(R.id.h0a);
        configHelperRoot3.disable(R.id.ixf);
        configHelperRoot3.disable(R.id.ixe);
        configHelperRoot3.disable(R.id.j8i);
        configHelperRoot3.disable(R.id.ixn);
        configHelperRoot3.disable(R.id.iua);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.layout.d96);
        configHelperRoot4.disable(R.id.keyboard_base);
        configHelperRoot4.view(R.id.keyboard_action).type(viewType);
        configHelperRoot4.view(R.id.keyboard_animation_action).type(viewType).descFormat(R.string.l0_).valueByKey("keyboard_title_key");
        root(R.layout.d75).disable(R.id.pf5);
        configHelperRoot3.view(R.id.ixr).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.layout.btw);
        configHelperRoot5.view(R.id.iwt).type(viewType);
        configHelperRoot5.focusFirst(R.id.ixu);
        configHelperRoot3.view(R.id.iwg).type(ViewType.TextView).descFormat(R.string.klb).valueByView(R.id.iwi).valueByView(R.id.iwh);
        configHelperRoot3.disable(R.id.iwi);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.layout.d74);
        configHelperRoot6.view(R.id.st).descFormat(R.string.klb).valueByView(R.id.t1).valueByView(R.id.t0);
        configHelperRoot6.focusFirst(R.id.nrn);
    }
}
