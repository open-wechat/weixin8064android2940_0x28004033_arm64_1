package d35;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import s25.g;
import s25.h;
import s25.j;
import s25.k;
import s25.l;

/* loaded from: classes.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j4 f207832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(j4 j4Var) {
        super(1);
        this.f207832d = j4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MvvmList mvvmList;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.f0 f0Var = (x25.f0) state.a(x25.f0.class);
        j4 j4Var = this.f207832d;
        if (f0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactSearchMvvmListUIC", "InitAction", null);
            MultiSelectContactView multiSelectContactViewB = j4Var.J3().b();
            oh5.g gVar = j4Var.f207895f;
            multiSelectContactViewB.setOnSearchTextChangeListener((v3) ((oh5.n) gVar).getValue());
            j4Var.J3().b().setOnSearchTextFouceChangeListener((v3) ((oh5.n) gVar).getValue());
            j4Var.J3().b().setOnContactDeselectListener((v3) ((oh5.n) gVar).getValue());
            if (j4Var.I3() != null) {
                MvvmList mvvmList2 = new MvvmList(new qb3.e(), new pb3.n0(), j4Var.getActivity(), null, null, 24, null);
                pb3.t0 t0Var = new pb3.t0(mvvmList2, new c75.s() { // from class: com.tencent.mm.ui.mvvm.uic.base.SelectContactSearchMvvmListUIC$buildItemConvertFactory$1
                    @Override // c75.s
                    public r getItemConvert(int type) {
                        h hVar = j.G;
                        return type == j.T ? new l() : type == j.f351527J ? new k() : new g();
                    }
                }, false);
                t0Var.A = (d4) ((oh5.n) j4Var.f207901o).getValue();
                j4Var.f207898i = t0Var;
                j4Var.J3().h().setAdapter(j4Var.f207898i);
                j4Var.J3().h().setLayoutManager((WxLinearLayoutManager) ((oh5.n) j4Var.f207894e).getValue());
                j4Var.f207897h = mvvmList2;
            }
            j4Var.J3().h().setOnTouchListener(new y3(j4Var));
            hl.i1 i1VarJ3 = j4Var.J3();
            if (i1VarJ3.f262672c == null) {
                i1VarJ3.f262672c = (LinearLayout) i1VarJ3.f262670a.findViewById(R.id.kcl);
            }
            i1VarJ3.f262672c.setOnTouchListener(new x3(j4Var));
            j4Var.J3().h().f(new z3(j4Var));
            UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
            updateSearchIndexAtOnceEvent.f52264g.f212357a = 0L;
            updateSearchIndexAtOnceEvent.e();
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.m)) {
            if (!j4Var.f207900n) {
                View viewInflate = LayoutInflater.from(j4Var.getActivity()).inflate(R.layout.a0c, (ViewGroup) j4Var.J3().h(), false);
                j4Var.f207899m = viewInflate;
                pb3.t0 t0Var2 = j4Var.f207898i;
                if (t0Var2 != null) {
                    kotlin.jvm.internal.o.d(viewInflate);
                    View view = j4Var.f207899m;
                    c75.n0.Q(t0Var2, viewInflate, view != null ? view.hashCode() : 0, false, 4, null);
                }
                j4Var.f207900n = true;
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.r)) {
            x25.r rVar = (x25.r) dVar2;
            if (j4Var.f207899m != null && !((Boolean) ((oh5.n) j4Var.f207896g).getValue()).booleanValue()) {
                View view2 = j4Var.f207899m;
                kotlin.jvm.internal.o.d(view2);
                LinearLayout linearLayout = (LinearLayout) view2.findViewById(R.id.gxy);
                if (linearLayout != null) {
                    linearLayout.setLayoutParams(new LinearLayout.LayoutParams(linearLayout.getWidth(), rVar.f419631b));
                }
            }
        }
        if (((x25.r0) state.a(x25.r0.class)) != null && (mvvmList = j4Var.f207897h) != null) {
            mvvmList.x(new a4(state));
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.y0)) {
            x25.y0 y0Var = (x25.y0) dVar3;
            ViewGroup.LayoutParams layoutParams = j4Var.J3().h().getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = y0Var.f419663b;
            }
            j4Var.J3().h().setLayoutParams(layoutParams);
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.t)) {
            x25.t tVar = (x25.t) dVar4;
            if (kotlin.jvm.internal.o.b(tVar.f419639b.f419657a, state.f419616u)) {
                if (tVar.f419639b.f419660d) {
                    WxRecyclerView wxRecyclerViewK = j4Var.J3().k();
                    kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
                    MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
                    if (mvvmListA != null) {
                        mvvmListA.d(new b4(tVar, j4Var));
                    }
                } else {
                    MvvmList mvvmList3 = j4Var.f207897h;
                    if (mvvmList3 != null) {
                        MvvmList.v(mvvmList3, tVar.f419641d, false, 2, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
