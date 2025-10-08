package b35;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r f11788d;

    /* renamed from: e */
    public final /* synthetic */ p f11789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, p pVar) {
        super(1);
        this.f11788d = rVar;
        this.f11789e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "relatedUserSearchResultListener: resultSize: " + it.size(), null);
        r rVar = this.f11788d;
        WxRecyclerView wxRecyclerViewK = rVar.K3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            mvvmListA.x(this.f11789e);
        }
        List listF = zu4.e.f447591a.f(it);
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
            if (hashSet.add(d3Var.h1())) {
                u25.d dVar = new u25.d(null, null, 0, 0, i16, 0, null, false, 239, null);
                s25.h hVar = s25.j.G;
                int i18 = s25.j.M;
                String strH1 = d3Var.h1();
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                s25.j jVarA = u25.d.f369206i.a(rVar.getActivity(), hVar.a(strH1, i18, i16), d3Var, i18, dVar);
                if (dVar.f369211e == 0) {
                    jVarA.f351536o = true;
                    String string = rVar.getActivity().getString(R.string.ifw);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    jVarA.f351537p = string;
                }
                arrayList.add(jVarA);
            }
            i16 = i17;
        }
        WxRecyclerView wxRecyclerViewK2 = rVar.K3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
        MvvmList mvvmListA2 = pb3.u0.a(wxRecyclerViewK2);
        if (mvvmListA2 != null) {
            mvvmListA2.m(arrayList, false);
        }
        return oh5.f0.f319900a;
    }
}
