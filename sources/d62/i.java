package d62;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.view.k0;
import oh5.f0;
import qb2.nc;
import zd2.v0;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f208369d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = (v0) nc.f334681a.i(v0.class);
        if (v0Var != null) {
            v0Var.D1 = true;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((v0) v0Var.business(v0.class)).D1);
            k0 k0Var = nc.f334687d;
            if (k0Var != null) {
                k0Var.statusChange(aj0.b.S2, bundle);
            }
        }
        return f0.f319900a;
    }
}
