package b35;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import d35.l2;
import d35.v4;
import d35.w2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import r53.i3;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f11741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(r0 r0Var) {
        super(1);
        this.f11741d = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 l0Var;
        r0 r0Var;
        Object obj2;
        r0 r0Var2;
        int i16;
        x25.l0 l0Var2;
        HashSet hashSet;
        Iterator it;
        hs2.b bVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.w wVar = (x25.w) state.a(x25.w.class);
        r0 r0Var3 = this.f11741d;
        if (wVar != null) {
            ((ArrayList) r0Var3.f11811i).clear();
            if (!wk5.n0.K(wVar.f419654c)) {
                ft4.e eVar = wVar.f233568a;
                if (eVar == null || !(eVar instanceof x25.x)) {
                    l0Var = state;
                    r0Var = r0Var3;
                } else {
                    x25.x xVar = (x25.x) eVar;
                    StringBuilder sb6 = new StringBuilder("startSearch ");
                    String str = xVar.f419658b;
                    sb6.append(str);
                    sb6.append(", multiSearch:");
                    boolean z16 = xVar.f419660d;
                    sb6.append(z16);
                    m2.j("MicroMsg.SelectContactAddressBookSearchUIC", sb6.toString(), null);
                    ArrayList arrayList = r0Var3.f11808f;
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it5.next());
                    }
                    arrayList.clear();
                    HashMap map = new HashMap();
                    hs2.b bVar2 = hs2.b.f264699d;
                    HashSet hashSet2 = state.f419611p;
                    oh5.g gVar = r0Var3.f11807e;
                    if (z16) {
                        r0Var3.f11812m = str;
                        h2 h2VarB = q2.b(0, 0, null, 7, null);
                        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                        h2 h2VarB2 = q2.b(0, 0, null, 7, null);
                        m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "searchChatroomInMultiSearch, query:" + str, null);
                        fs2.t tVar = new fs2.t();
                        tVar.f233111c = str;
                        tVar.f233110b = 99;
                        tVar.f233122n = (q3) ((oh5.n) gVar).getValue();
                        HashSet hashSet3 = hashSet2;
                        hs2.b bVar3 = bVar2;
                        tVar.f233121m = new c0(r0Var3, xVar, h2VarB2, 0, true);
                        arrayList.add(((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar));
                        LifecycleScope lifecycleScopeB3 = r0Var3.B3();
                        if (lifecycleScopeB3 != null) {
                            r0Var2 = r0Var3;
                            us4.i.d(lifecycleScopeB3, null, new j0(h2VarB2, map, r0Var3, listSynchronizedList, h2VarB, null), 1, null);
                        } else {
                            r0Var2 = r0Var3;
                        }
                        Iterator it6 = xVar.f419659c.iterator();
                        int i17 = 0;
                        while (it6.hasNext()) {
                            Object next = it6.next();
                            int i18 = i17 + 1;
                            if (i17 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            String str2 = (String) next;
                            m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "startSearch multi " + i18 + ", sub query:" + str2, null);
                            if (!wk5.n0.K(str2)) {
                                h2 h2VarB3 = q2.b(0, 0, null, 7, null);
                                fs2.t tVar2 = new fs2.t();
                                tVar2.f233111c = str2;
                                tVar2.f233110b = 16;
                                hs2.b bVar4 = bVar3;
                                tVar2.f233120l = bVar4;
                                tVar2.f233122n = (q3) ((oh5.n) gVar).getValue();
                                tVar2.f233115g = new int[]{131072};
                                it = it6;
                                bVar = bVar4;
                                tVar2.f233121m = new c0(r0Var2, xVar, h2VarB3, i18, true);
                                tVar2.f233124p = true;
                                HashSet hashSet4 = hashSet3;
                                tVar2.f233118j.addAll(hashSet4);
                                fs2.c cVarOb = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar2);
                                m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "startSearch multi " + cVarOb.hashCode(), null);
                                arrayList.add(cVarOb);
                                LifecycleScope lifecycleScopeB32 = r0Var2.B3();
                                if (lifecycleScopeB32 != null) {
                                    l0Var2 = state;
                                    hashSet = hashSet4;
                                    i16 = i18;
                                    us4.i.d(lifecycleScopeB32, null, new l0(h2VarB3, map, i18, r0Var2, xVar, listSynchronizedList, h2VarB, null), 1, null);
                                } else {
                                    l0Var2 = state;
                                    hashSet = hashSet4;
                                    i16 = i18;
                                }
                            } else {
                                i16 = i18;
                                HashSet hashSet5 = hashSet3;
                                l0Var2 = state;
                                hashSet = hashSet5;
                                hs2.b bVar5 = bVar3;
                                it = it6;
                                bVar = bVar5;
                            }
                            i17 = i16;
                            x25.l0 l0Var3 = l0Var2;
                            hashSet3 = hashSet;
                            state = l0Var3;
                            Iterator it7 = it;
                            bVar3 = bVar;
                            it6 = it7;
                        }
                        l0Var = state;
                        LifecycleScope lifecycleScopeB33 = r0Var2.B3();
                        if (lifecycleScopeB33 != null) {
                            us4.i.d(lifecycleScopeB33, null, new n0(h2VarB, r0Var2, xVar, map, null), 1, null);
                        }
                        r0Var = r0Var2;
                    } else {
                        l0Var = state;
                        h2 h2VarB4 = q2.b(0, 0, null, 7, null);
                        fs2.t tVar3 = new fs2.t();
                        tVar3.f233111c = str;
                        tVar3.f233110b = 16;
                        tVar3.f233120l = bVar2;
                        tVar3.f233122n = (q3) ((oh5.n) gVar).getValue();
                        r0Var = r0Var3;
                        if (((Boolean) ((oh5.n) r0Var.f11806d).getValue()).booleanValue()) {
                            tVar3.f233115g = new int[]{131072};
                        } else {
                            tVar3.f233115g = new int[]{131072, 131081};
                        }
                        tVar3.f233121m = new c0(r0Var, xVar, h2VarB4, 0, false);
                        tVar3.f233124p = true;
                        tVar3.f233118j.addAll(hashSet2);
                        fs2.c cVarOb2 = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar3);
                        m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "startSearch " + cVarOb2.hashCode(), null);
                        arrayList.add(cVarOb2);
                        LifecycleScope lifecycleScopeB34 = r0Var.B3();
                        if (lifecycleScopeB34 != null) {
                            us4.i.d(lifecycleScopeB34, null, new p0(h2VarB4, map, r0Var, xVar, null), 1, null);
                        }
                    }
                }
                r0.J3(r0Var).k().setVisibility(8);
                r0.J3(r0Var).h().setVisibility(0);
            } else {
                l0Var = state;
                r0Var = r0Var3;
                r0.J3(r0Var).k().setVisibility(0);
                r0.J3(r0Var).h().setVisibility(8);
                r0Var.K3();
                wVar.f419655d.invoke();
            }
        } else {
            l0Var = state;
            r0Var = r0Var3;
        }
        x25.l0 l0Var4 = l0Var;
        x25.u uVar = (x25.u) l0Var4.a(x25.u.class);
        if (uVar != null) {
            if (!wk5.n0.K(uVar.f419646c)) {
                r0.J3(r0Var).k().setVisibility(8);
                r0.J3(r0Var).h().setVisibility(0);
            } else {
                r0.J3(r0Var).k().setVisibility(0);
                r0.J3(r0Var).h().setVisibility(8);
                r0Var.K3();
                uVar.f419647d.invoke();
            }
        }
        ft4.d dVar = l0Var4.f233567d;
        if (dVar != null && (dVar instanceof x25.v)) {
            x25.v vVar = (x25.v) dVar;
            t25.c cVar = vVar.f419650b.f351532h;
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.ui.mvvm.item.extension.addressbook.SelectContactAddressBookListItemExtension");
            u25.d dVar2 = (u25.d) cVar;
            HashMap map2 = l0Var4.f419617v;
            if (map2 != null && (obj2 = map2.get(Integer.valueOf(dVar2.f369209c))) != null) {
                fs2.u uVar2 = obj2 instanceof fs2.u ? (fs2.u) obj2 : null;
                if (uVar2 != null) {
                    s25.j jVar = vVar.f419650b;
                    boolean z17 = jVar.f351546y;
                    MvvmList mvvmList = vVar.f419651c;
                    if (z17) {
                        List list = uVar2.f233130e;
                        List listSubList = list.subList(3, list.size());
                        ArrayList arrayList2 = new ArrayList();
                        int i19 = 0;
                        for (Object obj3 : listSubList) {
                            int i26 = i19 + 1;
                            if (i19 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            fs2.w wVar2 = (fs2.w) obj3;
                            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(wVar2.f233145e, true);
                            u25.d dVar3 = new u25.d(wVar2, uVar2.f233129d, dVar2.f369209c, i19 + 3, 0, 0, null, true, 112, null);
                            s25.h hVar = s25.j.G;
                            int i27 = s25.j.S;
                            String strH1 = d3VarN.h1();
                            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                            arrayList2.add(u25.d.f369206i.a(r0Var.getActivity(), hVar.a(strH1, i27, dVar3.f369209c), d3VarN, i27, dVar3));
                            i19 = i26;
                        }
                        if (mvvmList != null) {
                            MvvmList.o(mvvmList, arrayList2, false, 2, null);
                        }
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        List list2 = uVar2.f233130e;
                        for (fs2.w wVar3 : list2.subList(3, list2.size())) {
                            s25.h hVar2 = s25.j.G;
                            String auxIndex = wVar3.f233145e;
                            kotlin.jvm.internal.o.f(auxIndex, "auxIndex");
                            arrayList3.add(hVar2.a(auxIndex, s25.j.S, dVar2.f369209c));
                        }
                        if (mvvmList != null) {
                            mvvmList.s(arrayList3);
                        }
                    }
                    s25.j jVar2 = (s25.j) jVar.F0();
                    jVar2.f351546y = !jVar2.f351546y;
                    if (mvvmList != null) {
                        MvvmList.z(mvvmList, jVar2, false, 2, null);
                    }
                }
            }
        }
        ft4.d dVar4 = l0Var4.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.f)) {
            if (r0.J3(r0Var).h().getVisibility() == 0) {
                StringBuilder sb7 = new StringBuilder("select More Button by search, relatedChatroomList: ");
                sb7.append(((ArrayList) r0Var.f11811i).size());
                m2.j("MicroMsg.SelectContactAddressBookSearchUIC", sb7.toString(), null);
                if (!r1.isEmpty()) {
                    Intent intent = new Intent(r0Var.getActivity(), (Class<?>) MvvmContactListUI.class);
                    intent.putExtra("titile", r0Var.getActivity().getString(R.string.mdv));
                    d05.j0.a(intent, d35.b.class);
                    intent.putExtra("detail_query", r0Var.f11812m);
                    d05.j0.a(intent, v4.class);
                    d05.j0.a(intent, w2.class);
                    d05.j0.a(intent, l2.class);
                    d05.j0.a(intent, i1.class);
                    d05.j0.a(intent, e.class);
                    AppCompatActivity activity = r0Var.getActivity();
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(intent);
                    Collections.reverse(arrayList4);
                    ie0.a.d(activity, arrayList4.toArray(), "com/tencent/mm/ui/mvvm/uic/addressbook/SelectContactAddressBookSearchStrictDupUIC", "showMoreRelatedChatroom", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(activity, "com/tencent/mm/ui/mvvm/uic/addressbook/SelectContactAddressBookSearchStrictDupUIC", "showMoreRelatedChatroom", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
