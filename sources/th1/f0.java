package th1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import hl.r2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f364454d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(h0 h0Var) {
        super(1);
        this.f364454d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y yVar;
        y yVar2;
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        h0 h0Var = this.f364454d;
        if (dVar != null && (dVar instanceof g2)) {
            g2 g2Var = (g2) dVar;
            if (state.f364425i && h0Var.f364475f != null) {
                Iterator it = state.f364426m.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((z) it.next()).f364565a, g2Var.f364468b.f364565a)) {
                        break;
                    }
                    i16++;
                }
                if (i16 >= 0) {
                    y yVar3 = h0Var.f364475f;
                    if (yVar3 == null) {
                        kotlin.jvm.internal.o.o("adapter");
                        throw null;
                    }
                    yVar3.notifyItemChanged(i16);
                }
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof f2)) {
            if (state.f364425i && (yVar2 = h0Var.f364475f) != null) {
                List list = state.f364426m;
                kotlin.jvm.internal.o.g(list, "<set-?>");
                yVar2.f364559d = list;
                y yVar4 = h0Var.f364475f;
                if (yVar4 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                yVar4.notifyDataSetChanged();
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof e2)) {
            if (state.f364425i && (yVar = h0Var.f364475f) != null) {
                List list2 = state.f364426m;
                kotlin.jvm.internal.o.g(list2, "<set-?>");
                yVar.f364559d = list2;
                y yVar5 = h0Var.f364475f;
                if (yVar5 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                yVar5.notifyDataSetChanged();
            }
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof a)) {
            y yVar6 = h0Var.f364475f;
            if (yVar6 != null) {
                List list3 = state.f364426m;
                kotlin.jvm.internal.o.g(list3, "<set-?>");
                yVar6.f364559d = list3;
            } else {
                h0Var.f364475f = new y(h0Var, state.f364426m, state.f364422f);
            }
            if (h0Var.f364476g == null) {
                h0Var.f364476g = new LinearLayoutManager(h0Var.getActivity(), 1, false);
            }
            oh5.g gVar = h0Var.f364474e;
            r2 r2Var = (r2) ((oh5.n) gVar).getValue();
            if (r2Var.f262906e == null) {
                r2Var.f262906e = (RecyclerView) r2Var.f262902a.findViewById(R.id.j8y);
            }
            RecyclerView recyclerView = r2Var.f262906e;
            y yVar7 = h0Var.f364475f;
            if (yVar7 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            recyclerView.setAdapter(yVar7);
            r2 r2Var2 = (r2) ((oh5.n) gVar).getValue();
            if (r2Var2.f262906e == null) {
                r2Var2.f262906e = (RecyclerView) r2Var2.f262902a.findViewById(R.id.j8y);
            }
            RecyclerView recyclerView2 = r2Var2.f262906e;
            RecyclerView.LayoutManager layoutManager = h0Var.f364476g;
            if (layoutManager == null) {
                kotlin.jvm.internal.o.o("layoutManager");
                throw null;
            }
            recyclerView2.setLayoutManager(layoutManager);
            y yVar8 = h0Var.f364475f;
            if (yVar8 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            yVar8.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
