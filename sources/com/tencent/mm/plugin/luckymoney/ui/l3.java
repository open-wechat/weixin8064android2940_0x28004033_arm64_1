package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes3.dex */
public class l3 extends MMBaseAccessibilityConfig {

    /* renamed from: d, reason: collision with root package name */
    public MMBaseAccessibilityConfig.ConfigHelper f138502d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f138503e;

    public l3(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    public void B3(boolean z16) {
        this.f138503e = z16;
        View viewFindViewById = findViewById(R.id.nni);
        View viewFindViewById2 = findViewById(R.id.npf);
        if (viewFindViewById == null || viewFindViewById2 == null) {
            return;
        }
        if (z16) {
            viewFindViewById.setImportantForAccessibility(2);
            viewFindViewById2.setImportantForAccessibility(0);
        } else {
            viewFindViewById.setImportantForAccessibility(1);
            viewFindViewById2.setImportantForAccessibility(4);
        }
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.izy);
        this.f138502d = configHelperRoot;
        ViewSetter viewSetterDesc = configHelperRoot.view(R.id.izi).desc(R.id.j0e);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        this.f138502d.view(R.id.j76).desc(R.id.j77).type(viewType);
        this.f138502d.view(R.id.j7_).desc(new g3(this)).type(viewType);
        this.f138502d.view(R.id.j78).desc(new h3(this)).type(viewType);
        this.f138502d.view(R.id.f42162j03).desc(new i3(this)).type(viewType);
        this.f138502d.view(R.id.nni).desc(new j3(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.j0_);
        configHelperRoot2.view(R.id.j0c).desc(new k3(this));
        configHelperRoot2.view(R.id.j7j).disable();
    }
}
