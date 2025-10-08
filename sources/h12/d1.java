package h12;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class d1 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        Context context = a3.f181960a;
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.goq);
        configHelperRoot.view(R.id.gor).desc(R.string.d6h);
        configHelperRoot.view(R.id.eyt).desc(R.string.eca).disableChildren();
        ViewSetter viewSetterView = configHelperRoot.view(R.id.khs);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        configHelperRoot.view(R.id.egs).desc(new c1(context));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.go4);
        configHelperRoot2.view(R.id.go6).desc(R.string.d6h);
        configHelperRoot2.view(R.id.go1).desc(R.string.dgp);
        configHelperRoot2.view(R.id.goh).desc(R.string.dgo);
        configHelperRoot2.view(R.id.icr).desc(R.string.dgm).type(ViewType.TextView);
        configHelperRoot2.view(R.id.l02).type(viewType);
        configHelperRoot2.view(R.id.go3).disable();
        focusFirst(R.id.go6);
        focusOrder().next(R.id.go6).next(R.id.go5).next(R.id.go1);
    }
}
