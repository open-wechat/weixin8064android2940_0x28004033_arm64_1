package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u1 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.f42798lf2).view(R.id.f42798lf2).desc(new t1(this)).disableChildren();
    }
}
