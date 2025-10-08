package cw1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.a_g);
        configHelperRoot.view(R.id.djc).descFormat(R.string.c4k).valueByView(R.id.djd).valueByView(R.id.djh).valueByView(R.id.dic);
        configHelperRoot.view(R.id.div).disable();
        configHelperRoot.view(R.id.djg).desc(R.string.a6x);
        configHelperRoot.view(R.id.dji).disable();
        configHelperRoot.view(R.id.f40837dj4).descFormat(R.string.c3m).valueByView(R.id.f40836dj3);
    }
}
