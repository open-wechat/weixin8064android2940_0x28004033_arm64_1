package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.c2;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.ui.otherway.d0;
import com.tencent.mm.pluginsdk.ui.otherway.k0;
import com.tencent.mm.pluginsdk.ui.otherway.n0;
import com.tencent.mm.pluginsdk.ui.otherway.o0;
import com.tencent.mm.pluginsdk.ui.otherway.t;
import com.tencent.mm.pluginsdk.ui.otherway.u;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import hl.k1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;
import ph5.c0;

/* loaded from: classes6.dex */
public final class g extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i f180527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(1);
        this.f180527d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k state = (k) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof j)) {
            i iVar = this.f180527d;
            iVar.getClass();
            t enhance = ((j) dVar).f180531b;
            o.g(enhance, "enhance");
            d2 d2Var = enhance.f180566b;
            final ArrayList arrayList = enhance.f180569e;
            d0.f180499a.e(arrayList, d2Var.f178978a);
            arrayList.removeIf(d.f180520a);
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (c0.i(2, 3, 4, 5).contains(Integer.valueOf(((u) it.next()).h()))) {
                    break;
                }
                i16++;
            }
            Iterator it5 = arrayList.iterator();
            int i17 = 0;
            while (true) {
                if (it5.hasNext()) {
                    Object next = it5.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        c0.p();
                        throw null;
                    }
                    u uVar = (u) next;
                    uVar.f180588q = i17 == i16;
                    uVar.f180589r = i16 >= 0 && i17 == arrayList.size() - 1;
                    i17 = i18;
                } else {
                    c2 c2Var = d2Var.f178987j;
                    final y60.g gVar = new y60.g(d2Var, c2Var != null ? c2Var.f178969e : null, arrayList);
                    k1 k1Var = (k1) ((n) iVar.f180530e).getValue();
                    if (k1Var.f262755c == null) {
                        k1Var.f262755c = (RecyclerView) k1Var.f262753a.findViewById(R.id.tku);
                    }
                    RecyclerView recyclerView = k1Var.f262755c;
                    o.f(recyclerView, "getOpenWayListRv(...)");
                    WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.pluginsdk.ui.otherway.halfscreen.OpenWayAppListUIC$initRecyclerView$adapter$1
                        @Override // c75.s
                        public r getItemConvert(int type) {
                            if (type != 6) {
                                return type != 7 ? new n0() : new o0();
                            }
                            ArrayList<u> arrayList2 = arrayList;
                            y60.g gVar2 = gVar;
                            return new k0(new f(arrayList2, gVar2), gVar2);
                        }
                    }, arrayList, false);
                    wxRecyclerAdapter.f20416o = new e(arrayList, gVar, enhance, iVar);
                    recyclerView.setLayoutManager(new LinearLayoutManager(iVar.getContext(), 1, false));
                    recyclerView.f(new y60.d(gVar));
                    recyclerView.setAdapter(wxRecyclerAdapter);
                }
            }
        }
        return f0.f319900a;
    }
}
