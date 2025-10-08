package xk3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public class i1 extends MMBaseAccessibilityConfig {
    public i1(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44287jv);
        configHelperRoot.view(R.id.che).disableChildren().desc(new g1(this));
        configHelperRoot.view(android.R.id.title).desc(new h1(this));
    }
}
