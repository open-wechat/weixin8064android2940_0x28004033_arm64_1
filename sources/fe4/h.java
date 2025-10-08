package fe4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.c7o).view(R.id.jhc).disable();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f45605de3);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.pym);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).descFormat(R.string.l0_).valueByView(R.id.pyo);
        configHelperRoot.view(R.id.qxx).type(viewType).expand(12, 12, 12, 12);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.q2n);
        configHelperRoot2.view(R.id.q2g).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2i).expand(12, 12, 12, 12);
        configHelperRoot2.view(R.id.q2h).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2j).expand(12, 12, 12, 12);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.q2m);
        configHelperRoot3.view(R.id.q2g).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2i);
        configHelperRoot3.view(R.id.q2h).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2j);
        root(R.layout.ddy).view(R.id.q2l).descFormat(R.string.lgl).valueByView(R.id.pxv).valueByView(R.id.pxs);
        root(R.layout.ddx).view(R.id.pxm).desc(new f(this));
        root(R.layout.dea).view(R.id.py6).type(viewType);
        root(R.layout.de9).view(R.id.pyd).descFormat(R.string.lgl).valueByView(R.id.py_).valueByView(R.id.py8);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.layout.deb);
        configHelperRoot4.view(R.id.q2s).desc(new g(this));
        configHelperRoot4.view(R.id.q2s).descFormat(R.string.lgl).valueByView(R.id.pyg).valueByView(R.id.pye);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.layout.de7);
        configHelperRoot5.view(R.id.pyl).type(viewType).descFormat(R.string.l0_).valueByView(R.id.pyn);
        configHelperRoot5.view(R.id.q2g).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2i).expand(12, 12, 12, 12);
        configHelperRoot5.view(R.id.q2h).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2j).expand(12, 12, 12, 12);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.id.pyb);
        configHelperRoot6.view(R.id.pyl).type(viewType).descFormat(R.string.l0_).valueByView(R.id.pyn);
        configHelperRoot6.view(R.id.q2g).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2i).expand(12, 12, 12, 12);
        configHelperRoot6.view(R.id.q2h).type(viewType).descFormat(R.string.l0_).valueByView(R.id.q2j).expand(12, 12, 12, 12);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot7 = root(R.layout.ddu);
        configHelperRoot7.view(R.id.q2e).type(viewType);
        configHelperRoot7.view(R.id.q2f).type(viewType);
        configHelperRoot7.view(R.id.f43801q30).type(viewType);
    }
}
