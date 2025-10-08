package uk3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44284js);
        configHelperRoot.view(R.id.axs).disableChildren().desc(a.f373907d);
        configHelperRoot.view(R.id.axt).disableChildren().desc(b.f373908d);
        configHelperRoot.view(R.id.axu).disableChildren().desc(c.f373909d);
        root(R.layout.f44282jq).view(R.id.adm).disableChildren().desc(d.f373910d);
        root(R.layout.f44283jr).view(R.id.adm).disableChildren().desc(e.f373911d);
    }
}
