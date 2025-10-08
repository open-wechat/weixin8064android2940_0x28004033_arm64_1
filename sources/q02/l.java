package q02;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class l extends MMBaseAccessibilityConfig {

    /* renamed from: d, reason: collision with root package name */
    public boolean f332051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterView = view(R.id.f39223fq, R.id.f39223fq);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).desc(new a(this));
        root(R.layout.f44008bd);
        view(R.id.f39223fq, R.id.f39223fq).type(viewType).desc(new b(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.ofo);
        configHelperRoot.view(R.id.dwf).desc(new c(this)).type(viewType);
        configHelperRoot.view(R.id.dw_).desc(new d(this)).type(viewType);
        configHelperRoot.view(R.id.dwg).desc(new e(this)).type(viewType);
        configHelperRoot.view(R.id.dwb).desc(new f(this)).type(viewType);
        configHelperRoot.view(R.id.dw9).desc(new g(this)).type(viewType);
        configHelperRoot.view(R.id.dw8).desc(new h(this)).type(viewType);
        configHelperRoot.view(R.id.dwe).desc(new i(this)).type(viewType);
        configHelperRoot.view(R.id.dwc).desc(new j(this)).type(viewType);
        configHelperRoot.view(R.id.dwd).desc(new k(this)).type(viewType);
    }
}
