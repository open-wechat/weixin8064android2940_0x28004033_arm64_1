package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes3.dex */
public final class b1 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.oio).view(R.id.oio).desc(new x0(this));
        root(R.id.dth).view(R.id.dth).desc(new y0(this));
        root(R.id.crz).view(R.id.crz).desc(new z0(this));
        root(R.id.m9n).view(R.id.m9n).desc(new a1(this));
    }
}
