package b35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import r53.i3;

/* loaded from: classes.dex */
public final class i0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f11746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f11747e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f11748f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f11749g;

    public i0(HashMap map, r0 r0Var, List list, h2 h2Var) {
        this.f11746d = map;
        this.f11747e = r0Var;
        this.f11748f = list;
        this.f11749g = h2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        List list;
        String str;
        x25.l0 l0Var;
        Map map;
        fs2.u uVar = (fs2.u) obj;
        this.f11746d.put(new Integer(0), uVar);
        r0 r0Var = this.f11747e;
        ((ArrayList) r0Var.f11811i).clear();
        List resultList = uVar.f233130e;
        kotlin.jvm.internal.o.f(resultList, "resultList");
        Iterator it = resultList.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            List list2 = r0Var.f11811i;
            if (!zHasNext) {
                int size = ((ArrayList) list2).size();
                u25.c cVar = u25.d.f369206i;
                List list3 = this.f11748f;
                if (size > 0) {
                    fs2.w wVar = (fs2.w) ((ArrayList) list2).get(0);
                    d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(wVar.f233145e, true);
                    m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "chatroomSearchTask onFTSSearchEnd, " + wVar.f233145e + ", " + wVar.f233144d + ", contact = " + d3VarN, null);
                    u25.d dVar = new u25.d(wVar, uVar.f233129d, 0, 0, 0, 0, null, false, 252, null);
                    s25.h hVar = s25.j.G;
                    int i17 = s25.j.I;
                    String strH1 = d3VarN.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    String strA = hVar.a(strH1, i17, 0);
                    list = list3;
                    str = "getUsername(...)";
                    s25.j jVarA = cVar.a(r0Var.getActivity(), strA, d3VarN, i17, dVar);
                    jVarA.f351545x = false;
                    jVarA.f351536o = true;
                    jVarA.A = true;
                    String string = r0Var.getActivity().getString(R.string.mdv);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    jVarA.f351537p = string;
                    jVarA.f351541t = ((ArrayList) list2).size() == 1;
                    jVarA.E = (int) wVar.f233144d;
                    list.add(jVarA);
                } else {
                    list = list3;
                    str = "getUsername(...)";
                }
                if (((ArrayList) list2).size() > 1) {
                    d3 d3Var = new d3("fake_user_create_chatroom_more");
                    AppCompatActivity activity = r0Var.getActivity();
                    s25.h hVar2 = s25.j.G;
                    String strH12 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH12, str);
                    int i18 = s25.j.f351527J;
                    s25.j jVarA2 = cVar.a(activity, hVar2.a(strH12, i18, 2), d3Var, i18, new u25.d(null, null, 0, 0, 0, 0, null, false, 255, null));
                    jVarA2.f351547z = true;
                    jVarA2.f351543v = false;
                    list.add(jVarA2);
                }
                oh5.l lVar = new oh5.l("view_id", "group_list_recommend");
                oh5.l lVar2 = new oh5.l("appear_type", "3");
                oh5.l lVar3 = new oh5.l("exist_group_list_num", String.valueOf(((ArrayList) list2).size()));
                oh5.l lVar4 = new oh5.l("select_num", "0");
                AppCompatActivity activity2 = r0Var.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                Map mapJ = ph5.c1.j(lVar, lVar2, lVar3, lVar4, new oh5.l("create_group_sessionid", ((l1) d05.z.f207384a.a(activity2).a(l1.class)).I3()));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_exp", null, mapJ, 35568);
                ft4.f fVarD3 = r0Var.D3();
                if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null && (map = l0Var.D) != null) {
                    ((LinkedHashMap) map).clear();
                    map.putAll(mapJ);
                }
                Object objEmit = this.f11749g.emit(new ArrayList(list), continuation);
                return objEmit == uh5.a.f373049d ? objEmit : oh5.f0.f319900a;
            }
            Object next = it.next();
            int i19 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            fs2.w wVar2 = (fs2.w) next;
            m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "SearchChatroomBySegmentedWord index:" + i16 + ", entityId:" + wVar2.f233144d + ", auxIndex:" + wVar2.f233145e, null);
            if (wVar2.f233144d > 0) {
                ((ArrayList) list2).add(wVar2);
            }
            i16 = i19;
        }
    }
}
