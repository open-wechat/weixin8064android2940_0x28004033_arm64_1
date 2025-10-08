package op3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class b extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.ckc).view(R.id.lew).descFormat(R.string.hps).valueByView(R.id.kb_).valueByKey("sex_key").valueByView(R.id.d0r).valueByView(R.id.f43092ml4).valueByView(R.id.ml7).valueByView(R.id.lfl);
    }
}
