package f12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l2 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.d9e).view(R.id.d9e).desc(R.string.ckj);
        root(R.id.l0r).view(R.id.l0r).desc(R.string.csw);
    }
}
