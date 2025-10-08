package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class g1 extends b1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h12.b1, com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        super.initConfig();
        disableWholeExpand();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.foy);
        configHelperRoot.view(R.id.eyy).desc(R.string.f47449dh3);
        configHelperRoot.view(R.id.muu).desc(R.string.edw);
        configHelperRoot.view(R.id.i2v).desc(R.string.f47756ei1);
        configHelperRoot.view(R.id.j0u).desc(R.string.dsm);
        configHelperRoot.view(R.id.gri).desc(R.string.dhu);
        configHelperRoot.view(R.id.s5m).desc(R.string.dx7);
        configHelperRoot.view(R.id.f6e).desc(R.string.f47490dm0);
        configHelperRoot.view(R.id.f6i).descFormat(R.string.f47755ei0).valueByView(R.id.f6i);
        root(R.layout.ar7).view(R.id.bzh).desc(R.string.d_d).type(ViewType.TextView);
        root(R.id.eza).view(R.id.ez6).desc(R.string.d_d);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.ia9);
        configHelperRoot2.view(R.id.iaa).desc(R.string.eci);
        configHelperRoot2.view(R.id.tel).desc(R.string.nny);
        configHelperRoot2.view(R.id.i_z).desc(R.string.dlc);
        root(R.id.f42050ig1).view(R.id.i_h).disableChildren().clickAs(R.id.i_e).desc(new e1(this));
        root(R.id.fqd).view(R.id.fpx).desc(R.string.dz6);
        root(R.id.fo5).view(R.id.fo5).clickAs(R.id.ozm).desc(R.string.egx);
        root(R.id.fas).view(R.id.faw).desc(R.string.dzb);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.f1h);
        configHelperRoot3.view(R.id.f1b).desc(R.string.d_d).disableChildren().clickAs(R.id.f1a);
        configHelperRoot3.view(R.id.f1l).descFormat(R.string.ek6).valueByView(R.id.f1o).disExpand();
        configHelperRoot3.view(R.id.f0u).desc(new f1(this));
    }
}
