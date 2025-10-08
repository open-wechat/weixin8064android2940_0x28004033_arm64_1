package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h1 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        focusFirst(R.id.f41397ft2);
        focusOrder().next(R.id.f41397ft2).next(R.id.f41396ft1).next(R.id.f41395ft0);
    }
}
