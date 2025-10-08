package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e2 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.e5b).view(R.id.ktr).desc(R.string.f9w);
    }
}
