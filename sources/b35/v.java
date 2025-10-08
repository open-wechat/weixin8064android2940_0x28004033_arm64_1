package b35;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f11824d;

    /* renamed from: e */
    public final /* synthetic */ w f11825e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var, w wVar) {
        super(1);
        this.f11824d = a0Var;
        this.f11825e = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.SelectContactRecommendUIC", "commonChatroomSearchResultListener: resultSize: " + it.size(), null);
        a0 a0Var = this.f11824d;
        WxRecyclerView wxRecyclerViewK = a0Var.K3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            mvvmListA.x(this.f11825e);
        }
        List listF = zu4.e.f447591a.f(it);
        List listA = zu4.b.f447590a.a(it);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it5 = ((ArrayList) listF).iterator();
        int i16 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            d3 d3Var = (d3) next;
            e2 e2Var = (e2) ph5.n0.Y(listA, i16);
            if (e2Var != null) {
                StringBuilder sb6 = new StringBuilder();
                String strS0 = d3Var.S0();
                if (strS0 == null) {
                    strS0 = "";
                }
                sb6.append(strS0);
                sb6.append(e2Var.field_memberlist);
                if (hashSet.add(sb6.toString())) {
                    u25.d dVar = new u25.d(null, null, 0, 0, i16, 0, null, false, 239, null);
                    s25.h hVar = s25.j.G;
                    int i18 = s25.j.L;
                    String strH1 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    s25.j jVarA = u25.d.f369206i.a(a0Var.getActivity(), hVar.a(strH1, i18, i16), d3Var, i18, dVar);
                    if (dVar.f369211e == 0) {
                        jVarA.f351536o = true;
                        String string = a0Var.getActivity().getString(R.string.ifx);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        jVarA.f351537p = string;
                    }
                    arrayList.add(jVarA);
                }
            }
            i16 = i17;
        }
        WxRecyclerView wxRecyclerViewK2 = a0Var.K3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
        MvvmList mvvmListA2 = pb3.u0.a(wxRecyclerViewK2);
        if (mvvmListA2 != null) {
            mvvmListA2.m(arrayList, false);
        }
        return oh5.f0.f319900a;
    }
}
