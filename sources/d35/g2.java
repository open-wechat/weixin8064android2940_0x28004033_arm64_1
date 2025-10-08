package d35;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class g2 implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207869e;

    public g2(l2 l2Var, AppCompatActivity appCompatActivity) {
        this.f207868d = l2Var;
        this.f207869e = appCompatActivity;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        l2 l2Var;
        BaseMvvmActivity baseMvvmActivityC3;
        ft4.f stateCenter;
        s25.j data = (s25.j) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f351543v || (baseMvvmActivityC3 = (l2Var = this.f207868d).C3()) == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onItemClickListener data.type ");
        int i17 = data.f351529e;
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactMainRecycleViewUIC", sb6.toString(), null);
        boolean zContains = s25.j.Y.contains(Integer.valueOf(i17));
        String str = data.f351530f;
        if (zContains) {
            if (i17 == s25.j.H || i17 == s25.j.K) {
                stateCenter.v(new x25.g(data));
                return;
            }
            if (i17 == s25.j.I) {
                stateCenter.v(new x25.i(str, false, 5L, 2, null));
                stateCenter.v(new x25.h(str, i16));
                return;
            } else {
                if (i17 == s25.j.f351527J) {
                    stateCenter.v(new x25.f(data));
                    return;
                }
                return;
            }
        }
        if (i17 == s25.j.L) {
            stateCenter.v(new x25.a0(ph5.b0.c(str), -1));
            return;
        }
        if (!((HashSet) nt0.b2.f314095a).contains(str)) {
            if ((((x25.l0) stateCenter.getState()).f419605g & 2097152) > 0) {
                stateCenter.v(new x25.c0(str, data));
                return;
            }
            if (((x25.l0) stateCenter.getState()).e()) {
                stateCenter.v(new x25.r0(data, i16, 1));
                return;
            } else if (i17 == s25.j.N) {
                stateCenter.v(new x25.q0(str, -1));
                return;
            } else {
                stateCenter.v(new x25.a0(ph5.b0.c(str), -1));
                return;
            }
        }
        boolean zB = kotlin.jvm.internal.o.b(str, "conversationboxservice");
        AppCompatActivity appCompatActivity = this.f207869e;
        if (zB) {
            d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
            String string = appCompatActivity.getString(R.string.f46982bl5);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Intent intentFa = ((c90.r0) e1Var).fa(appCompatActivity, string, ((x25.l0) stateCenter.getState()).e(), ((x25.l0) stateCenter.getState()).f419610o);
            l2.J3(l2Var, intentFa);
            appCompatActivity.startActivityForResult(intentFa, 2306836);
            return;
        }
        if (!kotlin.jvm.internal.o.b(str, "opencustomerservicemsg")) {
            if (kotlin.jvm.internal.o.b(str, "message_fold")) {
                l2Var.O3();
            }
        } else {
            d90.e1 e1Var2 = (d90.e1) bv4.n0.c(d90.e1.class);
            String string2 = appCompatActivity.getString(R.string.her);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            Intent intentGa = ((c90.r0) e1Var2).ga(appCompatActivity, string2, ((x25.l0) stateCenter.getState()).e(), ((x25.l0) stateCenter.getState()).f419610o);
            l2.J3(l2Var, intentGa);
            appCompatActivity.startActivityForResult(intentGa, 2306837);
        }
    }
}
