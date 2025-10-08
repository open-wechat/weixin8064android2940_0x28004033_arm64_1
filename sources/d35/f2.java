package d35;

import android.view.View;
import c75.r;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import s25.a;
import s25.c;
import s25.g;
import s25.h;
import s25.j;
import s25.k;

/* loaded from: classes.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207859d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(l2 l2Var) {
        super(1);
        this.f207859d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3;
        ft4.f stateCenter2;
        ft4.f stateCenter3;
        ft4.f stateCenter4;
        View view;
        pb3.t0 t0Var;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.f0 f0Var = (x25.f0) state.a(x25.f0.class);
        if (f0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactMainRecycleViewUIC", "InitAction", null);
            l2 l2Var = this.f207859d;
            rb3.a aVarI3 = l2Var.I3();
            if (aVarI3 != null) {
                qb3.f fVarI3 = aVarI3.I3();
                pb3.n0 n0Var = new pb3.n0();
                n0Var.f326463e = 6;
                SelectContactMvvmList selectContactMvvmList = new SelectContactMvvmList(fVarI3, n0Var, l2Var.getActivity());
                pb3.t0 t0Var2 = new pb3.t0(selectContactMvvmList, new c75.s() { // from class: com.tencent.mm.ui.mvvm.uic.base.SelectContactMainRecycleViewUIC$buildItemConvertFactory$1
                    @Override // c75.s
                    public r getItemConvert(int type) {
                        h hVar = j.G;
                        if (type == j.W) {
                            return new c();
                        }
                        if (type == j.f351527J) {
                            return new k();
                        }
                        boolean z16 = true;
                        if (type != j.H && type != j.K) {
                            z16 = false;
                        }
                        return z16 ? new a() : new g();
                    }
                }, false);
                t0Var2.A = (g2) ((oh5.n) l2Var.f207916i).getValue();
                l2Var.f207915h = t0Var2;
                ft4.e eVar = f0Var.f233568a;
                if (eVar != null && (eVar instanceof x25.g0)) {
                    x25.g0 g0Var = (x25.g0) eVar;
                    for (di5.a aVar : g0Var.f419590a) {
                        if (aVar != null && (view = (View) aVar.invoke()) != null && (t0Var = l2Var.f207915h) != null) {
                            c75.n0.Q(t0Var, view, view.hashCode(), false, 4, null);
                        }
                    }
                    us4.i.d((LifecycleScope) ((oh5.n) l2Var.f207912e).getValue(), null, new c2(selectContactMvvmList, l2Var, g0Var, null), 1, null);
                }
                l2Var.N3().k().setAdapter(l2Var.f207915h);
                l2Var.N3().k().setLayoutManager((WxLinearLayoutManager) ((oh5.n) l2Var.f207914g).getValue());
                WxRecyclerView wxRecyclerViewK = l2Var.N3().k();
                androidx.recyclerview.widget.z zVar = new androidx.recyclerview.widget.z();
                zVar.f7812f = 0L;
                wxRecyclerViewK.setItemAnimator(zVar);
                BaseMvvmActivity baseMvvmActivityC32 = l2Var.C3();
                if (baseMvvmActivityC32 != null && (stateCenter4 = baseMvvmActivityC32.getStateCenter()) != null) {
                    stateCenter4.v(new x25.n());
                }
            }
            l2Var.N3().k().setOnTouchListener(new d2(l2Var));
            l2Var.N3().k().f(new e2(l2Var));
            BaseMvvmActivity baseMvvmActivityC33 = l2Var.C3();
            if (baseMvvmActivityC33 != null && (stateCenter3 = baseMvvmActivityC33.getStateCenter()) != null) {
                x1 x1Var = new x1(l2Var);
                y1 y1Var = new y1(l2Var);
                WxRecyclerView wxRecyclerViewK2 = l2Var.N3().k();
                kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
                stateCenter3.v(new x25.o(x1Var, y1Var, wxRecyclerViewK2));
            }
            if (f0Var.f419588b && (baseMvvmActivityC3 = l2Var.C3()) != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
                stateCenter2.v(new x25.e());
            }
            BaseMvvmActivity baseMvvmActivityC34 = l2Var.C3();
            if (baseMvvmActivityC34 != null && (stateCenter = baseMvvmActivityC34.getStateCenter()) != null) {
                stateCenter.v(new x25.q());
            }
            ((oh5.n) l2Var.f207920p).getValue();
        }
        return oh5.f0.f319900a;
    }
}
