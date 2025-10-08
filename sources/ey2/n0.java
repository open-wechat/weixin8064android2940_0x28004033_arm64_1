package ey2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class n0 extends MMBaseAccessibilityConfig {
    public n0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.h3u).view(R.id.h3o).desc(R.string.fww).type(ViewType.Button);
        root(R.id.h3u).view(R.id.h3v).talkOn(new l0(this));
        root(R.id.h3u).view(R.id.f43810pf5).disable();
        rd5.u0 u0Var = rd5.t0.f344539d;
        m0 m0Var = new m0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(m0Var, 300L, false);
    }
}
