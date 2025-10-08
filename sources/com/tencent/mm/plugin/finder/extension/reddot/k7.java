package com.tencent.mm.plugin.finder.extension.reddot;

import android.app.Activity;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.RedDotExposureEventEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderExceptionDetectStruct;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fl2;
import wq4.gl2;
import wq4.hu2;
import wq4.jk2;
import wq4.kr2;
import wq4.lk2;
import wq4.nc2;
import wq4.nk2;
import wq4.o61;
import wq4.og5;
import wq4.pk2;
import wq4.qk2;
import wq4.qw0;

/* loaded from: classes9.dex */
public final class k7 extends f2 {
    public final CopyOnWriteArraySet A;
    public final List B;
    public final ConcurrentHashMap C;
    public final ConcurrentHashMap D;
    public final ConcurrentHashMap E;

    /* renamed from: f, reason: collision with root package name */
    public final pp2.v8 f99823f;

    /* renamed from: g, reason: collision with root package name */
    public final w9 f99824g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f99825h;

    /* renamed from: i, reason: collision with root package name */
    public final w1 f99826i;

    /* renamed from: j, reason: collision with root package name */
    public final x9 f99827j;

    /* renamed from: k, reason: collision with root package name */
    public c3 f99828k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f99829l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f99830m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f99831n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f99832o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f99833p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f99834q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f99835r;

    /* renamed from: s, reason: collision with root package name */
    public long f99836s;

    /* renamed from: t, reason: collision with root package name */
    public long f99837t;

    /* renamed from: u, reason: collision with root package name */
    public int f99838u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f99839v;

    /* renamed from: w, reason: collision with root package name */
    public int f99840w;

    /* renamed from: x, reason: collision with root package name */
    public ra f99841x;

    /* renamed from: y, reason: collision with root package name */
    public final ConcurrentHashMap f99842y;

    /* renamed from: z, reason: collision with root package name */
    public final ConcurrentHashMap f99843z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(pp2.v8 storage) {
        super(storage);
        kotlin.jvm.internal.o.g(storage, "storage");
        this.f99823f = storage;
        this.f99824g = new w9(this);
        this.f99825h = oh5.h.a(new a7(this));
        this.f99826i = new w1(this);
        this.f99827j = new x9();
        this.f99829l = oh5.h.a(v6.f100176d);
        this.f99830m = oh5.h.a(new f7(this));
        this.f99831n = oh5.h.a(new j7(this));
        this.f99832o = oh5.h.a(new j6(this));
        this.f99833p = oh5.h.a(new z6(this));
        this.f99834q = oh5.h.a(new w6(this));
        this.f99835r = oh5.h.a(b7.f99614d);
        this.f99842y = new ConcurrentHashMap();
        this.f99843z = new ConcurrentHashMap();
        this.A = new CopyOnWriteArraySet();
        this.B = ph5.c0.i(r6.f100065d, s6.f100123d);
        this.C = new ConcurrentHashMap();
        this.D = new ConcurrentHashMap();
        this.E = new ConcurrentHashMap();
    }

