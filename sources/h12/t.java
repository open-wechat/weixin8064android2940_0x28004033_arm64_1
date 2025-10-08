package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class t extends i12.b implements n2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.d4o).view(R.id.byz).desc(R.string.b9a);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.dz_);
        configHelperRoot.view(R.id.dz_).desc(new n(this));
        ViewSetter viewSetterView = configHelperRoot.view(R.id.c6d);
        viewSetterView.disable();
        viewSetterView.disableChildren();
        configHelperRoot.view(R.id.iht).desc(new o(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.dza);
        configHelperRoot2.view(R.id.dza).desc(new p(this));
        ViewSetter viewSetterView2 = configHelperRoot2.view(R.id.c6d);
        viewSetterView2.disable();
        viewSetterView2.disableChildren();
        configHelperRoot2.view(R.id.iht).desc(new q(this));
        root(R.id.t6z).view(R.id.t6z).desc(r.f258026d).disableChildren();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.c6x);
        configHelperRoot3.view(R.id.f40496c80).desc(new s(this)).disableChildren();
        configHelperRoot3.view(R.id.n0r).desc(R.string.axk);
        ViewSetter viewSetterDesc = configHelperRoot3.view(R.id.t9q).desc(R.string.n5l);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        root(R.id.ow9).view(R.id.ttg).desc(R.string.n5l).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.id.d4w);
        configHelperRoot4.view(R.id.byz).desc(R.string.b9a);
        configHelperRoot4.view(R.id.d4y).desc(R.string.ctj);
    }
}
