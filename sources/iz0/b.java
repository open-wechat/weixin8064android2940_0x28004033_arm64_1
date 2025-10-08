package iz0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class b extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.a0);
        configHelperRoot.focusFirst(R.id.oc5);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.bs9);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        root(R.layout.bnl).disable(R.id.pbn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.bnn);
        configHelperRoot2.disable(R.id.hu4);
        configHelperRoot2.disable(R.id.htb);
        configHelperRoot2.disable(R.id.ht_);
        configHelperRoot2.disable(R.id.htw);
        configHelperRoot2.focusFirst(R.id.htv);
        configHelperRoot2.view(R.id.htv).type(viewType);
        ViewSetter viewSetterView2 = configHelperRoot2.view(R.id.hu3);
        ViewType viewType2 = ViewType.EditText;
        viewSetterView2.type(viewType2).descFormat(R.string.g_a).valueByKey("LAUNCH_AA_TOTAL_MONEY_EDIT_FORM_VALUE_KEY").valueByView(R.id.hu2);
        configHelperRoot2.view(R.id.htj).type(viewType).descFormat(R.string.jpm).valueByView(R.id.htk).valueByView(R.id.htl);
        configHelperRoot2.view(R.id.hua).type(viewType).descFormat(R.string.jpm).valueByView(R.id.htg).valueByView(R.id.htf);
        configHelperRoot2.view(R.id.hu1).clickAs(R.id.htz);
        configHelperRoot2.view(R.id.hue).desc(a.f275159d);
        configHelperRoot2.view(R.id.chd).type(viewType).desc(R.string.gac);
        root(R.layout.bnj).view(R.id.m87).descFormat(R.string.jpm).valueByView(R.id.ove).valueByView(R.id.sp);
        root(R.layout.a0c).disable(R.id.gz0);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.bk);
        configHelperRoot3.view(R.id.oct).descFormat(R.string.jpl).valueByView(android.R.id.text1);
        configHelperRoot3.disable(android.R.id.text1);
        configHelperRoot3.focusOrder().next(R.id.actionbar_up_indicator).next(R.id.oct);
        root(R.layout.bni).view(R.id.bxl).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.layout.bnh);
        configHelperRoot4.disable(R.id.m7g);
        configHelperRoot4.disable(R.id.a9m);
        configHelperRoot4.disable(R.id.hti);
        configHelperRoot4.view(R.id.ovf).type(ViewType.TextView).descFormat(R.string.jpm).valueByView(R.id.ove).valueByView(R.id.nr2);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.layout.c92);
        configHelperRoot5.disable(R.id.krz);
        configHelperRoot5.disable(R.id.krs);
        configHelperRoot5.focusFirst(R.id.kse);
        configHelperRoot5.view(R.id.ks3).descFormat(R.string.jpm).valueByView(R.id.ks6).valueByView(R.id.k6j);
        configHelperRoot5.view(R.id.ksi).type(viewType);
        configHelperRoot5.view(R.id.krw).type(viewType);
        configHelperRoot5.view(R.id.krr).type(viewType);
        root(R.layout.c91).disable(R.id.ks_);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.layout.aa);
        configHelperRoot6.disable(R.id.b5);
        configHelperRoot6.disable(R.id.m7l);
        configHelperRoot6.view(R.id.lu).type(viewType);
        configHelperRoot6.view(R.id.b7).type(viewType2).descFormat(R.string.jpl).valueByKey("REMITTANCE_AA_MONEY_EDIT_FORM_VALUE_KEY");
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot7 = root(R.layout.d85);
        configHelperRoot7.disable(R.id.pf5);
        configHelperRoot7.disable(R.id.pbn);
        root(R.layout.b9).view(R.id.fq).desc(R.string.krj);
        root(R.layout.a9).view(R.id.az).type(viewType).desc(R.string.a6);
    }
}
