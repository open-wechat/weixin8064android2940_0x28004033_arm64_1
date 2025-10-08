package com.tencent.mm.plugin.finder.extension.reddot;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.RedDotExposureEventEvent;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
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
public final class h9 extends f2 {
    public final CopyOnWriteArraySet A;
    public final List B;
    public final ConcurrentHashMap C;

    /* renamed from: f */
    public final pp2.v8 f99761f;

    /* renamed from: g */
    public final w9 f99762g;

    /* renamed from: h */
    public final oh5.g f99763h;

    /* renamed from: i */
    public final w1 f99764i;

    /* renamed from: j */
    public final x9 f99765j;

    /* renamed from: k */
    public c3 f99766k;

    /* renamed from: l */
    public final oh5.g f99767l;

    /* renamed from: m */
    public final oh5.g f99768m;

    /* renamed from: n */
    public final oh5.g f99769n;

    /* renamed from: o */
    public final oh5.g f99770o;

    /* renamed from: p */
    public final oh5.g f99771p;

    /* renamed from: q */
    public final oh5.g f99772q;

    /* renamed from: r */
    public final oh5.g f99773r;

    /* renamed from: s */
    public final oh5.g f99774s;

    /* renamed from: t */
    public final oh5.g f99775t;

    /* renamed from: u */
    public long f99776u;

    /* renamed from: v */
    public long f99777v;

    /* renamed from: w */
    public int f99778w;

    /* renamed from: x */
    public boolean f99779x;

    /* renamed from: y */
    public int f99780y;

    /* renamed from: z */
    public ra f99781z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(pp2.v8 storage) {
        super(storage);
        kotlin.jvm.internal.o.g(storage, "storage");
        this.f99761f = storage;
        this.f99762g = new w9(this);
        this.f99763h = oh5.h.a(new z8(this));
        this.f99764i = new w1(this);
        this.f99765j = new x9();
        this.f99767l = oh5.h.a(u8.f100162d);
        this.f99768m = oh5.h.a(new f9(this));
        this.f99769n = oh5.h.a(new i8(this));
        this.f99770o = oh5.h.a(new y8(this));
        this.f99771p = oh5.h.a(new v8(this));
        this.f99772q = oh5.h.a(c9.f99639d);
        this.f99773r = oh5.h.a(b9.f99618d);
        this.f99774s = oh5.h.a(new m8(this));
        this.f99775t = oh5.h.a(a9.f99593d);
        this.A = new CopyOnWriteArraySet();
        this.B = ph5.c0.i(p8.f99988d, q8.f100002d);
        this.C = new ConcurrentHashMap();
    }

