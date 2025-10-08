package xk3;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes6.dex */
public class k0 extends MMBaseAccessibilityConfig {
    public k0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44281jp);
        configHelperRoot.disable(R.id.adi);
        configHelperRoot.disable(R.id.adj);
        configHelperRoot.disable(R.id.adk);
        configHelperRoot.disable(R.id.adl);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.ax7);
        configHelperRoot2.disable(R.id.ax7);
        configHelperRoot2.disable(R.id.pel);
        configHelperRoot2.disable(R.id.pcd);
        configHelperRoot.focusOrder().next(R.id.f43810pf5);
        configHelperRoot.focusOrder().next(R.id.pbn);
        configHelperRoot.focusOrder().next(R.id.pcg).next(R.id.k3p);
        configHelperRoot2.view(R.id.pcg).expand(12, 12, 12, 12);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.ax6);
        configHelperRoot3.disable(R.id.ax6);
        configHelperRoot3.disable(R.id.pel);
        configHelperRoot3.disable(R.id.pcd);
        configHelperRoot3.focusOrder().next(R.id.f43810pf5);
        configHelperRoot3.focusOrder().next(R.id.pbn);
        configHelperRoot3.focusOrder().next(R.id.pcg);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.id.ax5);
        configHelperRoot4.disable(R.id.adh);
        configHelperRoot4.disable(R.id.f43810pf5);
        configHelperRoot4.disable(R.id.pel);
        configHelperRoot4.disable(R.id.pci);
        configHelperRoot4.disable(R.id.pbn);
        View viewFindViewById = findViewById(R.id.ax5);
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.f43810pf5);
        TenpaySecureEditText tenpaySecureEditText = (TenpaySecureEditText) viewFindViewById.findViewById(R.id.pbn);
        tenpaySecureEditText.setAccessibilityDelegate(new j0(this));
        ViewSetter viewSetterView = configHelperRoot4.view(R.id.ax5);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).desc(new h0(this, textView, tenpaySecureEditText));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.id.f40168ax4);
        configHelperRoot5.disable(R.id.pcd);
        configHelperRoot5.disable(R.id.f43810pf5);
        configHelperRoot5.disable(R.id.pel);
        configHelperRoot5.disable(R.id.pci);
        configHelperRoot5.disable(R.id.pbn);
        View viewFindViewById2 = findViewById(R.id.f40168ax4);
        TextView textView2 = (TextView) viewFindViewById2.findViewById(R.id.f43810pf5);
        TenpaySecureEditText tenpaySecureEditText2 = (TenpaySecureEditText) viewFindViewById2.findViewById(R.id.pbn);
        tenpaySecureEditText2.setAccessibilityDelegate(new j0(this));
        configHelperRoot5.view(R.id.f40168ax4).type(viewType).desc(new i0(this, textView2, tenpaySecureEditText2));
        root(R.id.coz).view(R.id.f39223fq).desc(R.string.f45785cf).type(viewType);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
    }
}
