package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l extends i12.b implements m2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.ogs).view(R.id.ogs).desc(new i(this)).expand(4, 4, 4, 4).disableChildren();
        root(R.id.e0b).view(R.id.e0b).desc(new j(this)).disableChildren();
        root(R.id.in_).view(R.id.inh).desc(R.string.euj);
        root(R.id.ds5).view(R.id.ds5).desc(R.id.kbq);
        root(R.id.eb8).view(R.id.eb8).desc(new k(this));
    }
}
