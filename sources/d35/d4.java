package d35;

import android.view.View;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class d4 implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f207847d;

    public d4(j4 j4Var) {
        this.f207847d = j4Var;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        j4 j4Var;
        BaseMvvmActivity baseMvvmActivityC3;
        ft4.f stateCenter;
        HashMap map;
        s25.j data = (s25.j) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("onItemClick: isAlwaysCheck=");
        sb6.append(data.f351543v);
        sb6.append(", type=");
        int i17 = data.f351529e;
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactSearchMvvmListUIC", sb6.toString(), null);
        if (data.f351543v || (baseMvvmActivityC3 = (j4Var = this.f207847d).C3()) == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        if (i17 == s25.j.f351527J) {
            stateCenter.v(new x25.f(data));
            return;
        }
        int i18 = s25.j.I;
        String str = data.f351530f;
        if (i17 == i18) {
            stateCenter.v(new x25.i(str, false, 6L, 2, null));
            stateCenter.v(new x25.h(str, i16));
            return;
        }
        if (i17 == s25.j.T) {
            stateCenter.v(new x25.v(data, j4Var.f207897h));
        } else {
            if ((((x25.l0) stateCenter.getState()).f419605g & 2097152) > 0) {
                stateCenter.v(new x25.c0(str, data));
            } else if (((x25.l0) stateCenter.getState()).e()) {
                stateCenter.v(new x25.r0(data, i16, 5));
            } else {
                x25.l0 l0Var = (x25.l0) stateCenter.getState();
                if (l0Var != null && (map = l0Var.C) != null) {
                    x25.j0 j0Var = new x25.j0();
                    j0Var.f419600a = 5;
                }
                stateCenter.v(new x25.a0(ph5.b0.c(str), -1));
            }
        }
        stateCenter.v(new x25.y(str, data));
    }
}
