package i72;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.ra;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;
import wq4.iz3;
import wq4.kv1;
import wq4.ns1;
import wq4.ps1;
import wq4.th1;
import wq4.um1;
import zd2.d4;

/* loaded from: classes3.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f267803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f267804f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m82.h hVar, Continuation continuation, r0 r0Var, HashMap map) {
        super(2, continuation);
        this.f267802d = hVar;
        this.f267803e = r0Var;
        this.f267804f = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f267802d, continuation, this.f267803e, this.f267804f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = (k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList<ps1> list;
        xd2.p pVar;
        String str;
        LinkedList list2;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        kv1 kv1Var;
        LinkedList list3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        um1 um1Var = (um1) ((m82.i) this.f267802d).f303345b;
        HashMap map = new HashMap();
        ArrayList arrayList = ki0.v.f289678a.f289679a;
        kotlin.jvm.internal.o.f(arrayList, "getRemoteUserConfigList(...)");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ki0.t tVar = (ki0.t) it.next();
            if (tVar != null) {
                String str2 = tVar.f289670d;
                kotlin.jvm.internal.o.f(str2, "getUserName(...)");
                map.put(str2, tVar);
            }
        }
        StringBuilder sb6 = new StringBuilder("getNewAnchorPkInfoData success new_pk_mic_infos: ");
        ns1 ns1Var = (ns1) um1Var.getCustom(1);
        sb6.append((ns1Var == null || (list3 = ns1Var.getList(13)) == null) ? null : new Integer(list3.size()));
        sb6.append(" configSize: ");
        sb6.append(map.size());
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", sb6.toString(), null);
        ns1 ns1Var2 = (ns1) um1Var.getCustom(1);
        if (ns1Var2 != null && (kv1Var = (kv1) ns1Var2.getCustom(14)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "originMicPkData = " + ((d4) this.f267803e.business(d4.class)).V, null);
            d4 d4Var = (d4) this.f267803e.business(d4.class);
            String string = kv1Var.getString(0);
            if (string == null) {
                string = "";
            }
            String string2 = kv1Var.getString(1);
            if (string2 == null) {
                string2 = "";
            }
            d4Var.V = new xd2.c(string, string2, kv1Var.getLong(2));
            ((d4) this.f267803e.business(d4.class)).W = false;
            com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "newMicPkData = " + ((d4) this.f267803e.business(d4.class)).V, null);
        }
        ns1 ns1Var3 = (ns1) um1Var.getCustom(1);
        if (ns1Var3 != null && (list2 = ns1Var3.getList(13)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (!x8.D0(((ps1) obj2).getString(2), ((zd2.v0) this.f267803e.business(zd2.v0.class)).k5())) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                ps1 ps1Var = (ps1) next;
                if (((d4) this.f267803e.business(d4.class)).N.contains(ps1Var.getString(2)) && this.f267804f.get(ps1Var.getString(2)) == null) {
                    arrayList3.add(next);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "getNewAnchorPkInfoData filter size: " + arrayList3.size(), null);
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                ps1 ps1Var2 = (ps1) it6.next();
                if (map.containsKey(ps1Var2.getString(2))) {
                    String string3 = ps1Var2.getString(2);
                    th1 th1Var = (th1) ps1Var2.getCustom(3);
                    String headUrl = (th1Var == null || (finderContact4 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact4.getHeadUrl();
                    th1 th1Var2 = (th1) ps1Var2.getCustom(3);
                    String username = (th1Var2 == null || (finderContact3 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact3.getUsername();
                    th1 th1Var3 = (th1) ps1Var2.getCustom(3);
                    String nickname = (th1Var3 == null || (finderContact2 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact2.getNickname();
                    String string4 = ps1Var2.getString(0);
                    int integer = ps1Var2.getInteger(6);
                    th1 th1Var4 = (th1) ps1Var2.getCustom(3);
                    String string5 = th1Var4 != null ? th1Var4.getString(8) : null;
                    th1 th1Var5 = (th1) ps1Var2.getCustom(3);
                    th1 th1Var6 = (th1) ps1Var2.getCustom(3);
                    xd2.p pVar2 = new xd2.p(string3, headUrl, username, nickname, 2, string4, null, true, integer, null, null, 0, 0, false, string5, false, 0L, th1Var5, false, null, th1Var6 != null ? (iz3) th1Var6.getCustom(16) : null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2146287104, null);
                    StringBuilder sb7 = new StringBuilder("getNewAnchorPkInfoData anchorNick: ");
                    th1 th1Var7 = (th1) ps1Var2.getCustom(3);
                    sb7.append((th1Var7 == null || (finderContact = (FinderContact) th1Var7.getCustom(0)) == null) ? null : finderContact.getNickname());
                    com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", sb7.toString(), null);
                    List list4 = ((d4) this.f267803e.business(d4.class)).f443699p;
                    kotlin.jvm.internal.o.f(list4, "<get-recomApplylinkMicUserList>(...)");
                    ah0.v.H(list4, new i0(pVar2));
                    ((d4) this.f267803e.business(d4.class)).v4(pVar2);
                    ((d4) this.f267803e.business(d4.class)).C = 4;
                    ra raVar = (ra) bv4.n0.c(ra.class);
                    String str3 = pVar2.f422721c;
                    if (str3 == null) {
                        str3 = "";
                    }
                    ((f12.d1) raVar).getClass();
                    zb2.h hVar = zb2.h.f443354a;
                    hVar.d(str3);
                    ra raVar2 = (ra) bv4.n0.c(ra.class);
                    String str4 = pVar2.f422721c;
                    if (str4 == null) {
                        str4 = "";
                    }
                    ((f12.d1) raVar2).getClass();
                    hVar.b(str4);
                    ((d4) this.f267803e.business(d4.class)).G3(((d4) this.f267803e.business(d4.class)).D4(ps1Var2.getList(5)), ps1Var2.getString(0), 0);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "add pk mic not in configMap,sdkId: " + ps1Var2.getString(2), null);
                }
            }
            if (arrayList3.size() > 0) {
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                ei0.v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    v0Var.H0(false);
                }
            }
        }
        HashMap map2 = new HashMap();
        List<xd2.p> list5 = ((d4) this.f267803e.business(d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list5, "<get-anchorPkMicUserList>(...)");
        synchronized (list5) {
            for (xd2.p pVar3 : list5) {
                if (pVar3 != null && (str = pVar3.f422719a) != null) {
                    map2.put(str, pVar3);
                }
            }
        }
        ns1 ns1Var4 = (ns1) um1Var.getCustom(1);
        if (ns1Var4 != null && (list = ns1Var4.getList(13)) != null) {
            for (ps1 ps1Var3 : list) {
                if (map2.containsKey(ps1Var3.getString(2)) && (pVar = (xd2.p) map2.get(ps1Var3.getString(2))) != null) {
                    pVar.E = ps1Var3.getString(0);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
