package th3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class g extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.g17);
        configHelperRoot.view(R.id.f40427bz3).desc(R.id.bzo).clickAs(R.id.bzo).disableChildren();
        configHelperRoot.view(R.id.bzo).disable();
        configHelperRoot.view(R.id.m3x).desc(a.f364571d).disableChildren();
        configHelperRoot.view(R.id.ctg).desc(R.string.csx).disableChildren();
        configHelperRoot.view(R.id.lok).desc(new b(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.f43325nk1);
        configHelperRoot2.view(R.id.nlz).desc(new c(this));
        configHelperRoot2.view(R.id.f43338nm2).desc(new d(this));
        configHelperRoot2.view(R.id.nlw).desc(new e(this));
        configHelperRoot2.view(R.id.nof).desc(R.string.clp);
        root(R.id.nmj).view(R.id.nom).desc(new f(this));
    }
}
