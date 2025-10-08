package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l2 extends i12.b implements p2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.jtj).view(R.id.jtj).desc(new g2(this));
        root(R.id.jti).view(R.id.jti).desc(new h2(this));
        root(R.id.jtg).view(R.id.jtg).desc(new i2(this));
        root(R.id.jtf).view(R.id.jtf).desc(new j2(this));
        root(R.id.jth).view(R.id.jth).desc(new k2(this));
    }
}
