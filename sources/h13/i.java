package h13;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;
import qo4.o1;
import x25.a0;
import x25.l0;
import xp4.h1;
import xp4.j1;
import xp4.m1;

/* loaded from: classes.dex */
public final class i extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ j f258064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(1);
        this.f258064d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        l0 state = (l0) obj;
        o.g(state, "state");
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null && (str = (String) n0.Y(a0Var.f419579b, 0)) != null) {
            g0 g0Var = g0.INSTANCE;
            j jVar = this.f258064d;
            g0Var.c(29977, 2, jVar.f258067f, str, jVar.f258066e);
            o1 o1Var = (o1) bv4.n0.c(o1.class);
            Activity context = jVar.getContext();
            String string = jVar.getActivity().getString(R.string.xw);
            String string2 = jVar.getActivity().getString(R.string.ya);
            h hVar = new h(jVar, str);
            j1 j1Var = (j1) o1Var;
            j1Var.getClass();
            h1 h1Var = new h1(context);
            h1Var.l(str);
            h1Var.i(string);
            h1Var.g(Boolean.FALSE);
            h1Var.f425981d = string2;
            h1Var.a(new m1(j1Var, hVar));
            h1Var.k();
        }
        return f0.f319900a;
    }
}
