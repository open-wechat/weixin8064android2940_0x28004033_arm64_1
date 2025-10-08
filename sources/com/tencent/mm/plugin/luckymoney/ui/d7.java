package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes3.dex */
public final class d7 extends MMBaseAccessibilityConfig {

    /* renamed from: d, reason: collision with root package name */
    public MMBaseAccessibilityConfig.ConfigHelper f138175d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f138176e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(boolean z16) {
        this.f138176e = z16;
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
        ViewSetter viewSetterView;
        ViewSetter viewSetterView2;
        ViewSetter viewSetterDesc;
        ViewSetter viewSetterView3;
        ViewSetter viewSetterDesc2;
        ViewSetter viewSetterView4;
        ViewSetter viewSetterDesc3;
        ViewSetter viewSetterView5;
        ViewSetter viewSetterDesc4;
        ViewSetter viewSetterView6;
        ViewSetter viewSetterDesc5;
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.izy);
        this.f138175d = configHelperRoot;
        if (configHelperRoot != null && (viewSetterView6 = configHelperRoot.view(R.id.izi)) != null && (viewSetterDesc5 = viewSetterView6.desc(R.id.j0e)) != null) {
            viewSetterDesc5.type(ViewType.Button);
        }
        MMBaseAccessibilityConfig.ConfigHelper configHelper = this.f138175d;
        if (configHelper != null && (viewSetterView5 = configHelper.view(R.id.j76)) != null && (viewSetterDesc4 = viewSetterView5.desc(R.id.j77)) != null) {
            viewSetterDesc4.type(ViewType.Button);
        }
        MMBaseAccessibilityConfig.ConfigHelper configHelper2 = this.f138175d;
        if (configHelper2 != null && (viewSetterView4 = configHelper2.view(R.id.j7_)) != null && (viewSetterDesc3 = viewSetterView4.desc(new y6(this))) != null) {
            viewSetterDesc3.type(ViewType.Button);
        }
        MMBaseAccessibilityConfig.ConfigHelper configHelper3 = this.f138175d;
        if (configHelper3 != null && (viewSetterView3 = configHelper3.view(R.id.j78)) != null && (viewSetterDesc2 = viewSetterView3.desc(new z6(this))) != null) {
            viewSetterDesc2.type(ViewType.Button);
        }
        MMBaseAccessibilityConfig.ConfigHelper configHelper4 = this.f138175d;
        if (configHelper4 != null && (viewSetterView2 = configHelper4.view(R.id.f42162j03)) != null && (viewSetterDesc = viewSetterView2.desc(new a7(this))) != null) {
            viewSetterDesc.type(ViewType.Button);
        }
        MMBaseAccessibilityConfig.ConfigHelper configHelper5 = this.f138175d;
        if (configHelper5 != null && (viewSetterView = configHelper5.view(R.id.nni)) != null) {
            viewSetterView.desc(new b7(this));
        }
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.j0_);
        configHelperRoot2.view(R.id.j0c).desc(new c7(this));
        configHelperRoot2.view(R.id.j7j).disable();
    }
}
