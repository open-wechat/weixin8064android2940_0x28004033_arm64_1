package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class a0 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.k8o);
        ViewSetter viewSetterDesc = configHelperRoot.view(R.id.k8o).desc(y.f216919d);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        configHelperRoot.view(R.id.k8v).desc(R.string.b4l).type(viewType);
        root(R.id.kgl).view(R.id.kgo).desc(R.string.b4l).type(viewType);
        root(R.id.k7u).view(R.id.k7u).desc(z.f216921d).disableChildren();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.f40142au0);
        configHelperRoot2.view(R.id.k7w).descFormat(R.string.jpl).valueByView(R.id.k7y).disableChildren().type(viewType);
        configHelperRoot2.view(R.id.k7z).descFormat(R.string.jpl).valueByView(R.id.f42464k81).disableChildren().type(viewType);
        configHelperRoot2.view(R.id.f42472k93).descFormat(R.string.jpm).valueByView(R.id.k96).valueByView(R.id.f42474k95).type(viewType);
        root(R.id.f41690gy2).view(R.id.f41690gy2).desc(R.id.brc).type(viewType);
        root(R.id.f41690gy2).view(R.id.f40328bk1).disable();
        root(R.id.jrz).view(R.id.jrz).desc(R.string.b4l).type(viewType);
        root(R.id.d58).view(R.id.d58).desc(R.id.k7o);
        root(R.id.bn7).view(R.id.cvt).desc(R.string.jo9).type(viewType);
        root(R.id.f40373bq4).view(R.id.l8_).disable();
    }
}
