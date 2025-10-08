package b35;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ List f11781d;

    /* renamed from: e */
    public final /* synthetic */ r f11782e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(List list, r rVar) {
        super(1);
        this.f11781d = list;
        this.f11782e = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Throwable] */
    @Override // di5.l
    public Object invoke(Object obj) {
        r rVar;
        boolean z16;
        x25.l0 l0Var;
        Map map;
        List list;
        Object[] objArr;
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object[] objArr2 = null;
        m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "commonChatroomSearchResultListener: resultSize: " + it.size(), null);
        ArrayList arrayList = new ArrayList();
        zu4.d dVar = zu4.e.f447591a;
        List list2 = this.f11781d;
        Iterator it5 = ((ArrayList) dVar.f(list2)).iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            rVar = this.f11782e;
            if (!zHasNext) {
                break;
            }
            String strL2 = ((d3) it5.next()).l2();
            if (strL2 == null) {
                strL2 = "";
            }
            SpannableString spannableString = new SpannableString(strL2);
            spannableString.setSpan(new ForegroundColorSpan(rVar.getActivity().getColor(R.color.Brand_100)), 0, strL2.length(), 33);
            arrayList.add(spannableString);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rVar.getActivity().getString(R.string.o6l));
        Iterator it6 = arrayList.iterator();
        int i16 = 0;
        while (it6.hasNext()) {
            Object next = it6.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            CharSequence charSequence = (CharSequence) next;
            if (i16 > 0) {
                spannableStringBuilder.append((CharSequence) rVar.getActivity().getString(R.string.o6m));
            }
            spannableStringBuilder.append(charSequence);
            i16 = i17;
        }
        rVar.K3().k().getAdapter();
        List list3 = rVar.f11802f;
        ((ArrayList) list3).clear();
        ((ArrayList) list3).addAll(it);
        WxRecyclerView wxRecyclerViewK = rVar.K3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            mvvmListA.x(rVar.f11803g);
        }
        List listF = dVar.f(it);
        List listA = zu4.b.f447590a.a(it);
        ArrayList arrayList2 = new ArrayList();
        Iterator it7 = ph5.n0.I0(listF, 3).iterator();
        int i18 = 0;
        while (true) {
            boolean zHasNext2 = it7.hasNext();
            u25.c cVar = u25.d.f369206i;
            if (!zHasNext2) {
                ArrayList arrayList3 = (ArrayList) listF;
                if (arrayList3.size() > 3) {
                    d3 d3Var = new d3("fake_user_create_chatroom_more");
                    AppCompatActivity activity = rVar.getActivity();
                    s25.h hVar = s25.j.G;
                    String strH1 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    int i19 = s25.j.f351527J;
                    s25.j jVarA = cVar.a(activity, hVar.a(strH1, i19, 2), d3Var, i19, new u25.d(null, null, 0, 0, 0, 0, null, false, 255, null));
                    jVarA.f351547z = true;
                    z16 = false;
                    jVarA.f351543v = false;
                    arrayList2.add(jVarA);
                } else {
                    z16 = false;
                }
                WxRecyclerView wxRecyclerViewK2 = rVar.K3().k();
                kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
                MvvmList mvvmListA2 = pb3.u0.a(wxRecyclerViewK2);
                if (mvvmListA2 != null) {
                    mvvmListA2.m(arrayList2, z16);
                }
                oh5.l lVar = new oh5.l("view_id", "group_list_recommend");
                oh5.l lVar2 = new oh5.l("appear_type", "2");
                oh5.l lVar3 = new oh5.l("exist_group_list_num", String.valueOf(arrayList3.size()));
                oh5.l lVar4 = new oh5.l("select_num", String.valueOf(list2.size()));
                AppCompatActivity activity2 = rVar.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                Map mapJ = ph5.c1.j(lVar, lVar2, lVar3, lVar4, new oh5.l("create_group_sessionid", ((l1) d05.z.f207384a.a(activity2).a(l1.class)).I3()));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_exp", null, mapJ, 35568);
                ft4.f fVarD3 = rVar.D3();
                if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null && (map = l0Var.D) != null) {
                    ((LinkedHashMap) map).clear();
                    map.putAll(mapJ);
                }
                return oh5.f0.f319900a;
            }
            Object next2 = it7.next();
            int i26 = i18 + 1;
            if (i18 < 0) {
                ?? r16 = objArr2;
                ph5.c0.p();
                throw r16;
            }
            d3 d3Var2 = (d3) next2;
            m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "Processing contact " + i18 + ": " + d3Var2.h1(), objArr2);
            e2 e2Var = (e2) ph5.n0.Y(listA, i18);
            if (e2Var != null) {
                m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "Adding contact " + i18 + " to list", null);
                list = listA;
                int i27 = i18;
                u25.d dVar2 = new u25.d(null, null, 0, 0, i27, 0, null, false, 239, null);
                s25.h hVar2 = s25.j.G;
                int i28 = s25.j.I;
                String strH12 = d3Var2.h1();
                kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                s25.j jVarA2 = cVar.a(rVar.getActivity(), hVar2.a(strH12, i28, i27), d3Var2, i28, dVar2);
                jVarA2.f351545x = false;
                jVarA2.f351547z = true;
                jVarA2.A = true;
                jVarA2.E = e2Var.field_memberCount;
                jVarA2.k(spannableStringBuilder);
                if (i27 == 0) {
                    jVarA2.f351536o = true;
                    String string = rVar.getActivity().getString(R.string.mdw);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    jVarA2.f351537p = string;
                    jVarA2.f351538q = rVar.getActivity().getResources().getColor(R.color.a);
                    jVarA2.f351539r = false;
                }
                if (i26 == ((ArrayList) listF).size()) {
                    jVarA2.f351541t = true;
                }
                arrayList2.add(jVarA2);
                objArr = null;
            } else {
                list = listA;
                objArr = null;
                m2.s("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "chatroomMemberList missing for index " + i18, null);
            }
            objArr2 = objArr;
            i18 = i26;
            listA = list;
        }
    }
}
