package th1;

import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import hl.r2;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n0 f364494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var) {
        super(1);
        this.f364494d = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        HashSet hashSet = state.f364427n;
        n0 n0Var = this.f364494d;
        if (dVar != null && (dVar instanceof a)) {
            n0Var.f364502e = ph5.n0.T0(hashSet);
            n0Var.f364503f = new k0(n0Var);
            r2 r2Var = n0Var.f364501d;
            if (r2Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            if (r2Var.f262908g == null) {
                r2Var.f262908g = (RecyclerView) r2Var.f262902a.findViewById(R.id.tue);
            }
            RecyclerView recyclerView = r2Var.f262908g;
            k0 k0Var = n0Var.f364503f;
            if (k0Var == null) {
                kotlin.jvm.internal.o.o("avatarAdapter");
                throw null;
            }
            recyclerView.setAdapter(k0Var);
            r2 r2Var2 = n0Var.f364501d;
            if (r2Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            if (r2Var2.f262908g == null) {
                r2Var2.f262908g = (RecyclerView) r2Var2.f262902a.findViewById(R.id.tue);
            }
            r2Var2.f262908g.setLayoutManager(new LinearLayoutManager(n0Var.getActivity(), 0, false));
            r2 r2Var3 = n0Var.f364501d;
            if (r2Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            RelativeLayout relativeLayoutF = r2Var3.f();
            List list = n0Var.f364502e;
            if (list == null) {
                kotlin.jvm.internal.o.o("selectedList");
                throw null;
            }
            relativeLayoutF.setVisibility(list.isEmpty() ? 8 : 0);
            k0 k0Var2 = n0Var.f364503f;
            if (k0Var2 == null) {
                kotlin.jvm.internal.o.o("avatarAdapter");
                throw null;
            }
            k0Var2.notifyDataSetChanged();
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof g2)) {
            g2 g2Var = (g2) dVar2;
            boolean z16 = g2Var.f364467a;
            z zVar = g2Var.f364468b;
            if (z16) {
                List list2 = n0Var.f364502e;
                if (list2 == null) {
                    kotlin.jvm.internal.o.o("selectedList");
                    throw null;
                }
                if (list2.indexOf(zVar.f364565a) < 0) {
                    List list3 = n0Var.f364502e;
                    if (list3 == null) {
                        kotlin.jvm.internal.o.o("selectedList");
                        throw null;
                    }
                    list3.add(zVar.f364565a);
                    k0 k0Var3 = n0Var.f364503f;
                    if (k0Var3 == null) {
                        kotlin.jvm.internal.o.o("avatarAdapter");
                        throw null;
                    }
                    if (n0Var.f364502e == null) {
                        kotlin.jvm.internal.o.o("selectedList");
                        throw null;
                    }
                    k0Var3.notifyItemInserted(r9.size() - 1);
                }
            } else {
                List list4 = n0Var.f364502e;
                if (list4 == null) {
                    kotlin.jvm.internal.o.o("selectedList");
                    throw null;
                }
                int iIndexOf = list4.indexOf(zVar.f364565a);
                if (iIndexOf >= 0) {
                    List list5 = n0Var.f364502e;
                    if (list5 == null) {
                        kotlin.jvm.internal.o.o("selectedList");
                        throw null;
                    }
                    list5.remove(iIndexOf);
                    k0 k0Var4 = n0Var.f364503f;
                    if (k0Var4 == null) {
                        kotlin.jvm.internal.o.o("avatarAdapter");
                        throw null;
                    }
                    k0Var4.notifyItemRemoved(iIndexOf);
                }
            }
            r2 r2Var4 = n0Var.f364501d;
            if (r2Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            RelativeLayout relativeLayoutF2 = r2Var4.f();
            List list6 = n0Var.f364502e;
            if (list6 == null) {
                kotlin.jvm.internal.o.o("selectedList");
                throw null;
            }
            relativeLayoutF2.setVisibility(list6.isEmpty() ? 8 : 0);
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof f2)) {
            if (((f2) dVar3).f364459a) {
                n0Var.f364502e = ph5.n0.T0(hashSet);
            } else {
                List list7 = n0Var.f364502e;
                if (list7 == null) {
                    kotlin.jvm.internal.o.o("selectedList");
                    throw null;
                }
                list7.clear();
            }
            r2 r2Var5 = n0Var.f364501d;
            if (r2Var5 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            RelativeLayout relativeLayoutF3 = r2Var5.f();
            List list8 = n0Var.f364502e;
            if (list8 == null) {
                kotlin.jvm.internal.o.o("selectedList");
                throw null;
            }
            relativeLayoutF3.setVisibility(list8.isEmpty() ? 8 : 0);
            k0 k0Var5 = n0Var.f364503f;
            if (k0Var5 == null) {
                kotlin.jvm.internal.o.o("avatarAdapter");
                throw null;
            }
            k0Var5.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