    public static boolean i1(k7 k7Var, lk2 lk2Var, String str, boolean z16, boolean z17, int i16, Object obj) {
        Object next;
        boolean z18 = (i16 & 4) != 0 ? true : z16;
        boolean z19 = (i16 & 8) != 0 ? false : z17;
        k7Var.getClass();
        LinkedList show_infos = lk2Var.f404137g;
        kotlin.jvm.internal.o.f(show_infos, "show_infos");
        Iterator it = show_infos.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((kr2) next).f403377i, str)) {
                break;
            }
        }
        kr2 kr2Var = (kr2) next;
        StringBuilder sb6 = new StringBuilder("handleShowInfoForAppPush removeShowInfo path:");
        sb6.append(str);
        sb6.append(" isIgnoreDependency:");
        sb6.append(z18);
        sb6.append(" ignoreFreqLimit:");
        sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403384s) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", sb6.toString(), null);
        if (kr2Var != null && kr2Var.f403384s == 1) {
            return false;
        }
        if (kr2Var != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            fk2.q2.m(q2Var, lk2Var, kr2Var, 2, null, 1L, 8, null);
            if (z19) {
                LinkedList<kr2> show_infos2 = lk2Var.f404137g;
                kotlin.jvm.internal.o.f(show_infos2, "show_infos");
                for (kr2 kr2Var2 : show_infos2) {
                    kotlin.jvm.internal.o.d(kr2Var2);
                    fk2.q2.m(q2Var, lk2Var, kr2Var2, 2, null, 1L, 8, null);
                }
            }
        }
        return j42.n0.g(lk2Var, str, z18) != null;
    }

    @Override // pp2.c9
    public boolean A() {
        h90.e1 e1Var = (h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class));
        e1Var.getClass();
        return (((nt0.w1.i() & 8192) > 8192L ? 1 : ((nt0.w1.i() & 8192) == 8192L ? 0 : -1)) != 0) || e1Var.da();
    }

    @Override // pp2.f9
    public void B0(boolean z16, l2 l2Var) {
        ((r4) this.f99697d).K(z16, l2Var);
    }

    @Override // pp2.c9
    public LinkedList C(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return ((d3) ((oh5.n) this.f99830m).getValue()).a(source);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0267 A[EDGE_INSN: B:226:0x0267->B:129:0x0267 BREAK  A[LOOP:3: B:112:0x0239->B:229:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[LOOP:3: B:112:0x0239->B:229:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e1 A[PHI: r7
  0x01e1: PHI (r7v7 com.tencent.mm.plugin.finder.extension.reddot.ra) = 
  (r7v6 com.tencent.mm.plugin.finder.extension.reddot.ra)
  (r7v6 com.tencent.mm.plugin.finder.extension.reddot.ra)
  (r7v8 com.tencent.mm.plugin.finder.extension.reddot.ra)
 binds: [B:77:0x01c0, B:79:0x01c3, B:88:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // pp2.z8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.extension.reddot.ra C0(wq4.lk2 r29, java.lang.String r30, java.util.HashSet r31, boolean r32, oh5.l r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.k7.C0(wq4.lk2, java.lang.String, java.util.HashSet, boolean, oh5.l):com.tencent.mm.plugin.finder.extension.reddot.ra");
    }

    @Override // pp2.c9
    public Set D(String path, String username) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
        return pp2.c9.B(this, path, q6.f100000d, false, username, 4, null);
    }

    @Override // pp2.z8
    public void D0(lk2 local, String source) throws JSONException {
        String str;
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(local, "local");
        kotlin.jvm.internal.o.g(source, "source");
        int i16 = local.f404135e;
        String str2 = local.f404144q;
        if (str2 == null) {
            str2 = "";
        }
        oh5.l lVarP = P(local);
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f99842y.entrySet()) {
            synchronized (entry.getValue()) {
                String str3 = (String) entry.getKey();
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    ra raVar = (ra) it.next();
                    if (raVar.field_ctrInfo.f404135e == i16 && raVar.L0(str2)) {
                        Object linkedList = map.get(str3);
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            map.put(str3, linkedList);
                        }
                        ((LinkedList) linkedList).add(raVar);
                        it.remove();
                    }
                }
            }
        }
        if (!map.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[reBuildPathWithCtrInfo] type=" + i16 + " clearMap=" + map + " source=" + source, null);
        }
        Iterator it5 = map.entrySet().iterator();
        while (it5.hasNext()) {
            for (ra raVar2 : (Iterable) ((Map.Entry) it5.next()).getValue()) {
                pp2.v8 v8Var = this.f99823f;
                ht4.e0 e0Var = ra.Q;
                raVar2.J0(v8Var, true);
            }
        }
        C0(local, source, new HashSet(), false, lVarP);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            if (!r11.contains(entry2.getKey())) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            String str4 = (String) entry3.getKey();
            for (ra raVar3 : (Iterable) entry3.getValue()) {
                pp2.v8 v8Var2 = this.f99823f;
                ht4.e0 e0Var2 = ra.Q;
                raVar3.J0(v8Var2, true);
            }
            String str5 = local.f404144q;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = str5;
            boolean zS = s(str4, null);
            ra raVarR = pp2.c9.r(this, str4, local.f404144q, false, false, 12, null);
            if (raVarR != null) {
                kr2 kr2VarP0 = raVarR.P0(str4);
                if (kr2VarP0 != null) {
                    k9 k9Var = k9.f99846a;
                    str = str4;
                    k9Var.a("reBuildPathWithCtrInfo_show", false, str4, null, null, str6, zS);
                    k9.b(k9Var, "reBuildPathWithCtrInfo_show", true, str4, kr2VarP0, raVarR, null, s(str, raVarR), 32, null);
                } else {
                    str = str4;
                    k9.f99846a.a("reBuildPathWithCtrInfo", false, str4, null, null, str6, zS);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                str = str4;
                f0Var = null;
            }
            if (f0Var == null) {
                k9.f99846a.a("reBuildPathWithCtrInfo_null", false, str, null, null, str6, zS);
            }
        }
    }

    @Override // pp2.c9
    public void E(String path, String tipsUuid, ra ctrlInfo) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(tipsUuid, "tipsUuid");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        ((g3) ((oh5.n) this.f99829l).getValue()).a(path, tipsUuid, ctrlInfo);
    }

    @Override // pp2.c9
    public String E0(int i16) {
        return com.tencent.mm.plugin.finder.assist.w2.a(i16);
    }

    @Override // pp2.c9
    public void F(int i16) {
        b1 b1VarF1 = f1();
        lk2 lk2Var = new lk2();
        LinkedList linkedList = lk2Var.f404137g;
        kr2 kr2Var = new kr2();
        kr2Var.f403373e = i16;
        kr2Var.f403377i = "finder_wx_private_msg_entrance";
        linkedList.add(kr2Var);
        b1VarF1.k(lk2Var);
    }

    @Override // pp2.c9
    public void F0(int i16, int i17, int i18, int i19, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        f1().j(i16, i17, i18, i19, username);
    }

    @Override // pp2.c9
    public void G(jk2 redDot) {
        kotlin.jvm.internal.o.g(redDot, "redDot");
        long jC = kc.c() - rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_EXIT_FINDER_TL_LONG_SYNC, 0L);
        ArrayList arrayList = new ArrayList();
        lk2 lk2Var = (lk2) redDot.getCustom(1);
        if (lk2Var != null) {
            arrayList.add(lk2Var);
        }
        kotlin.jvm.internal.o.f(redDot.getList(2), "getCtrl_info_list(...)");
        if (!r5.isEmpty()) {
            arrayList.addAll(redDot.getList(2));
        }
        HashSet hashSet = new HashSet();
        ArrayList<lk2> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((lk2) obj).f404151x)) {
                arrayList2.add(obj);
            }
        }
        for (lk2 lk2Var2 : arrayList2) {
            StringBuilder sb6 = new StringBuilder("[notifyRedDot] overFreq=");
            ya yaVar = ya.f100253a;
            sb6.append(jC >= yaVar.l());
            sb6.append(' ');
            sb6.append(j42.n0.e(lk2Var2));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", sb6.toString(), null);
            if (!j42.n0.c(lk2Var2) && jC < yaVar.l()) {
                j42.n0.f(lk2Var2, false, 1, null);
                LinkedList linkedList = lk2Var2.f404137g;
                if (linkedList != null) {
                    ah0.v.c0(linkedList, c7.f99634d);
                }
            }
            lk2 lk2Var3 = (lk2) redDot.getCustom(1);
            int i16 = lk2Var3 != null ? lk2Var3.f404135e : 0;
            if (j42.n0.c(lk2Var2) || !(i16 == 2 || i16 == 1 || i16 == 29)) {
                pp2.z8.u0(this, lk2Var2, "notifyRedDot", null, true, null, 20, null);
            } else {
                f1().k(lk2Var2);
            }
        }
    }

    @Override // pp2.z8
    public kr2 G0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return b0(path, k12.b.f285577e.m0());
    }

    @Override // pp2.c9
    public boolean H() {
        return ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).da();
    }

    @Override // pp2.c9
    public void H0(fl2 revoke) {
        kotlin.jvm.internal.o.g(revoke, "revoke");
        StringBuilder sb6 = new StringBuilder("[revokeTabTips] ");
        LinkedList list = revoke.getList(0);
        kotlin.jvm.internal.o.f(list, "getRevoke_tab_tips_info(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((gl2) it.next()).getString(0));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", sb6.toString(), null);
        ah0.v.N("Finder.RedDotManager", new i7(revoke, this));
    }

    @Override // pp2.c9
    public int I() {
        return this.f99840w;
    }

    @Override // pp2.z8
    public ra I0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return pp2.c9.r(this, path, k12.b.f285577e.m0(), false, false, 12, null);
    }

    @Override // pp2.c9
    public void J() {
        ra raVar;
        Object objPrevious;
        ConcurrentHashMap concurrentHashMap = this.f99842y;
        Enumeration enumerationKeys = concurrentHashMap.keys();
        kotlin.jvm.internal.o.f(enumerationKeys, "keys(...)");
        ArrayList<String> list = Collections.list(enumerationKeys);
        kotlin.jvm.internal.o.f(list, "list(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "resetNotifyAllPathWithCrlInfo#reset, list:" + list, null);
        HashMap map = new HashMap(concurrentHashMap);
        concurrentHashMap.clear();
        for (String str : list) {
            List list2 = (List) map.get(str);
            if (list2 != null) {
                ListIterator listIterator = list2.listIterator(list2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    kotlin.jvm.internal.o.d(str);
                    if (((ra) objPrevious).P0(str) != null) {
                        break;
                    }
                }
                raVar = (ra) objPrevious;
            } else {
                raVar = null;
            }
            k9 k9Var = k9.f99846a;
            kotlin.jvm.internal.o.d(str);
            k9.b(k9Var, "resetNotifyAllPathWithCrlInfo", false, str, raVar != null ? raVar.P0(str) : null, raVar, null, s(str, raVar), 32, null);
            fk2.q2.l(fk2.q2.f230565a, raVar, raVar != null ? raVar.P0(str) : null, 11, null, 0L, 24, null);
        }
    }

    @Override // pp2.c9
    public void J0(o61 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ((d3) ((oh5.n) this.f99830m).getValue()).b(resp);
    }

    @Override // pp2.c9
    public void K(boolean z16) {
        if (!z16) {
            o42.g.f316463a.d("#setEnableShowEntranceRedDot");
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_NEAR_BY_ENABLE_SHOW_ENTRANCE_REDDOT_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }

    @Override // pp2.f9
    public void K0(Activity activity) throws JSONException {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (a20.f118939a.b0() && g1() && ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ga(activity)) {
            ra raVarI0 = I0("FinderEntrance");
            kr2 kr2VarP0 = raVarI0 != null ? raVarI0.P0("FinderEntrance") : null;
            if (raVarI0 != null && kr2VarP0 != null) {
                fk2.q2 q2Var = fk2.q2.f230565a;
                jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
                fk2.q2.h(q2Var, "2", raVarI0, kr2VarP0, 2, jzVar != null ? jzVar.J3() : null, 1, 0, null, 0, 1, null, 0, null, 7616, null);
            }
        }
        int iE3 = ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).E3();
        boolean z16 = activity.getIntent().getIntExtra("FROM_SCENE_KEY", 2) == 6;
        if (!z16 && g1()) {
            Q("FinderEntrance");
            Q("FinderMentionEntrance");
            Q("Discovery");
        }
        a2.f99564a = -1;
        a2.f99565b = 0L;
        a2.f99566c = "";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[exitFinderBefore] isSourceFromShareToTimeline=" + z16 + " needClearRedDotWhenEnter=" + g1() + ", tabType=" + iE3, null);
    }

    @Override // pp2.c9
    public List L(String source, String path, di5.l filter) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(filter, "filter");
        LinkedList linkedList = new LinkedList();
        List list = (List) this.f99842y.get(path);
        if (list != null) {
            synchronized (list) {
                ArrayList<ra> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Boolean) filter.invoke(obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                for (ra raVar : arrayList) {
                    M(raVar.field_ctrInfo, source);
                    boolean zB1 = b1(raVar);
                    if (zB1) {
                        linkedList.add(raVar);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", source + " [revokeRedDot] " + raVar + ",ret=" + zB1, null);
                }
            }
        }
        return linkedList;
    }

    @Override // pp2.z8
    public CopyOnWriteArraySet L0() {
        return this.A;
    }

    @Override // pp2.c9
    public void M(lk2 lk2Var, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (lk2Var != null) {
            ra raVar = new ra();
            raVar.y0(lk2Var);
            String strA = l9.a(raVar.Y0());
            ConcurrentHashMap concurrentHashMap = this.C;
            e6 e6Var = (e6) concurrentHashMap.get(strA);
            if (e6Var != null) {
                if (!(kotlin.jvm.internal.o.b(e6Var.f99672b, lk2Var.f404138h) || kotlin.jvm.internal.o.b(source, "notifyTabTip"))) {
                    e6Var = null;
                }
                if (e6Var != null) {
                    concurrentHashMap.remove(strA);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[clearEnterTabTipsExtInfo] PATH=" + strA + " tips_id=" + lk2Var.f404138h + " source=" + source, null);
                }
            }
        }
    }

    @Override // pp2.f9
    public void M0(RedDotExposureEventEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((r4) this.f99697d).J(event);
        g3 g3Var = (g3) ((oh5.n) this.f99829l).getValue();
        synchronized (g3Var) {
            g3Var.e(event);
        }
    }

    @Override // pp2.c9
    public void N(String source, LinkedList revokeList) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(revokeList, "revokeList");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(source);
        sb6.append(" [revokeFinderPopup] ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(revokeList, 10));
        Iterator it = revokeList.iterator();
        while (it.hasNext()) {
            arrayList.add(((og5) it.next()).getString(0));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", sb6.toString(), null);
        Iterator it5 = revokeList.iterator();
        while (it5.hasNext()) {
            og5 og5Var = (og5) it5.next();
            ra raVarC = c(og5Var.getString(0));
            if (raVarC != null) {
                boolean zB1 = b1(raVarC);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[revokeFinderPopup] ret=" + zB1 + " revokeId=" + og5Var.getString(0) + " removeRedDot=" + raVarC, null);
                if (zB1) {
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    int i16 = raVarC.field_ctrInfo.f404135e;
                    String str = raVarC.field_tipsId;
                    if (str == null) {
                        str = "";
                    }
                    String string = og5Var.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    f3Var.sb(i16, str, string, 1);
                } else {
                    fk2.f3 f3Var2 = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    int i17 = raVarC.field_ctrInfo.f404135e;
                    String str2 = raVarC.field_tipsId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String string2 = og5Var.getString(0);
                    if (string2 == null) {
                        string2 = "";
                    }
                    f3Var2.sb(i17, str2, string2, 0);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManager", "[revokeFinderPopup] " + og5Var.getString(0) + " no found.", null);
                ConcurrentHashMap concurrentHashMap = this.E;
                String string3 = og5Var.getString(0);
                if (string3 == null) {
                    string3 = "";
                }
                concurrentHashMap.put(string3, og5Var);
                fk2.f3 f3Var3 = (fk2.f3) bv4.n0.c(fk2.f3.class);
                String string4 = og5Var.getString(0);
                if (string4 == null) {
                    string4 = "";
                }
                f3Var3.sb(0, "", string4, 0);
            }
        }
    }

    @Override // pp2.c9
    public boolean N0(hu2 wxMention) {
        kotlin.jvm.internal.o.g(wxMention, "wxMention");
        f1().l(wxMention);
        return true;
    }

    @Override // pp2.c9
    public oh5.l P(lk2 ctrlInfo) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        LinkedList linkedList = ctrlInfo.f404137g;
        if (linkedList == null) {
            return null;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(((kr2) it.next()).f403377i, "FinderEntrance")) {
                ra raVarR = pp2.c9.r(this, "FinderEntrance", j42.n0.b(ctrlInfo), false, false, 12, null);
                if (raVarR != null) {
                    return new oh5.l(raVarR, raVarR.P0("FinderEntrance"));
                }
                return null;
            }
        }
        return null;
    }

    @Override // pp2.c9
    public int P0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ra raVarI0 = I0("FinderEntrance");
        if ((raVarI0 != null ? raVarI0.P0("FinderEntrance") : null) == null) {
            return 0;
        }
        int integer = raVarI0.N.getInteger(13);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[getAliveTabType] cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms enterAction :" + integer, null);
        return integer;
    }

    @Override // pp2.z8
    public Set Q(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return R0(path, null);
    }

    @Override // pp2.c9
    public Set R(String path, int[] iArr, String username) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
        return pp2.c9.B(this, path, new p6(iArr), false, username, 4, null);
    }

    @Override // pp2.c9
    public Set R0(String path, int[] iArr) {
        kotlin.jvm.internal.o.g(path, "path");
        return R(path, iArr, k12.b.f285577e.m0());
    }

    @Override // pp2.c9
    public nk2 S(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        e6 e6Var = (e6) this.C.get(path);
        if (e6Var != null) {
            return e6Var.f99671a;
        }
        return null;
    }

    @Override // pp2.c9
    public int S0(String path) {
        int iE1;
        kotlin.jvm.internal.o.g(path, "path");
        ra raVarI0 = I0(path);
        if (raVarI0 == null) {
            return 0;
        }
        if (raVarI0.S0()) {
            synchronized (raVarI0) {
                iE1 = raVarI0.e1(path);
            }
        } else {
            iE1 = raVarI0.e1(path);
        }
        ra.y1(raVarI0, this.f99823f, false, 2, null);
        return iE1;
    }

    @Override // pp2.c9
    public void T(boolean z16) {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_ENABLE_SHOW_ENTRANCE_REDDOT_BOOLEAN_SYNC, Boolean.valueOf(z16));
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jc(1, z16 ? 1 : 2);
    }

    @Override // pp2.c9
    public pp2.z7 U() {
        return f1();
    }

    @Override // pp2.c9
    public String U0(String path) {
        String str;
        kotlin.jvm.internal.o.g(path, "path");
        e6 e6Var = (e6) this.C.get(path);
        return (e6Var == null || (str = e6Var.f99672b) == null) ? "" : str;
    }

    @Override // pp2.c9
    public void V(String path, String username) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
        s sVar = (s) ((oh5.n) this.f99834q).getValue();
        sVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new r(sVar, path, username));
    }

    @Override // pp2.c9
    public int V0() {
        return ((r4) this.f99697d).z();
    }

    @Override // pp2.f9
    public void W() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "onFinderHomeTaskBackground:", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_EXIT_FINDER_TL_LONG_SYNC, Long.valueOf(kc.c()));
    }

    @Override // pp2.c9
    public Set Y() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f99842y.entrySet().iterator();
        while (it.hasNext()) {
            hashSet.addAll((Collection) ((Map.Entry) it.next()).getValue());
        }
        return hashSet;
    }

    @Override // pp2.f9
    public void Z() {
    }

    @Override // pp2.z8
    public ra a(String path, String tipsUuid, boolean z16, boolean z17) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(tipsUuid, "tipsUuid");
        List list = (List) this.f99842y.get(path);
        Object obj = null;
        if (list != null) {
            synchronized (list) {
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    ra raVar = (ra) obj2;
                    boolean z18 = (raVar.I0(k12.b.f285577e.m0()) && kotlin.jvm.internal.o.b(raVar.field_tips_uuid, tipsUuid)) && f8.f99726a.a("getByTipsUuid", path);
                    if (z16) {
                        z18 = z18 && !((r4) this.f99697d).C(path, raVar);
                    }
                    if (z18) {
                        arrayList2.add(obj2);
                    }
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        List listC1 = c1("getByTipsUuid", arrayList, path, z16, z17);
        if (listC1 == null) {
            return null;
        }
        synchronized (listC1) {
            ListIterator listIterator = listC1.listIterator(listC1.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIterator.previous();
                if (((ra) objPrevious).P0(path) != null) {
                    obj = objPrevious;
                    break;
                }
            }
        }
        return (ra) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
    @Override // pp2.c9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a0(com.tencent.mm.plugin.finder.extension.reddot.ra r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.k7.a0(com.tencent.mm.plugin.finder.extension.reddot.ra):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.HashSet a1(com.tencent.mm.plugin.finder.extension.reddot.ra r44, java.lang.String r45, com.tencent.mm.plugin.finder.extension.reddot.f6 r46) {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.k7.a1(com.tencent.mm.plugin.finder.extension.reddot.ra, java.lang.String, com.tencent.mm.plugin.finder.extension.reddot.f6):java.util.HashSet");
    }

    @Override // pp2.c9
    public boolean b(String path, List ctrlTypeList) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(ctrlTypeList, "ctrlTypeList");
        List list = (List) this.f99842y.get(path);
        int i16 = -1;
        if (list != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (ctrlTypeList.contains(Integer.valueOf(((ra) it.next()).field_ctrInfo.f404135e))) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
            }
        }
        return i16 >= 0;
    }

    @Override // pp2.c9
    public kr2 b0(String path, String str) {
        kotlin.jvm.internal.o.g(path, "path");
        ra raVarR = pp2.c9.r(this, path, str, false, false, 12, null);
        if (raVarR != null) {
            return raVarR.P0(path);
        }
        return null;
    }

    public final boolean b1(ra raVar) {
        oh5.f0 f0Var;
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).aa() && !m2.a(Integer.valueOf(raVar.field_ctrInfo.f404135e))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[clearCtrlInfo] \u9752\u5c11\u5e74\u6a21\u5f0f\u4e14\u53ea\u770b\u5173\u6ce8\u7684\u6a21\u5f0f\u4e0b\u53eadelete\u5173\u6ce8\u7684\u7ea2\u70b9\u5c55\u793a", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "clearCtrlInfo removeRedDot=" + raVar.field_tips_uuid, null);
        Iterator it = raVar.Q0().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            List list = (List) this.f99842y.get(str);
            if (list != null) {
                ah0.v.F(list, new n6(raVar));
            }
            String str2 = raVar.field_username;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            boolean zS = s(str, null);
            ra raVarI0 = I0(str);
            if (raVarI0 != null) {
                kr2 kr2VarP0 = raVarI0.P0(str);
                if (kr2VarP0 != null) {
                    k9 k9Var = k9.f99846a;
                    k9Var.a("clearCtrlInfo_show", false, str, null, null, str3, zS);
                    k9.b(k9Var, "clearCtrlInfo_show", true, str, kr2VarP0, raVarI0, null, s(str, raVarI0), 32, null);
                } else {
                    k9.f99846a.a("clearCtrlInfo", false, str, null, null, str3, zS);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                k9.f99846a.a("clearCtrlInfo_null", false, str, null, null, str3, zS);
            }
        }
        if (!raVar.J0(this.f99823f, true)) {
            return false;
        }
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((FinderStreamTabPreloadCore) c1VarA).J3(raVar, false);
        return true;
    }

    @Override // pp2.z8
    public ra c(String str) {
        ConcurrentHashMap concurrentHashMap = this.f99843z;
        if (str == null) {
            str = "";
        }
        return (ra) concurrentHashMap.get(str);
    }

    @Override // pp2.c9
    public void c0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "onFinderInitSuccessfully...", null);
        w9 w9Var = this.f99824g;
        w9Var.c();
        w9Var.b();
        f1().m();
    }

    public final List c1(String str, List list, String str2, boolean z16, boolean z17) {
        ArrayList arrayList;
        if ((list == null || list.isEmpty()) || !z17 || !((r4) this.f99697d).m()) {
            return list;
        }
        HashMap mapD = d(k12.b.f285577e.m0(), z16 ? ph5.b0.c(str2) : null);
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((r4) this.f99697d).E(str, str2, (ra) obj, mapD)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    @Override // pp2.f9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.HashMap d(java.lang.String r13, java.util.List r14) {
        /*
            r12 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r13, r0)
            com.tencent.mm.plugin.finder.extension.reddot.m3 r0 = com.tencent.mm.plugin.finder.extension.reddot.r4.H
            java.util.List r0 = r0.e()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L12:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lae
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            java.util.concurrent.ConcurrentHashMap r4 = r12.f99842y
            java.lang.Object r4 = r4.get(r3)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L12
            monitor-enter(r4)
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lab
            r5.<init>()     // Catch: java.lang.Throwable -> Lab
            java.util.Iterator r6 = r4.iterator()     // Catch: java.lang.Throwable -> Lab
        L32:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> Lab
            r8 = 1
            r9 = 0
            if (r7 == 0) goto L70
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> Lab
            r10 = r7
            com.tencent.mm.plugin.finder.extension.reddot.ra r10 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r10     // Catch: java.lang.Throwable -> Lab
            boolean r11 = r10.I0(r13)     // Catch: java.lang.Throwable -> Lab
            if (r11 == 0) goto L69
            if (r14 == 0) goto L51
            boolean r11 = r14.contains(r3)     // Catch: java.lang.Throwable -> Lab
            if (r11 != r8) goto L51
            r11 = r8
            goto L52
        L51:
            r11 = r9
        L52:
            if (r11 != 0) goto L5e
            com.tencent.mm.plugin.finder.extension.reddot.da r11 = r12.f99697d     // Catch: java.lang.Throwable -> Lab
            com.tencent.mm.plugin.finder.extension.reddot.r4 r11 = (com.tencent.mm.plugin.finder.extension.reddot.r4) r11     // Catch: java.lang.Throwable -> Lab
            boolean r10 = r11.C(r3, r10)     // Catch: java.lang.Throwable -> Lab
            if (r10 != 0) goto L69
        L5e:
            com.tencent.mm.plugin.finder.extension.reddot.f8 r10 = com.tencent.mm.plugin.finder.extension.reddot.f8.f99726a     // Catch: java.lang.Throwable -> Lab
            java.lang.String r11 = "collectFindTabRedDot"
            boolean r10 = r10.a(r11, r3)     // Catch: java.lang.Throwable -> Lab
            if (r10 == 0) goto L69
            goto L6a
        L69:
            r8 = r9
        L6a:
            if (r8 == 0) goto L32
            r5.add(r7)     // Catch: java.lang.Throwable -> Lab
            goto L32
        L70:
            monitor-exit(r4)
            monitor-enter(r5)
            int r4 = r5.size()     // Catch: java.lang.Throwable -> La8
            java.util.ListIterator r4 = r5.listIterator(r4)     // Catch: java.lang.Throwable -> La8
        L7a:
            boolean r6 = r4.hasPrevious()     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L93
            java.lang.Object r6 = r4.previous()     // Catch: java.lang.Throwable -> La8
            r7 = r6
            com.tencent.mm.plugin.finder.extension.reddot.ra r7 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r7     // Catch: java.lang.Throwable -> La8
            wq4.kr2 r7 = r7.P0(r3)     // Catch: java.lang.Throwable -> La8
            if (r7 == 0) goto L8f
            r7 = r8
            goto L90
        L8f:
            r7 = r9
        L90:
            if (r7 == 0) goto L7a
            goto L94
        L93:
            r6 = r1
        L94:
            monitor-exit(r5)
            com.tencent.mm.plugin.finder.extension.reddot.ra r6 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r6
            if (r6 == 0) goto L12
            if (r2 != 0) goto La0
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
        La0:
            java.lang.Object r3 = r2.put(r3, r6)
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r3
            goto L12
        La8:
            r13 = move-exception
            monitor-exit(r5)
            throw r13
        Lab:
            r13 = move-exception
            monitor-exit(r4)
            throw r13
        Lae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.k7.d(java.lang.String, java.util.List):java.util.HashMap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d3  */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v67, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v88, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.lang.StringBuilder] */
    @Override // pp2.c9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Set d0(java.lang.String r40, wq4.dl2 r41, java.util.LinkedList r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.k7.d0(java.lang.String, wq4.dl2, java.util.LinkedList):java.util.Set");
    }

    public final h2 d1() {
        return (h2) ((oh5.n) this.f99832o).getValue();
    }

    @Override // pp2.c9
    public LinkedList e(int i16, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        HashMap mapE1 = e1(i16, x6.f100214d, username);
        LinkedList linkedList = new LinkedList();
        Iterator it = mapE1.entrySet().iterator();
        while (it.hasNext()) {
            linkedList.addAll((Collection) ((Map.Entry) it.next()).getValue());
        }
        return linkedList;
    }

    @Override // pp2.f9
    public pp2.a9 e0() {
        return null;
    }

    public final HashMap e1(int i16, di5.l filter, String username) {
        kotlin.jvm.internal.o.g(filter, "filter");
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "getCtrlInfoMap type:" + i16 + " username=" + username, null);
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f99842y.entrySet()) {
            String str = (String) entry.getKey();
            Iterable<ra> iterable = (Iterable) entry.getValue();
            synchronized (iterable) {
                for (ra raVar : iterable) {
                    if (raVar.L0(username) && (raVar.field_ctrInfo.f404135e == i16 || i16 == Integer.MIN_VALUE)) {
                        if (((Boolean) filter.invoke(raVar)).booleanValue()) {
                            LinkedList linkedList = (LinkedList) map.get(str);
                            if (linkedList == null) {
                                linkedList = new LinkedList();
                                map.put(str, linkedList);
                            }
                            linkedList.add(raVar);
                        }
                    }
                }
            }
        }
        return map;
    }

    @Override // pp2.z8
    public void f(String groupId) {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f99842y.entrySet().iterator();
        while (it.hasNext()) {
            Iterable<ra> iterable = (Iterable) ((Map.Entry) it.next()).getValue();
            synchronized (iterable) {
                for (ra raVar : iterable) {
                    if (kotlin.jvm.internal.o.b(raVar.field_ctrInfo.f404148u, groupId)) {
                        arrayList.add(raVar);
                    }
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            b1((ra) it5.next());
        }
    }

    @Override // pp2.c9
    public boolean f0() {
        return ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).aa();
    }

    public final b1 f1() {
        return (b1) ((oh5.n) this.f99825h).getValue();
    }

    @Override // pp2.z8
    public boolean g(int i16, String username, di5.l filter) {
        String str;
        HashSet hashSet;
        boolean z16;
        HashMap map;
        ra raVar;
        Object obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(filter, "filter");
        ra raVar2 = null;
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).aa() && !m2.a(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[clearCtrlInfo] \u9752\u5c11\u5e74\u6a21\u5f0f\u4e14\u53ea\u770b\u5173\u6ce8\u7684\u6a21\u5f0f\u4e0b\u53eaclear\u5173\u6ce8\u7684\u7ea2\u70b9\u5c55\u793a", null);
            return false;
        }
        HashMap mapE1 = e1(i16, filter, username);
        boolean z17 = true;
        if (!mapE1.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[clearCtrlInfo] type=" + i16 + " removeRedDot clearMap=" + mapE1, null);
        }
        HashSet hashSet2 = new HashSet();
        for (Map.Entry entry : mapE1.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) this.f99842y.get(str2);
            if (list != null) {
                ah0.v.F(list, new o6(entry));
            }
            for (ra raVar3 : (Iterable) entry.getValue()) {
                if (!hashSet2.contains(raVar3)) {
                    ht4.e0 e0Var = ra.Q;
                    raVar3.J0(this.f99823f, z17);
                    hashSet2.add(raVar3);
                }
            }
            boolean zS = s(str2, raVar2);
            ra raVarR = pp2.c9.r(this, str2, username, false, false, 12, null);
            if (raVarR != null) {
                kr2 kr2VarP0 = raVarR.P0(str2);
                if (kr2VarP0 != null ? z17 : false) {
                    k9 k9Var = k9.f99846a;
                    str = str2;
                    hashSet = hashSet2;
                    z16 = z17;
                    map = mapE1;
                    raVar = raVar2;
                    k9Var.a("clearCtrlInfo2_show", false, str, null, null, username, zS);
                    k9.b(k9Var, "clearCtrlInfo2_show", true, str, kr2VarP0, raVarR, null, s(str, raVarR), 32, null);
                } else {
                    str = str2;
                    hashSet = hashSet2;
                    z16 = z17;
                    map = mapE1;
                    raVar = raVar2;
                    k9.f99846a.a("clearCtrlInfo2", false, str, null, null, username, zS);
                }
                obj = oh5.f0.f319900a;
            } else {
                str = str2;
                hashSet = hashSet2;
                z16 = z17;
                map = mapE1;
                raVar = raVar2;
                obj = raVar2;
            }
            if (obj == null) {
                k9.f99846a.a("clearCtrlInfo2_null", false, str, null, null, username, zS);
            }
            hashSet2 = hashSet;
            mapE1 = map;
            raVar2 = raVar;
            z17 = z16;
        }
        return mapE1.isEmpty() ^ z17;
    }

    @Override // pp2.z8
    public void g0(ra ctrlInfo, String path, boolean z16, String str) {
        String str2;
        oh5.f0 f0Var;
        List list;
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        HashSet<String> hashSet = new HashSet();
        kr2 kr2VarP0 = ctrlInfo.P0(path);
        LinkedList linkedListC1 = ra.C1(ctrlInfo, path, z16, 0, str, 4, null);
        boolean z17 = true;
        if (ctrlInfo.v1(this.f99823f, true)) {
            hashSet.addAll(linkedListC1);
        }
        if (ctrlInfo.m1() && (list = (List) this.f99842y.get(path)) != null) {
            list.remove(ctrlInfo);
        }
        oh5.f0 f0Var2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[clearShowInfoAtCtrlInfo] path=" + path + " tipsId=" + ctrlInfo.field_tipsId + " removePathSet=" + hashSet + " , maybeRemoveShowInfo=" + j42.s0.b(kr2VarP0, 0), null);
        for (String str3 : hashSet) {
            boolean zS = s(str3, ctrlInfo);
            ra raVarI0 = I0(str3);
            if (raVarI0 != null) {
                kr2 kr2VarP02 = raVarI0.P0(str3);
                if (kr2VarP02 != null ? z17 : false) {
                    k9 k9Var = k9.f99846a;
                    str2 = str3;
                    f0Var = f0Var2;
                    k9.b(k9Var, "clearShowInfoAtCtrlInfo_show", false, str3, kr2VarP0, ctrlInfo, null, zS, 32, null);
                    k9.b(k9Var, "clearShowInfoAtCtrlInfo_show", true, str2, kr2VarP02, raVarI0, null, s(path, raVarI0), 32, null);
                } else {
                    str2 = str3;
                    f0Var = f0Var2;
                    k9.b(k9.f99846a, "clearShowInfoAtCtrlInfo", false, str2, kr2VarP0, ctrlInfo, null, zS, 32, null);
                }
                f0Var2 = oh5.f0.f319900a;
            } else {
                str2 = str3;
                f0Var = f0Var2;
            }
            if (f0Var2 == null) {
                k9.b(k9.f99846a, "clearShowInfoAtCtrlInfo_null", false, str2, kr2VarP0, ctrlInfo, null, zS, 32, null);
            }
            f0Var2 = f0Var;
            z17 = true;
        }
    }

    public final boolean g1() {
        return ((Boolean) ((oh5.n) this.f99835r).getValue()).booleanValue();
    }

    @Override // pp2.z8
    public boolean h(ra ctrlInfo, String path, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        boolean zU1 = ctrlInfo.u1(path, j16, z16);
        if (zU1) {
            ra.y1(ctrlInfo, this.f99823f, false, 2, null);
        }
        return zU1;
    }

    @Override // pp2.c9
    public boolean h0(int i16) {
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfoP0 = p0(i16);
        StringBuilder sb6 = new StringBuilder("[containsTabTipsExtInfo] tabType=");
        sb6.append(i16);
        sb6.append(" isContains=");
        sb6.append(finderTipsShowEntranceExtInfoP0.getInteger(2) != 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", sb6.toString(), null);
        return finderTipsShowEntranceExtInfoP0.getInteger(2) != 0;
    }

    public final void h1(String str, int i16, String str2) {
        boolean z16;
        boolean z17;
        boolean z18;
        List<ra> listO0 = pp2.z8.O0(this, "Discovery", str2, false, false, 12, null);
        synchronized (listO0) {
            z16 = false;
            z17 = false;
            z18 = false;
            for (ra raVar : listO0) {
                if (!raVar.G0(str)) {
                    z17 = true;
                } else if (raVar.field_ctrInfo.f404134d <= i16) {
                    z18 = true;
                }
            }
        }
        if (z17 && z18) {
            synchronized (listO0) {
                for (ra raVar2 : listO0) {
                    if (raVar2.G0(str)) {
                        pp2.z8.A0(this, raVar2, "Discovery", true, null, 8, null);
                    }
                }
            }
        } else {
            z16 = z18;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "handleClearDiscoveryRedDot isClear:" + z16 + ", hasOtherPath:" + z17 + ", ctrlInfoByPath:" + listO0 + ", path:" + str, null);
        if (z16) {
            o("Discovery", y6.f100247d, true, str2);
        }
    }

    @Override // pp2.c9
    public ra i(String path, String str, boolean z16, boolean z17) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(path, "path");
        List list = (List) this.f99842y.get(path);
        Object obj = null;
        if (list != null) {
            synchronized (list) {
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    ra raVar = (ra) obj2;
                    boolean z18 = raVar.I0(str) && f8.f99726a.a("ctrlInfoAtPath", path) && !raVar.h1(path, "ctrlInfoAtPath");
                    if (z16) {
                        z18 = z18 && !((r4) this.f99697d).C(path, raVar);
                    }
                    if (z18) {
                        arrayList2.add(obj2);
                    }
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        List listC1 = c1("ctrlInfoAtPath", arrayList, path, z16, z17);
        if (listC1 == null && ((Boolean) ((oh5.n) this.f99694a).getValue()).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "ctrlInfoAtPath " + path + " but reddot is null!", null);
        }
        if (listC1 == null) {
            return null;
        }
        synchronized (listC1) {
            ListIterator listIterator = listC1.listIterator(listC1.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIterator.previous();
                if (((ra) objPrevious).P0(path) != null) {
                    obj = objPrevious;
                    break;
                }
            }
        }
        return (ra) obj;
    }

    @Override // pp2.z8
    public HashMap i0(String path, String prefix, String suffix, String localConfig) {
        String str;
        Object objOpt;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        kotlin.jvm.internal.o.g(localConfig, "localConfig");
        HashMap map = new HashMap();
        ra raVarI0 = I0(path);
        if (raVarI0 == null) {
            return map;
        }
        kr2 kr2VarP0 = raVarI0.P0(path);
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = raVarI0.field_tipsShowEntranceExtInfo;
        JSONObject jSONObjectE0 = raVarI0.E0();
        String field_tipsId = raVarI0.field_tipsId;
        kotlin.jvm.internal.o.f(field_tipsId, "field_tipsId");
        map.put(prefix + "tipsid" + suffix, field_tipsId);
        map.put(prefix + "ctrltype" + suffix, Integer.valueOf(raVarI0.field_ctrType));
        String str2 = prefix + ConstantsKinda.INTENT_LITEAPP_PATH + suffix;
        if (kr2VarP0 == null || (str = kr2VarP0.f403377i) == null) {
            str = "";
        }
        map.put(str2, str);
        map.put(prefix + "feedid" + suffix, ah0.v.t(finderTipsShowEntranceExtInfo.getLong(0)));
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_reddot_ext_report_params, "", true);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strFa)) {
            localConfig = localConfig + strFa;
        }
        List<String> listB0 = wk5.n0.b0(localConfig, new String[]{";"}, false, 0, 6, null);
        if (!listB0.isEmpty()) {
            for (String str3 : listB0) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3) && (objOpt = jSONObjectE0.opt(str3)) != null) {
                    map.put(prefix + str3 + suffix, objOpt);
                }
            }
        }
        return map;
    }

    @Override // pp2.f9
    public void j() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "onAccountChange", null);
    }

    @Override // pp2.c9
    public pp2.g9 j0() {
        return this.f99824g;
    }

    public final void j1(String str, HashSet hashSet, String str2, ra raVar, kr2 kr2Var) {
        String str3;
        oh5.f0 f0Var;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            boolean zS = s(str4, raVar);
            ra raVarR = pp2.c9.r(this, str4, str2, false, false, 12, null);
            if (raVarR != null) {
                kr2 kr2VarP0 = raVarR.P0(str4);
                if (kr2VarP0 != null) {
                    k9 k9Var = k9.f99846a;
                    str3 = str4;
                    k9.b(k9Var, str + " disposeRedDotAtPath_show", false, str4, kr2Var, raVar, null, zS, 32, null);
                    k9.b(k9Var, str + " disposeRedDotAtPath_show", true, str3, kr2VarP0, raVarR, null, s(str3, raVarR), 32, null);
                } else {
                    str3 = str4;
                    k9.b(k9.f99846a, str + " disposeRedDotAtPath", false, str3, kr2Var, raVar, null, zS, 32, null);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                str3 = str4;
                f0Var = null;
            }
            if (f0Var == null) {
                k9.b(k9.f99846a, str + " disposeRedDotAtPath_null", false, str3, kr2Var, raVar, null, zS, 32, null);
            }
        }
    }

    @Override // pp2.c9
    public void k(RecyclerView swipeView, int i16) {
        kotlin.jvm.internal.o.g(swipeView, "swipeView");
        ((u9) ((oh5.n) this.f99831n).getValue()).a(swipeView, i16);
    }

    @Override // pp2.f9
    public void k0() {
        m42.g1 g1VarX0 = X0();
        if (g1VarX0 != null) {
            com.tencent.mm.app.x.INSTANCE.p((m42.r) ((oh5.n) g1VarX0.f302283d).getValue());
        }
        c3 c3Var = this.f99828k;
        if (c3Var != null) {
            com.tencent.mm.app.x.INSTANCE.p(c3Var);
        }
        x9 x9Var = this.f99827j;
        x9Var.f100219b.dead();
        x9Var.f100220c.dead();
    }

    public final HashSet k1(String str, String str2, di5.l lVar, boolean z16, String str3) {
        Object next;
        HashSet hashSet = new HashSet();
        hashSet.add(str2);
        List list = (List) this.f99842y.get(str2);
        if (list != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ra raVar = (ra) it.next();
                    Iterator it5 = this.B.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                        if (((Boolean) ((di5.l) next).invoke(raVar)).booleanValue()) {
                            break;
                        }
                    }
                    if (((di5.l) next) == null && ((Boolean) lVar.invoke(raVar)).booleanValue()) {
                        LinkedList linkedListC1 = ra.C1(raVar, str2, z16, 0, str3, 4, null);
                        if (linkedListC1.size() > 0 && raVar.v1(this.f99823f, true)) {
                            hashSet.addAll(linkedListC1);
                        }
                        if (raVar.m1()) {
                            it.remove();
                        }
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", str + " removeRedDotAtPath path=" + str2 + " removePathSet=" + hashSet + " hash=" + hashCode() + ' ' + j00.o.f275256a.b(), null);
        return hashSet;
    }

    @Override // pp2.c9
    public void l(int i16, int i17, int i18, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        f1().i(i16, i17, i18, username);
    }

    @Override // pp2.c9
    public boolean l0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        ra raVarI0 = I0(path);
        if (raVarI0 == null) {
            return false;
        }
        boolean zD0 = raVarI0.D0(path);
        ra.y1(raVarI0, this.f99823f, false, 2, null);
        return zD0;
    }

    @Override // pp2.c9
    public void m(qw0 entranceRedDot) {
        kotlin.jvm.internal.o.g(entranceRedDot, "entranceRedDot");
        lk2 lk2Var = (lk2) entranceRedDot.getCustom(0);
        if (lk2Var == null || j42.n0.c(lk2Var)) {
            return;
        }
        f1().k(lk2Var);
    }

    @Override // pp2.c9
    public void m0(String source, ra ctrlInfo) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        d1().c(source, ctrlInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009a A[PHI: r6
  0x009a: PHI (r6v14 java.lang.String) = (r6v3 java.lang.String), (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:25:0x0098, B:31:0x00a7, B:37:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011a  */
    @Override // pp2.f9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(int r28, boolean r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.k7.n(int, boolean):void");
    }

    @Override // pp2.f9
    public void n0() {
        this.f99836s = kc.c() - this.f99837t;
        d1().f99750b = false;
        if (this.f99839v && this.f99838u == 2 && this.f99836s <= ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderFastEnterTime", 0) * 1000) {
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_CURRENT_FAST_ENTER_LEVEL_INT_SYNC, 0) + 1;
            if (iR > 3) {
                iR = 3;
            }
            com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManager", "[exitFinder] current fastLevel=" + iR, null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_CURRENT_FAST_ENTER_LEVEL_INT_SYNC, Integer.valueOf(iR));
        } else if (this.f99836s > ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderFastEnterTime", 0) * 1000) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManager", "[exitFinder] revert fastLevel=0", null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_CURRENT_FAST_ENTER_LEVEL_INT_SYNC, 0);
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_EXIT_FINDER_TL_LONG_SYNC, Long.valueOf(kc.c()));
    }

    @Override // pp2.c9
    public Set o(String path, di5.l call, boolean z16, String username) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(username, "username");
        ra raVarI = i(path, username, false, false);
        kr2 kr2VarP0 = raVarI != null ? raVarI.P0(path) : null;
        StringBuilder sb6 = new StringBuilder("disposeRedDotAtPath_");
        sb6.append(raVarI != null ? raVarI.field_tips_uuid : null);
        HashSet hashSetK1 = k1(sb6.toString(), path, call, z16, username);
        j1("", hashSetK1, username, raVarI, kr2VarP0);
        return hashSetK1;
    }

    @Override // pp2.c9
    public nk2 o0(String path, String source) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(source, "source");
        e6 e6Var = (e6) this.C.remove(path);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[clearEnterTabTipsExtInfo] path=" + path + " result=" + e6Var + " source=" + source, null);
        if (e6Var != null) {
            return e6Var.f99671a;
        }
        return null;
    }

    @Override // pp2.c9
    public oh5.l p(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return ((g3) ((oh5.n) this.f99829l).getValue()).c(path);
    }

    @Override // pp2.c9
    public FinderTipsShowEntranceExtInfo p0(int i16) {
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfoZ = z(l9.a(i16));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[getTabTipsExtInfo] tabType=" + i16 + " extInfo{tab_type=" + finderTipsShowEntranceExtInfoZ.getInteger(2) + " object_id=" + ah0.v.t(finderTipsShowEntranceExtInfoZ.getLong(0)) + '}', null);
        return finderTipsShowEntranceExtInfoZ;
    }

    @Override // pp2.f9
    public void prepare() {
        String str;
        long j16;
        boolean z16;
        Object objM311constructorimpl;
        boolean z17;
        boolean z18;
        Integer numValueOf;
        int i16;
        long j17;
        Iterator it;
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotManager", "[prepare] not main process!", null);
            return;
        }
        m42.g1 g1VarX0 = X0();
        if (g1VarX0 != null) {
            g1VarX0.k().post(new m42.x0(g1VarX0));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((r4) this.f99697d).L("Finder.RedDotManager");
        pp2.v8 v8Var = this.f99823f;
        LinkedList<ra> linkedListA = v8Var.a();
        int size = linkedListA.size();
        p2.f99977a.a("Finder.RedDotManager", v8Var, linkedListA, false);
        dl2.h0 storage = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ge();
        kotlin.jvm.internal.o.g(storage, "storage");
        int size2 = linkedListA.size();
        if (size2 > 100) {
            FinderExceptionDetectStruct finderExceptionDetectStruct = new FinderExceptionDetectStruct();
            finderExceptionDetectStruct.f53885d = finderExceptionDetectStruct.b("InnerVersion", "1", true);
            str = "Finder.RedDotManager";
            finderExceptionDetectStruct.f53886e = 10001L;
            finderExceptionDetectStruct.f53887f = finderExceptionDetectStruct.b("exceptionValue", String.valueOf(size2), true);
            finderExceptionDetectStruct.k();
        } else {
            str = "Finder.RedDotManager";
        }
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_DELETE_DUP_VERSION_INT_SYNC, 0);
        boolean z19 = iR < 6;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotDuplicateChecker", "[check] storage=" + dl2.h0.class.getCanonicalName() + '(' + storage.hashCode() + ") size=" + linkedListA.size() + " isNeedUpdate=" + z19 + " old=" + iR + " new=6", null);
        if (z19) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SparseArray sparseArray = new SparseArray();
            LinkedList linkedListG = storage.g("FinderRedDotInfo");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotDuplicateChecker", "oldTableList=" + linkedListG.size(), null);
            linkedListA.addAll(linkedListG);
            Iterator it5 = linkedListA.iterator();
            while (it5.hasNext()) {
                ra raVar = (ra) it5.next();
                int i17 = raVar.field_ctrInfo.f404135e;
                ra raVar2 = (ra) sparseArray.get(i17);
                if (raVar2 == null) {
                    sparseArray.put(i17, raVar);
                    j17 = jCurrentTimeMillis;
                    it = it5;
                } else {
                    j17 = jCurrentTimeMillis;
                    it = it5;
                    if (raVar.field_time > raVar2.field_time && !raVar.m1()) {
                        sparseArray.put(i17, raVar);
                    }
                }
                it5 = it;
                jCurrentTimeMillis = j17;
            }
            j16 = jCurrentTimeMillis;
            linkedListA.clear();
            int size3 = sparseArray.size();
            for (int i18 = 0; i18 < size3; i18++) {
                ra raVar3 = (ra) sparseArray.get(sparseArray.keyAt(i18));
                if (raVar3 != null) {
                    LinkedList linkedList = raVar3.field_ctrInfo.f404137g;
                    if (linkedList != null) {
                        if (linkedList.isEmpty()) {
                            i16 = 0;
                        } else {
                            Iterator it6 = linkedList.iterator();
                            i16 = 0;
                            while (it6.hasNext()) {
                                if ((((kr2) it6.next()).f403376h == 2) && (i16 = i16 + 1) < 0) {
                                    ph5.c0.o();
                                    throw null;
                                }
                            }
                        }
                        numValueOf = Integer.valueOf(i16);
                    } else {
                        numValueOf = null;
                    }
                    LinkedList linkedList2 = raVar3.field_ctrInfo.f404137g;
                    if (kotlin.jvm.internal.o.b(numValueOf, linkedList2 != null ? Integer.valueOf(linkedList2.size()) : null)) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotDuplicateChecker", "throw this invalid CtrlInfo " + raVar3, null);
                    } else {
                        raVar3.v1(storage, false);
                        linkedListA.add(raVar3);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotDuplicateChecker", "insert " + raVar3, null);
                    }
                }
            }
            boolean zE = storage.e("FinderRedDotInfo");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_DELETE_DUP_VERSION_INT_SYNC, 6);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotDuplicateChecker", "[check] COST=" + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms dropOldTable=" + zE + " newVersion=6", null);
            z16 = true;
        } else {
            j16 = jCurrentTimeMillis;
            z16 = false;
        }
        int size4 = linkedListA.size();
        e1.f99664a.a(linkedListA);
        String str2 = str;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "loadCtrlInfo checkRet=" + z16 + " beforeCheckCount=" + size + " afterCheckCount=" + size4, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            for (ra raVar4 : linkedListA) {
                if (raVar4.m1()) {
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "[prepare] showInfo is empty! " + raVar4, null);
                    raVar4.J0(v8Var, false);
                } else if (raVar4.g1()) {
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "[prepare] isExpired! " + raVar4, null);
                    raVar4.J0(v8Var, false);
                } else {
                    lk2 field_ctrInfo = raVar4.field_ctrInfo;
                    kotlin.jvm.internal.o.f(field_ctrInfo, "field_ctrInfo");
                    raVar4.y0(field_ctrInfo);
                    for (String str3 : raVar4.Z0("prepare")) {
                        k1("disposeExposeExpiredPath_" + str3, str3, e7.f99673d, true, k12.b.f285577e.m0());
                    }
                    if (!raVar4.K.isEmpty()) {
                        a1(raVar4, "prepare", f6.f99722d);
                        ((u9) ((oh5.n) this.f99831n).getValue()).b(raVar4);
                    }
                }
            }
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            z17 = false;
            com.tencent.mm.sdk.platformtools.m2.n(str2, thM314exceptionOrNullimpl, "", new Object[0]);
        } else {
            z17 = false;
        }
        w1 w1Var = this.f99826i;
        w1Var.getClass();
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        rg0.j1.b().c();
        jc3.i.ma().f279130h.f143566a.put("FinderNewTipsTransform", w1Var);
        w9 w9Var = this.f99824g;
        w9Var.e();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "initPostRecordTemplateRedDotListener >> addListener", null);
        w9Var.f100192a.L0().add(new v9());
        pp2.z8.y(this, 1005, null, null, 6, null);
        c3 c3Var = new c3(this);
        c3Var.f99626f.alive();
        ah0.v.V(new b3(c3Var));
        c3.a(c3Var, "setup", null, 0L, 6, null);
        com.tencent.mm.app.x.INSTANCE.a(c3Var);
        this.f99828k = c3Var;
        x9 x9Var = this.f99827j;
        x9Var.f100219b.alive();
        x9Var.f100220c.alive();
        f1().n();
        ((t) ((oh5.n) this.f99696c).getValue()).a();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().L0().add(new n2());
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[prepare] " + (System.currentTimeMillis() - j16) + "ms hashCode=" + hashCode(), null);
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z18 = true;
        } else {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z18 = z17;
        }
        if (z18 || vs4.c.a()) {
            z17 = true;
        } else {
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            ConcurrentHashMap concurrentHashMap = this.f99842y;
            kotlin.jvm.internal.o.g(concurrentHashMap, "<this>");
            StringBuilder sb6 = new StringBuilder();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String str6 = (String) entry.getKey();
                List list = (List) entry.getValue();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str6);
                sb7.append(':');
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it7 = list.iterator();
                while (it7.hasNext()) {
                    arrayList.add(((ra) it7.next()).field_tips_uuid);
                }
                sb7.append(arrayList);
                sb7.append('\n');
                sb6.append(sb7.toString());
            }
            com.tencent.mm.sdk.platformtools.m2.j("[prepare] all ctrInfo:", sb6.toString(), null);
        }
    }

    @Override // pp2.f9
    public void q(pk2 pk2Var) {
        ((r4) this.f99697d).P(pk2Var);
    }

    @Override // pp2.f9
    public void q0() {
        ((r4) this.f99697d).d();
    }

    @Override // pp2.z8
    public qk2 r0(int i16) {
        return ((r4) this.f99697d).u(i16);
    }

    @Override // pp2.z8
    public boolean s(String str, ra raVar) {
        return ((r4) this.f99697d).C(str, raVar);
    }

    @Override // pp2.c9
    public ra s0() {
        return this.f99841x;
    }

    @Override // pp2.f9
    public void t(i2 actionType) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        m42.g1 g1VarX0 = X0();
        if (g1VarX0 != null) {
            g1VarX0.b(false, actionType, null);
        }
        ((r4) this.f99697d).j(actionType);
    }

    @Override // pp2.c9
    public void t0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "updateFindMoreFriendUI", null);
        ((to2.h) d05.u.f207372a.e(dz0.w6.class).a(to2.h.class)).B3();
    }

    @Override // pp2.f9
    public void u(i2 actionType, com.tencent.mm.ui.base.preference.h0 h0Var) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        m42.g1 g1VarX0 = X0();
        if (g1VarX0 != null) {
            g1VarX0.b(true, actionType, h0Var);
        }
        if (((r4) this.f99697d).f100032i) {
            this.f99697d = new r4(this, ((dz0.w6) bv4.n0.c(dz0.w6.class)).je());
        }
        ((r4) this.f99697d).i(actionType, h0Var);
        ((u) ((oh5.n) this.f99833p).getValue()).a();
    }

    @Override // pp2.z8
    public List v0(String path, String finderUserName, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.f99842y.entrySet()) {
            synchronized (entry.getValue()) {
                for (ra raVar : (List) entry.getValue()) {
                    if (raVar.L0(finderUserName) && raVar.P0(path) != null && f8.f99726a.a("getCtrlInfoByPath", path)) {
                        if (z16 ? !((r4) this.f99697d).C(path, raVar) : true) {
                            hashSet.add(raVar);
                        }
                    }
                }
            }
        }
        if ((!hashSet.isEmpty()) && z17 && ((r4) this.f99697d).m()) {
            HashMap mapV = pp2.f9.v(this, finderUserName, null, 2, null);
            Iterator it = hashSet.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                if (((r4) this.f99697d).E("getCtrlInfoByPath", path, (ra) next, mapV)) {
                    it.remove();
                }
            }
        }
        return ph5.n0.Q0(hashSet);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.f2, pp2.f9
    public void w(com.tencent.mm.ui.base.preference.r screen, Preference pref, com.tencent.mm.ui.base.preference.n0 source) {
        kotlin.jvm.internal.o.g(screen, "screen");
        kotlin.jvm.internal.o.g(pref, "pref");
        kotlin.jvm.internal.o.g(source, "source");
        super.w(screen, pref, source);
        ((r4) this.f99697d).G(screen, pref, source);
    }

    @Override // pp2.c9
    public JSONObject w0(lk2 ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        return j42.n0.a(ctrInfo);
    }

    @Override // pp2.c9
    public void x(nc2 finderNotice) {
        kotlin.jvm.internal.o.g(finderNotice, "finderNotice");
        pp2.z8.u0(this, (lk2) finderNotice.getCustom(1), "notifyNotice", null, true, null, 20, null);
    }

    @Override // pp2.c9
    public void x0(boolean z16) {
        if (!z16) {
            o42.g.f316463a.b("Finder.RedDotManager", "#setEnableShowFinderLiveEntranceRedDot");
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ENABLE_SHOW_ENTRANCE_REDDOT_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }

    @Override // pp2.c9
    public void y0(boolean z16, String path, pp2.h9 dslRenderInfo) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(dslRenderInfo, "dslRenderInfo");
        ((g3) ((oh5.n) this.f99829l).getValue()).b(z16, path, dslRenderInfo);
    }

    @Override // pp2.c9
    public FinderTipsShowEntranceExtInfo z(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        ra raVarI0 = I0(path);
        return raVarI0 != null ? raVarI0.c1() : new FinderTipsShowEntranceExtInfo();
    }

    @Override // pp2.c9
    public boolean z0() {
        ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).getClass();
        return (nt0.w1.i() & 8192) != 8192;
    }
}
