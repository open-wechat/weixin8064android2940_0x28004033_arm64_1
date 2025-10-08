package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class u0 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.c08).disable(R.id.n0e);
        root(R.layout.byz).disable(android.R.id.title);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f45318c13);
        configHelperRoot.view(R.id.ocy).clickAs(R.id.btf).desc(q0.f216908d).checkOn(r0.f216910d);
        configHelperRoot.view(R.id.btf).disable();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f45319c14);
        configHelperRoot2.view(R.id.ocy).clickAs(R.id.btf).desc(s0.f216912d).checkOn(t0.f216914d);
        configHelperRoot2.view(R.id.btf).disable();
    }
}