    public static boolean i1(h9 h9Var, lk2 lk2Var, String str, boolean z16, boolean z17, int i16, Object obj) {
        Object next;
        boolean z18 = (i16 & 4) != 0 ? true : z16;
        boolean z19 = (i16 & 8) != 0 ? false : z17;
        h9Var.getClass();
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
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb6.toString(), null);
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
        return ((d3) ((oh5.n) this.f99768m).getValue()).a(source);
    }

    @Override // pp2.z8
    public ra C0(lk2 lk2Var, String source, HashSet changePathSet, boolean z16, oh5.l lVar) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(changePathSet, "changePathSet");
        if (Y0()) {
            return a1(source, lk2Var);
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotManagerV1", "[addNewRedDotCtrlInfo] source=" + source + ", " + j42.n0.e(lk2Var) + ",but accountNotReady", null);
        return null;
    }

    @Override // pp2.c9
    public Set D(String path, String username) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
        return pp2.c9.B(this, path, o8.f99968d, false, username, 4, null);
    }

    @Override // pp2.z8
    public void D0(lk2 local, String source) throws JSONException {
        kotlin.jvm.internal.o.g(local, "local");
        kotlin.jvm.internal.o.g(source, "source");
        a1(source, local);
    }

    @Override // pp2.c9
    public void E(String path, String tipsUuid, ra ctrlInfo) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(tipsUuid, "tipsUuid");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        ((g3) ((oh5.n) this.f99767l).getValue()).a(path, tipsUuid, ctrlInfo);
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
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb6.toString(), null);
            if (!j42.n0.c(lk2Var2) && jC < yaVar.l()) {
                j42.n0.f(lk2Var2, false, 1, null);
                LinkedList linkedList = lk2Var2.f404137g;
                if (linkedList != null) {
                    ah0.v.c0(linkedList, d9.f99661d);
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
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb6.toString(), null);
        ah0.v.N("Finder.RedDotManagerV1", new g9(revoke, this));
    }

    @Override // pp2.c9
    public int I() {
        return this.f99780y;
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
        Map mapX = e1().x();
        for (String str : ph5.n0.Q0(mapX.keySet())) {
            List list = (List) mapX.get(str);
            kr2 kr2VarP0 = null;
            if (list != null) {
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((ra) objPrevious).P0(str) != null) {
                            break;
                        }
                    } else {
                        objPrevious = null;
                        break;
                    }
                }
                raVar = (ra) objPrevious;
            } else {
                raVar = null;
            }
            k9.b(k9.f99846a, "resetNotifyAllPathWithCrlInfo", false, str, raVar != null ? raVar.P0(str) : null, raVar, null, s(str, raVar), 32, null);
            fk2.q2 q2Var = fk2.q2.f230565a;
            if (raVar != null) {
                kr2VarP0 = raVar.P0(str);
            }
            fk2.q2.l(q2Var, raVar, kr2VarP0, 11, null, 0L, 24, null);
        }
    }

    @Override // pp2.c9
    public void J0(o61 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ((d3) ((oh5.n) this.f99768m).getValue()).b(resp);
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
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[exitFinderBefore] isSourceFromShareToTimeline=" + z16 + " needClearRedDotWhenEnter=" + g1() + ", tabType=" + iE3, null);
    }

    @Override // pp2.c9
    public List L(String source, String path, di5.l filter) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(filter, "filter");
        LinkedList linkedList = new LinkedList();
        List listO = e1().o(path, k12.b.f285577e.m0(), false, false);
        synchronized (listO) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listO) {
                if (((Boolean) filter.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ra raVar = (ra) it.next();
                M(raVar.field_ctrInfo, source);
                boolean zB1 = b1(raVar);
                if (zB1) {
                    linkedList.add(raVar);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", source + " [revokeRedDot] " + raVar + ",ret=" + zB1, null);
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
            g8 g8Var = (g8) concurrentHashMap.get(strA);
            if (g8Var != null) {
                if (!(kotlin.jvm.internal.o.b(g8Var.f99741b, lk2Var.f404138h) || kotlin.jvm.internal.o.b(source, "notifyTabTip"))) {
                    g8Var = null;
                }
                if (g8Var != null) {
                    concurrentHashMap.remove(strA);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[clearEnterTabTipsExtInfo] PATH=" + strA + " tips_id=" + lk2Var.f404138h + " source=" + source, null);
                }
            }
        }
    }

    @Override // pp2.f9
    public void M0(RedDotExposureEventEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((r4) this.f99697d).J(event);
        g3 g3Var = (g3) ((oh5.n) this.f99767l).getValue();
        synchronized (g3Var) {
            g3Var.e(event);
        }
    }

    @Override // pp2.c9
    public void N(String source, LinkedList revokeList) throws Throwable {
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
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb6.toString(), null);
        Iterator it5 = revokeList.iterator();
        while (it5.hasNext()) {
            og5 og5Var = (og5) it5.next();
            ra raVarC = c(og5Var.getString(0));
            if (raVarC != null) {
                boolean zB1 = b1(raVarC);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[revokeFinderPopup] ret=" + zB1 + " revokeId=" + og5Var.getString(0) + " removeRedDot=" + raVarC, null);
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
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManagerV1", "[revokeFinderPopup] " + og5Var.getString(0) + " no found.", null);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((oh5.n) this.f99773r).getValue();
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
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[getAliveTabType] cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms enterAction :" + integer, null);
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
        return pp2.c9.B(this, path, new n8(iArr), false, username, 4, null);
    }

    @Override // pp2.c9
    public Set R0(String path, int[] iArr) {
        kotlin.jvm.internal.o.g(path, "path");
        return R(path, iArr, k12.b.f285577e.m0());
    }

    @Override // pp2.c9
    public nk2 S(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        g8 g8Var = (g8) this.C.get(path);
        if (g8Var != null) {
            return g8Var.f99740a;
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
        e1().r(raVarI0);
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
        g8 g8Var = (g8) this.C.get(path);
        return (g8Var == null || (str = g8Var.f99741b) == null) ? "" : str;
    }

    @Override // pp2.c9
    public void V(String path, String username) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
        s sVar = (s) ((oh5.n) this.f99771p).getValue();
        sVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new r(sVar, path, username));
    }

    @Override // pp2.c9
    public int V0() {
        return ((r4) this.f99697d).z();
    }

    @Override // pp2.f9
    public void W() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "onFinderHomeTaskBackground:", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_EXIT_FINDER_TL_LONG_SYNC, Long.valueOf(kc.c()));
    }

    @Override // pp2.c9
    public Set Y() {
        return e1().u();
    }

    @Override // pp2.f9
    public void Z() {
    }

    @Override // pp2.z8
    public ra a(String path, String tipsUuid, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(tipsUuid, "tipsUuid");
        return e1().a(path, tipsUuid, z16, z17);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0109  */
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.h9.a0(com.tencent.mm.plugin.finder.extension.reddot.ra):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.extension.reddot.ra a1(java.lang.String r29, wq4.lk2 r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1019
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.h9.a1(java.lang.String, wq4.lk2):com.tencent.mm.plugin.finder.extension.reddot.ra");
    }

    @Override // pp2.c9
    public boolean b(String path, List ctrlTypeList) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(ctrlTypeList, "ctrlTypeList");
        return e1().b(path, ctrlTypeList);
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

    public final boolean b1(ra ctrInfo) throws Throwable {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).aa() && !m2.a(Integer.valueOf(ctrInfo.field_ctrInfo.f404135e))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[clearCtrlInfo] \u9752\u5c11\u5e74\u6a21\u5f0f\u4e14\u53ea\u770b\u5173\u6ce8\u7684\u6a21\u5f0f\u4e0b\u53eadelete\u5173\u6ce8\u7684\u7ea2\u70b9\u5c55\u793a", null);
            return false;
        }
        HashSet hashSetS = e1().s(ctrInfo);
        String str = ctrInfo.field_username;
        if (str == null) {
            str = "";
        }
        l1("clearCtrlInfo", hashSetS, str, null, null);
        String str2 = ctrInfo.field_ctrInfo.f404138h;
        boolean z16 = !(str2 == null || str2.length() == 0);
        if (z16) {
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((FinderStreamTabPreloadCore) c1VarA).J3(ctrInfo, false);
        }
        return z16;
    }

    @Override // pp2.z8
    public ra c(String str) {
        return e1().c(str);
    }

    @Override // pp2.c9
    public void c0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "onFinderInitSuccessfully...", null);
        w9 w9Var = this.f99762g;
        w9Var.c();
        w9Var.b();
        f1().m();
    }

    public final List c1(String tag, List list, String checkPath, boolean z16, boolean z17) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(checkPath, "checkPath");
        if ((list == null || list.isEmpty()) || !z17 || !((r4) this.f99697d).m()) {
            return list;
        }
        HashMap mapD = d(k12.b.f285577e.m0(), z16 ? ph5.b0.c(checkPath) : null);
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((r4) this.f99697d).E(tag, checkPath, (ra) obj, mapD)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // pp2.f9
    public HashMap d(String username, List list) {
        kotlin.jvm.internal.o.g(username, "username");
        return e1().d(username, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x03dd  */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25, types: [java.lang.Object] */
    @Override // pp2.c9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Set d0(java.lang.String r27, wq4.dl2 r28, java.util.LinkedList r29) {
        /*
            Method dump skipped, instructions count: 1015
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.h9.d0(java.lang.String, wq4.dl2, java.util.LinkedList):java.util.Set");
    }

    public final h2 d1() {
        return (h2) ((oh5.n) this.f99769n).getValue();
    }

    @Override // pp2.c9
    public LinkedList e(int i16, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return e1().e(i16, username);
    }

    @Override // pp2.f9
    public pp2.a9 e0() {
        ea eaVarE1 = e1();
        if (eaVarE1 instanceof r7) {
            return (r7) eaVarE1;
        }
        return null;
    }

    public final ea e1() {
        return (ea) ((oh5.n) this.f99774s).getValue();
    }

    @Override // pp2.z8
    public void f(String groupId) {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        e1().f(groupId);
    }

    @Override // pp2.c9
    public boolean f0() {
        return ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).aa();
    }

    public final b1 f1() {
        return (b1) ((oh5.n) this.f99763h).getValue();
    }

    @Override // pp2.z8
    public boolean g(int i16, String username, di5.l filter) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(filter, "filter");
        l1("clearCtrlInfo", e1().g(i16, username, filter), username, null, null);
        return !r8.isEmpty();
    }

    @Override // pp2.z8
    public void g0(ra info, String path, boolean z16, String str) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(path, "path");
        HashSet hashSet = new HashSet();
        kr2 kr2VarP0 = info.P0(path);
        hashSet.addAll(e1().n("clearShowInfoAtCtrlInfo", info, path, z16, str == null ? "" : str, r8.f100073d));
        e1().t(path, info);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[clearShowInfoAtCtrlInfo] path=" + path + " tipsId=" + info.field_tipsId + " removePathSet=" + hashSet + " , maybeRemoveShowInfo=" + j42.s0.b(kr2VarP0, 0), null);
        String field_username = info.field_username;
        kotlin.jvm.internal.o.f(field_username, "field_username");
        l1("clearShowInfoAtCtrlInfo", hashSet, field_username, info, kr2VarP0);
    }

    public final boolean g1() {
        return ((Boolean) ((oh5.n) this.f99775t).getValue()).booleanValue();
    }

    @Override // pp2.z8
    public boolean h(ra ctrlInfo, String path, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        return e1().h(ctrlInfo, path, j16, z16);
    }

    @Override // pp2.c9
    public boolean h0(int i16) {
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfoP0 = p0(i16);
        StringBuilder sb6 = new StringBuilder("[containsTabTipsExtInfo] tabType=");
        sb6.append(i16);
        sb6.append(" isContains=");
        sb6.append(finderTipsShowEntranceExtInfoP0.getInteger(2) != 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb6.toString(), null);
        return finderTipsShowEntranceExtInfoP0.getInteger(2) != 0;
    }

    public final void h1(String str, int i16, String str2) {
        boolean z16;
        boolean z17;
        boolean z18;
        List<ra> listO = e1().o("Discovery", str2, true, true);
        synchronized (listO) {
            z16 = false;
            z17 = false;
            z18 = false;
            for (ra raVar : listO) {
                if (!raVar.G0(str)) {
                    z17 = true;
                } else if (raVar.field_ctrInfo.f404134d <= i16) {
                    z18 = true;
                }
            }
        }
        if (z17 && z18) {
            synchronized (listO) {
                for (ra raVar2 : listO) {
                    if (raVar2.G0(str)) {
                        pp2.z8.A0(this, raVar2, "Discovery", true, null, 8, null);
                    }
                }
            }
        } else {
            z16 = z18;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "handleClearDiscoveryRedDot isClear:" + z16 + ", hasOtherPath:" + z17 + ", ctrlInfoByPath:" + listO + ", path:" + str, null);
        if (z16) {
            o("Discovery", w8.f100191d, true, str2);
        }
    }

    @Override // pp2.c9
    public ra i(String path, String str, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        return e1().i(path, str, z16, z17);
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
        e1().j();
    }

    @Override // pp2.c9
    public pp2.g9 j0() {
        return this.f99762g;
    }

    public final void j1(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        for (oh5.l lVar : e1().l(source, new x8(this, source))) {
            ra raVar = (ra) lVar.f319907d;
            Set set = (Set) lVar.f319908e;
            lk2 field_ctrInfo = raVar.field_ctrInfo;
            kotlin.jvm.internal.o.f(field_ctrInfo, "field_ctrInfo");
            k1(j42.n0.b(field_ctrInfo), source, set);
            e1().w(raVar);
        }
    }

    @Override // pp2.c9
    public void k(RecyclerView swipeView, int i16) {
        kotlin.jvm.internal.o.g(swipeView, "swipeView");
        e1().k(swipeView, i16);
    }

    @Override // pp2.f9
    public void k0() {
        m42.g1 g1VarX0 = X0();
        if (g1VarX0 != null) {
            com.tencent.mm.app.x.INSTANCE.p((m42.r) ((oh5.n) g1VarX0.f302283d).getValue());
        }
        c3 c3Var = this.f99766k;
        if (c3Var != null) {
            com.tencent.mm.app.x.INSTANCE.p(c3Var);
        }
        x9 x9Var = this.f99765j;
        x9Var.f100219b.dead();
        x9Var.f100220c.dead();
    }

    public final void k1(String str, String str2, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            ra raVarR = str.length() == 0 ? pp2.c9.r(this, str3, k12.b.f285577e.m0(), false, false, 12, null) : pp2.c9.r(this, str3, str, false, false, 12, null);
            kr2 kr2VarP0 = raVarR != null ? raVarR.P0(str3) : null;
            StringBuilder sb6 = new StringBuilder("[notifyRedDotAdd] source=");
            sb6.append(str2);
            sb6.append(' ');
            sb6.append(raVarR != null ? raVarR.field_tipsId : null);
            sb6.append(" ,path:");
            sb6.append(kr2VarP0 != null ? kr2VarP0.f403377i : null);
            sb6.append('(');
            sb6.append(str3);
            sb6.append(") businessType=");
            sb6.append(raVarR != null ? Integer.valueOf(raVarR.field_businessType) : null);
            sb6.append(" count:");
            sb6.append(kr2VarP0 != null ? Integer.valueOf(kr2VarP0.f403373e) : null);
            sb6.append(" clearType:");
            sb6.append(kr2VarP0 != null ? Integer.valueOf(kr2VarP0.f403376h) : null);
            sb6.append(" parent:");
            sb6.append(kr2VarP0 != null ? kr2VarP0.f403378m : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb6.toString(), null);
            if (raVarR != null && kr2VarP0 != null) {
                k9.b(k9.f99846a, "buildPathWithCtrInfo", true, str3, kr2VarP0, raVarR, null, s(str3, raVarR), 32, null);
            }
        }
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
        e1().r(raVarI0);
        return zD0;
    }

    public final void l1(String str, HashSet hashSet, String str2, ra raVar, kr2 kr2Var) {
        String str3;
        ra raVar2;
        oh5.f0 f0Var;
        lk2 lk2Var;
        String str4;
        lk2 lk2Var2;
        String str5;
        String str6;
        String str7;
        lk2 lk2Var3;
        ra raVar3 = raVar;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str8 = (String) it.next();
            boolean zS = s(str8, raVar3);
            ra raVarR = pp2.c9.r(this, str8, str2, false, false, 12, null);
            if (raVarR != null) {
                kr2 kr2VarP0 = raVarR.P0(str8);
                if (kr2VarP0 != null) {
                    k9 k9Var = k9.f99846a;
                    String str9 = str + " disposeRedDotAtPath_show";
                    if (raVar3 == null || (lk2Var3 = raVar3.field_ctrInfo) == null || (str6 = lk2Var3.f404144q) == null) {
                        str6 = str2;
                    }
                    kotlin.jvm.internal.o.d(str6);
                    str3 = str8;
                    raVar2 = raVar3;
                    k9Var.a(str9, false, str8, kr2Var, raVar, str6, zS);
                    String str10 = str + " disposeRedDotAtPath_show";
                    lk2 lk2Var4 = raVarR.field_ctrInfo;
                    String str11 = (lk2Var4 == null || (str7 = lk2Var4.f404144q) == null) ? str2 : str7;
                    kotlin.jvm.internal.o.d(str11);
                    k9Var.a(str10, true, str3, kr2VarP0, raVarR, str11, s(str3, raVarR));
                } else {
                    str3 = str8;
                    raVar2 = raVar3;
                    k9 k9Var2 = k9.f99846a;
                    String str12 = str + " disposeRedDotAtPath";
                    String str13 = (raVar2 == null || (lk2Var2 = raVar2.field_ctrInfo) == null || (str5 = lk2Var2.f404144q) == null) ? str2 : str5;
                    kotlin.jvm.internal.o.d(str13);
                    k9Var2.a(str12, false, str3, kr2Var, raVar, str13, zS);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                str3 = str8;
                raVar2 = raVar3;
                f0Var = null;
            }
            if (f0Var == null) {
                k9 k9Var3 = k9.f99846a;
                String str14 = str + " disposeRedDotAtPath_null";
                String str15 = (raVar2 == null || (lk2Var = raVar2.field_ctrInfo) == null || (str4 = lk2Var.f404144q) == null) ? str2 : str4;
                kotlin.jvm.internal.o.d(str15);
                k9Var3.a(str14, false, str3, kr2Var, raVar, str15, zS);
            }
            raVar3 = raVar2;
        }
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

    public final HashSet m1(String str, String str2, di5.l lVar, boolean z16, String str3) {
        Object next;
        HashSet hashSet = new HashSet();
        hashSet.add(str2);
        for (ra raVar : e1().o(str2, str3, false, false)) {
            Iterator it = this.B.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Boolean) ((di5.l) next).invoke(raVar)).booleanValue()) {
                    break;
                }
            }
            if (((di5.l) next) == null) {
                hashSet.addAll(e1().n(str, raVar, str2, z16, str3, lVar));
            }
        }
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x009a A[PHI: r6
  0x009a: PHI (r6v14 java.lang.String) = (r6v3 java.lang.String), (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:81:0x0098, B:87:0x00a7, B:93:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.h9.n(int, boolean):void");
    }

    @Override // pp2.f9
    public void n0() {
        this.f99776u = kc.c() - this.f99777v;
        d1().f99750b = false;
        if (this.f99779x && this.f99778w == 2 && this.f99776u <= ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderFastEnterTime", 0) * 1000) {
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_CURRENT_FAST_ENTER_LEVEL_INT_SYNC, 0) + 1;
            if (iR > 3) {
                iR = 3;
            }
            com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManagerV1", "[exitFinder] current fastLevel=" + iR, null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_CURRENT_FAST_ENTER_LEVEL_INT_SYNC, Integer.valueOf(iR));
        } else if (this.f99776u > ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderFastEnterTime", 0) * 1000) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManagerV1", "[exitFinder] revert fastLevel=0", null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_CURRENT_FAST_ENTER_LEVEL_INT_SYNC, 0);
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_EXIT_FINDER_TL_LONG_SYNC, Long.valueOf(kc.c()));
    }

    public final void n1(String str, h8 h8Var, HashSet hashSet) {
        String str2;
        ra raVar;
        LinkedList linkedList;
        String str3;
        h8 h8Var2 = h8Var;
        if (!(!hashSet.isEmpty()) || !((r4) this.f99697d).m()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[buildPathWithCtrInfo] " + str + " disable simul expose check,changePath=" + hashSet + '!', null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        oh5.l lVarN = ((r4) this.f99697d).n(sb6, true);
        if (lVarN != null) {
            List list = (List) lVarN.f319907d;
            List<Map.Entry> list2 = (List) lVarN.f319908e;
            LinkedList linkedList2 = new LinkedList();
            linkedList2.addAll(list);
            linkedList2.addAll(list2);
            for (Map.Entry entry : list2) {
                boolean z16 = !hashSet.contains(entry.getKey());
                String str4 = (String) entry.getKey();
                o3 o3Var = (o3) entry.getValue();
                ra raVar2 = o3Var.f99958a;
                if (h8Var2 != h8.f99759e || z16) {
                    HashMap map = new HashMap();
                    map.put("expose_cnt", Integer.valueOf(o3Var.f99960c));
                    ab.a("red_dot_abandon_simul", raVar2, map);
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("expose_cnt", Integer.valueOf(o3Var.f99960c));
                    ab.a("red_dot_ban_when_rece_simul", raVar2, map2);
                }
                String str5 = h8Var2 + "_buildPathWithCtrInfo_" + raVar2.field_tips_uuid;
                if (h2.f99748c.a(str4)) {
                    str2 = str5;
                    raVar = raVar2;
                    linkedList = linkedList2;
                    for (ra raVar3 : pp2.c9.T0(this, str5, str4, null, 4, null)) {
                        hashSet.removeAll(ph5.n0.V0(raVar3.Q0()));
                        m0(str2, raVar3);
                    }
                    str3 = str4;
                } else {
                    str2 = str5;
                    raVar = raVar2;
                    linkedList = linkedList2;
                    kr2 kr2VarP0 = raVar.P0(str4);
                    e9 e9Var = e9.f99681d;
                    k12.b bVar = k12.b.f285577e;
                    str3 = str4;
                    HashSet hashSetM1 = m1(str2, str4, e9Var, false, bVar.m0());
                    if (z16) {
                        sb6.append(" dispose " + str3 + "; removePathSet=" + hashSetM1 + ';');
                        l1(str2, hashSetM1, bVar.m0(), raVar, kr2VarP0);
                    } else {
                        sb6.append(" remove " + str3 + "; removePathSet=" + hashSetM1 + ';');
                        hashSet.remove(str3);
                    }
                }
                List list3 = list;
                ((r4) this.f99697d).H(str2, str3, raVar, linkedList, list3);
                h8Var2 = h8Var;
                list = list3;
                linkedList2 = linkedList;
            }
            StringBuilder sb7 = new StringBuilder("[buildPathWithCtrInfo] ");
            sb7.append(str);
            sb7.append(' ');
            sb6.append(" final changePath=" + hashSet + ')');
            sb7.append((Object) sb6);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb7.toString(), null);
        }
    }

    @Override // pp2.c9
    public Set o(String path, di5.l call, boolean z16, String username) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(username, "username");
        ra raVarI = i(path, username, false, false);
        kr2 kr2VarP0 = raVarI != null ? raVarI.P0(path) : null;
        HashSet hashSetM1 = m1("disposeRedDotAtPath", path, call, z16, username);
        l1("", hashSetM1, username, raVarI, kr2VarP0);
        return hashSetM1;
    }

    @Override // pp2.c9
    public nk2 o0(String path, String source) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(source, "source");
        g8 g8Var = (g8) this.C.remove(path);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[clearEnterTabTipsExtInfo] path=" + path + " result=" + g8Var + " source=" + source, null);
        if (g8Var != null) {
            return g8Var.f99740a;
        }
        return null;
    }

    @Override // pp2.c9
    public oh5.l p(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return ((g3) ((oh5.n) this.f99767l).getValue()).c(path);
    }

    @Override // pp2.c9
    public FinderTipsShowEntranceExtInfo p0(int i16) {
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfoZ = z(l9.a(i16));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[getTabTipsExtInfo] tabType=" + i16 + " extInfo{tab_type=" + finderTipsShowEntranceExtInfoZ.getInteger(2) + " object_id=" + ah0.v.t(finderTipsShowEntranceExtInfoZ.getLong(0)) + '}', null);
        return finderTipsShowEntranceExtInfoZ;
    }

    @Override // pp2.f9
    public void prepare() {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotManagerV1", "[prepare] not main process!", null);
            return;
        }
        m42.g1 g1VarX0 = X0();
        if (g1VarX0 != null) {
            g1VarX0.k().post(new m42.x0(g1VarX0));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((r4) this.f99697d).L("Finder.RedDotManagerV1");
        j1("[prepare]");
        w1 w1Var = this.f99764i;
        w1Var.getClass();
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        rg0.j1.b().c();
        jc3.i.ma().f279130h.f143566a.put("FinderNewTipsTransform", w1Var);
        w9 w9Var = this.f99762g;
        w9Var.e();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "initPostRecordTemplateRedDotListener >> addListener", null);
        w9Var.f100192a.L0().add(new v9());
        pp2.z8.y(this, 1005, null, null, 6, null);
        c3 c3Var = new c3(this);
        c3Var.f99626f.alive();
        ah0.v.V(new b3(c3Var));
        c3.a(c3Var, "setup", null, 0L, 6, null);
        com.tencent.mm.app.x.INSTANCE.a(c3Var);
        this.f99766k = c3Var;
        x9 x9Var = this.f99765j;
        x9Var.f100219b.alive();
        x9Var.f100220c.alive();
        f1().n();
        ((t) ((oh5.n) this.f99696c).getValue()).a();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().L0().add(new n2());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[prepare] " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms hashCode=" + hashCode(), null);
        e1().v();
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
        return this.f99781z;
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
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "updateFindMoreFriendUI", null);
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
        ((u) ((oh5.n) this.f99770o).getValue()).a();
    }

    @Override // pp2.z8
    public List v0(String path, String finderUserName, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        return e1().o(path, finderUserName, z16, z17);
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
            o42.g.f316463a.b("Finder.RedDotManagerV1", "#setEnableShowFinderLiveEntranceRedDot");
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ENABLE_SHOW_ENTRANCE_REDDOT_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }

    @Override // pp2.c9
    public void y0(boolean z16, String path, pp2.h9 dslRenderInfo) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(dslRenderInfo, "dslRenderInfo");
        ((g3) ((oh5.n) this.f99767l).getValue()).b(z16, path, dslRenderInfo);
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
