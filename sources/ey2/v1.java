package ey2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class v1 extends MMBaseAccessibilityConfig {
    public v1(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.h5d).view(R.id.h5a).desc(new t1(this)).type(ViewType.Button);
        focusFirst(R.id.h59);
        rd5.u0 u0Var = rd5.t0.f344539d;
        u1 u1Var = new u1(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(u1Var, 300L, false);
    }
}
