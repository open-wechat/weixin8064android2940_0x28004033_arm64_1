package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes6.dex */
public final class n0 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.f44009be).view(R.id.jha).setSecurityCheck(k0.f216899d);
        root(R.id.huj).view(R.id.nvt).setSecurityCheck(l0.f216901d);
        root(R.layout.dzh).view(R.id.bkg).setSecurityCheck(m0.f216902d);
    }
}
