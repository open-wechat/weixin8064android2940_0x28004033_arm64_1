package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class d2 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.m3c).view(R.id.m3c).disable();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.ml9);
        configHelperRoot.view(R.id.e7m).desc(new y1(this));
        configHelperRoot.view(R.id.jtp).desc(new z1(this));
        configHelperRoot.view(R.id.mle).desc(new a2(this));
        root(R.id.hpk).view(R.id.hpk).desc(new b2(this));
        root(R.id.hpi).view(R.id.hpi).desc(new c2(this));
    }
}
