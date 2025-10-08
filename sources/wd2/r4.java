package wd2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class r4 extends h12.b1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h12.b1, com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        super.initConfig();
        root(R.id.fqc).view(R.id.ifw).desc(R.string.egk).type(ViewType.TextView).disExpand();
        root(R.id.g1h).view(R.id.g1h).disableChildren().clickAs(R.id.fbf).desc(R.string.f49145k20);
        root(R.id.g1l).view(R.id.g1l).disableChildren().clickAs(R.id.igy).desc(R.string.d_f);
        root(R.id.g1m).view(R.id.g1m).disableChildren().clickAs(R.id.ihi).desc(R.string.eas);
        root(R.id.f42002i95).view(R.id.f41999i92).desc(q4.f391043d).disableChildren().disExpand();
    }
}
