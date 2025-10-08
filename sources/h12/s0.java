package h12;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class s0 extends b1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h12.b1, com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        super.initConfig();
        Context context = a3.f181960a;
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.eje);
        configHelperRoot.view(R.id.muu).desc(R.string.edw);
        configHelperRoot.view(R.id.f41097ek2).desc(R.string.dmm);
        configHelperRoot.view(R.id.iri).desc(R.string.dq9);
        configHelperRoot.view(R.id.er_).desc(R.string.f47395d84);
        configHelperRoot.view(R.id.jyz).desc(R.string.dz6);
        configHelperRoot.view(R.id.el7).desc(R.string.dsm);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.fgb);
        configHelperRoot2.view(R.id.fgv).desc(R.string.d_d);
        ViewSetter viewSetterExpand = configHelperRoot2.view(R.id.f41356fn5).desc(new m0(context)).expand(12, 12, 12, 12);
        ViewType viewType = ViewType.TextView;
        viewSetterExpand.type(viewType);
        configHelperRoot2.view(R.id.f41296fg5).desc(R.string.e58);
        ViewSetter viewSetterView = configHelperRoot2.view(R.id.fga);
        viewSetterView.desc(n0.f258015d);
        viewSetterView.disableChildren();
        configHelperRoot2.view(R.id.fmw).expand(12, 4, 12, 4).descFormat(R.string.e69).valueByView(R.id.fmx).type(viewType);
        configHelperRoot2.view(R.id.foo).expand(12, 4, 12, 4);
        configHelperRoot2.view(R.id.l0q).expand(12, 4, 12, 4);
        ViewSetter viewSetterView2 = configHelperRoot2.view(R.id.eqd);
        ViewType viewType2 = ViewType.Button;
        viewSetterView2.type(viewType2).desc(o0.f258018d);
        configHelperRoot2.view(R.id.fg_).desc(R.string.e5f);
        disableWholeExpand();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.etf);
        configHelperRoot3.view(R.id.esq).descFormat(R.string.dfp).valueByView(R.id.ess).disableChildren();
        configHelperRoot3.view(R.id.esw).descFormat(R.string.dfp).valueByView(R.id.esy).disableChildren();
        configHelperRoot3.view(R.id.et5).descFormat(R.string.dfp).valueByView(R.id.et7).disableChildren();
        configHelperRoot3.view(R.id.eta).descFormat(R.string.dfp).valueByView(R.id.ete).disableChildren();
        configHelperRoot3.view(R.id.fmm).descFormat(R.string.e2k).valueByView(R.id.fmn).disableChildren();
        focusOrder().next(R.id.esq).next(R.id.esw).next(R.id.et5).next(R.id.eta).next(R.id.fmm);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.id.erl);
        configHelperRoot4.view(R.id.erl).disable();
        configHelperRoot4.view(R.id.f41141es1).desc(new p0(context));
        configHelperRoot4.view(R.id.f41142es2).desc(new q0(context));
        configHelperRoot4.view(R.id.f41143es3).desc(new r0(context));
        configHelperRoot4.view(R.id.epo).desc(R.string.eb_).type(viewType2);
        configHelperRoot4.view(R.id.eps).disable();
        root(R.id.i6_).view(R.id.i6_).disableChildren().clickAs(R.id.igy).desc(R.string.d_e);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.id.f41103el2);
        configHelperRoot5.view(R.id.fnd).desc(R.string.d6b);
        configHelperRoot5.view(R.id.fng).desc(R.string.d4m);
        configHelperRoot5.view(R.id.ekd).desc(R.string.d_d);
        configHelperRoot5.view(R.id.ekj).descFormat(R.string.dfp).valueByView(R.id.ekk).disableChildren();
        focusOrder().next(R.id.ekj).next(R.id.ekv);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.id.ely);
        configHelperRoot6.view(R.id.fcp).desc(R.string.d6h);
        configHelperRoot6.view(R.id.f43756p85).desc(R.string.dza);
        configHelperRoot6.view(R.id.jg_).desc(R.string.dz7).type(viewType);
        configHelperRoot6.view(R.id.f39425l9).desc(R.string.f47592dz4).type(viewType);
    }
}
