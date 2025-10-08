package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class m extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.f44572u4).view(R.id.f43540of5).desc(e.f216887d).disableChildren();
        root(R.layout.f44570u2).view(R.id.bmj).desc(f.f216889d).disableChildren();
        root(R.layout.f44571u3).view(R.id.bmi).desc(g.f216891d).disableChildren();
        root(R.layout.u_).view(R.id.o4u).desc(h.f216893d).disableChildren();
        root(R.layout.f44578ua).view(R.id.bre).desc(i.f216895d).disableChildren();
        root(R.layout.f44579ub).view(R.id.bmz).desc(j.f216897d).disableChildren();
        root(R.layout.f44577u9).view(R.id.bmf).desc(k.f216898d).disableChildren();
        root(R.layout.dnj).view(R.id.bmf).desc(l.f216900d).disableChildren();
    }
}
