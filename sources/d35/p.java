package d35;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s f207940d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar) {
        super(1);
        this.f207940d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.f0 f0Var = (x25.f0) state.a(x25.f0.class);
        LinkedList<String> linkedList = state.f419610o;
        int iE = 0;
        ft4.e eVar = null;
        s sVar = this.f207940d;
        if (f0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiSelectContactMvvmListUIC", "InitAction", null);
            sVar.M3().b().setVisibility(0);
            sVar.M3().c().setVisibility(sVar.L3() ? 0 : 8);
            for (String str : linkedList) {
                if (sVar.L3()) {
                    sVar.M3().c().d(str);
                } else {
                    sVar.M3().b().d(str);
                }
            }
        }
        x25.r0 r0Var = (x25.r0) state.a(x25.r0.class);
        if (r0Var != null) {
            ft4.e eVar2 = r0Var.f233568a;
            if (eVar2 != null && (eVar2 instanceof x25.u0)) {
                if (((x25.u0) eVar2).f419649b == x25.s0.f419636d) {
                    if (linkedList.size() == 0 || sVar.L3()) {
                        iE = lk.e(sVar.getActivity(), R.dimen.dj);
                    } else if (linkedList.size() == 1) {
                        iE = lk.e(sVar.getActivity(), R.dimen.dr);
                    }
                    if (iE > 0) {
                        sVar.N3(iE);
                    }
                    boolean zL3 = sVar.L3();
                    s25.j jVar = r0Var.f419632b;
                    if (zL3) {
                        sVar.M3().c().d(jVar.f351530f);
                    } else {
                        sVar.M3().b().d(jVar.f351530f);
                    }
                    jVar.getClass();
                    if (jVar.f351532h.d(jVar)) {
                        sVar.M3().b().c();
                        sVar.M3().b().clearFocus();
                        sVar.E3();
                    }
                }
                eVar = eVar2;
            }
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.v0)) {
            if (linkedList.size() == 0) {
                sVar.N3(lk.e(sVar.getActivity(), R.dimen.dj));
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.k0)) {
            s.K3(sVar, state);
        }
        if (((x25.h0) state.a(x25.h0.class)) != null) {
            s.J3(sVar, state);
            s.K3(sVar, state);
        }
        if (((x25.b) state.a(x25.b.class)) != null) {
            s.J3(sVar, state);
        }
        if (((x25.p) state.a(x25.p.class)) != null) {
            s.J3(sVar, state);
            s.K3(sVar, state);
        }
        if (((x25.p) state.a(x25.p.class)) != null) {
            s.J3(sVar, state);
            s.K3(sVar, state);
        }
        if (((x25.i0) state.a(x25.i0.class)) != null) {
            s.J3(sVar, state);
            s.K3(sVar, state);
        }
        return oh5.f0.f319900a;
    }
}
