package b35;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r53.i3;

/* loaded from: classes.dex */
public final class a implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f11684d;

    public a(e eVar) {
        this.f11684d = eVar;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        WxRecyclerView wxRecyclerViewK;
        MvvmList mvvmListA;
        if (uVar == null || uVar.f233128c != 0) {
            return;
        }
        Object[] objArr = null;
        m2.j("MicroMsg.MoreDuplicateGroupUIC", "onFTSSearchEnd " + uVar.f233130e.size(), null);
        ArrayList arrayList = new ArrayList();
        List resultList = uVar.f233130e;
        kotlin.jvm.internal.o.f(resultList, "resultList");
        Iterator it = resultList.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            e eVar = this.f11684d;
            if (!zHasNext) {
                hl.i1 i1Var = (hl.i1) ((oh5.n) eVar.f11719d).getValue();
                if (i1Var == null || (wxRecyclerViewK = i1Var.k()) == null || (mvvmListA = pb3.u0.a(wxRecyclerViewK)) == null) {
                    return;
                }
                mvvmListA.m(arrayList, false);
                return;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            fs2.w wVar = (fs2.w) next;
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(wVar.f233145e, true);
            m2.j("MicroMsg.MoreDuplicateGroupUIC", "SearchChatroomBySegmentedWord, idx=" + i16 + ", " + wVar.f233145e + ", " + wVar.f233144d + ", contact = " + d3VarN, objArr);
            if (wVar.f233144d > 0) {
                u25.d dVar = new u25.d(wVar, uVar.f233129d, 0, i16, 0, 0, null, false, 244, null);
                s25.h hVar = s25.j.G;
                int i18 = s25.j.I;
                String strH1 = d3VarN.h1();
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                s25.j jVarA = u25.d.f369206i.a(eVar.getActivity(), hVar.a(strH1, i18, 0), d3VarN, i18, dVar);
                jVarA.A = true;
                jVarA.E = (int) wVar.f233144d;
                arrayList.add(jVarA);
            }
            i16 = i17;
            objArr = null;
        }
    }
}
