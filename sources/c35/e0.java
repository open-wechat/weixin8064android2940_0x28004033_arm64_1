package c35;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f19389d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var) {
        super(1);
        this.f19389d = g0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.f0 f0Var = (x25.f0) state.a(x25.f0.class);
        LinkedList linkedList = state.f419610o;
        int iE = 0;
        ft4.e eVar = null;
        g0 g0Var = this.f19389d;
        if (f0Var != null) {
            m2.j("MicroMsg.MultiSelectAtSomeOneMvvmListUIC", "InitAction", null);
            g0Var.K3().b().setVisibility(0);
            View viewFindViewById = g0Var.K3().b().findViewById(R.id.m7g);
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(null);
            }
            View viewFindViewById2 = g0Var.K3().b().findViewById(R.id.f42421k12);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(R.drawable.ahm);
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                g0Var.K3().b().d((String) it.next());
            }
        }
        x25.r0 r0Var = (x25.r0) state.a(x25.r0.class);
        if (r0Var != null) {
            ft4.e eVar2 = r0Var.f233568a;
            if (eVar2 != null && (eVar2 instanceof x25.u0)) {
                if (((x25.u0) eVar2).f419649b == x25.s0.f419636d) {
                    if (linkedList.size() == 0) {
                        iE = lk.e(g0Var.getActivity(), R.dimen.f36539dj);
                    } else if (linkedList.size() == 1) {
                        iE = lk.e(g0Var.getActivity(), R.dimen.f36546dr);
                    }
                    if (iE > 0) {
                        g0.J3(g0Var, iE);
                    }
                    MultiSelectContactView multiSelectContactViewB = g0Var.K3().b();
                    s25.j jVar = r0Var.f419632b;
                    multiSelectContactViewB.d(jVar.f351530f);
                    if (jVar.f351532h.d(jVar)) {
                        g0Var.K3().b().c();
                        g0Var.K3().b().clearFocus();
                        g0Var.E3();
                    }
                }
                eVar = eVar2;
            }
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.v0)) {
            if (linkedList.size() == 0) {
                g0.J3(g0Var, lk.e(g0Var.getActivity(), R.dimen.f36539dj));
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.b)) {
            g0Var.K3().b().f();
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.k0)) {
            List list = ((x25.k0) dVar3).f419601b;
            int iE2 = list.isEmpty() ^ true ? lk.e(g0Var.getActivity(), R.dimen.f36546dr) : lk.e(g0Var.getActivity(), R.dimen.f36539dj);
            if (iE2 > 0) {
                g0.J3(g0Var, iE2);
            }
            g0Var.K3().b().e(list);
        }
        return oh5.f0.f319900a;
    }
}
