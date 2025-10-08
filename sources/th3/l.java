package th3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class l extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.cw6);
        configHelperRoot.view(R.id.nnm).desc(R.string.f45918gg);
        configHelperRoot.view(R.id.nlz).desc(new h(this));
        configHelperRoot.view(R.id.f43338nm2).desc(new i(this));
        configHelperRoot.view(R.id.nlw).desc(new j(this));
        root(R.id.nm8).view(R.id.nm8).desc(R.string.clr);
        root(R.layout.d3e).view(R.id.f40765d80).desc(R.string.f45919gh);
        root(R.id.d7y).view(R.id.d7b).desc(new k(this)).disableChildren();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.bet);
        configHelperRoot2.disable(R.id.nn6);
        configHelperRoot2.disable(R.id.d8e);
    }
}
