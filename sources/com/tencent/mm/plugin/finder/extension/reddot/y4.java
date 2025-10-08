package com.tencent.mm.plugin.finder.extension.reddot;

import android.widget.AbsListView;
import android.widget.ListView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.oc0;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class y4 {

    /* renamed from: o, reason: collision with root package name */
    public static final Map f100231o = ph5.c1.j(new oh5.l("find_friends_by_finder", "FinderEntrance"), new oh5.l("find_friends_by_finder_live", "FinderLiveEntrance"), new oh5.l("find_friends_by_finder_live_above_look", "FinderLiveEntrance"), new oh5.l("find_friends_by_ting", "Listen.Entrance"), new oh5.l("find_friends_by_ting_play_state", "Listen.Entrance"), new oh5.l("find_friends_by_look", "NewLife.Entrance"), new oh5.l("find_friends_by_search", "Search.Entrance"), new oh5.l("more_tab_game_recommend", "Game.Entrance"));

    /* renamed from: a, reason: collision with root package name */
    public final pp2.z8 f100232a;

    /* renamed from: b, reason: collision with root package name */
    public final fa f100233b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f100234c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f100235d;

    /* renamed from: e, reason: collision with root package name */
    public List f100236e;

    /* renamed from: f, reason: collision with root package name */
    public List f100237f;

    /* renamed from: g, reason: collision with root package name */
    public List f100238g;

    /* renamed from: h, reason: collision with root package name */
    public List f100239h;

    /* renamed from: i, reason: collision with root package name */
    public List f100240i;

    /* renamed from: j, reason: collision with root package name */
    public HashSet f100241j;

    /* renamed from: k, reason: collision with root package name */
    public WeakReference f100242k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f100243l;

    /* renamed from: m, reason: collision with root package name */
    public AbsListView.OnScrollListener f100244m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f100245n;

    public y4(pp2.z8 redDotManager, fa faVar) {
        boolean z16;
        boolean z17;
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f100232a = redDotManager;
        this.f100233b = faVar;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        this.f100234c = z17;
        this.f100235d = oc0.f120146a.p() == 1;
    }

    public static final void a(y4 y4Var) {
        String str;
        y4Var.getClass();
        Set setKeySet = f100231o.keySet();
        String str2 = (String) ph5.n0.W(setKeySet);
        if (str2 == null || (str = (String) ph5.n0.h0(setKeySet)) == null) {
            return;
        }
        HashSet hashSet = y4Var.f100241j;
        if (hashSet != null && hashSet.contains(str2)) {
            HashSet hashSet2 = y4Var.f100241j;
            if (hashSet2 != null && hashSet2.contains(str)) {
                HashSet hashSet3 = y4Var.f100241j;
                if ((hashSet3 != null ? hashSet3.size() : 0) >= r4.H.e().size()) {
                    y4Var.f100245n = true;
                }
            }
        }
    }

    public final void b(String str) {
        if (f100231o.keySet().contains(str)) {
            HashSet hashSet = this.f100241j;
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            this.f100241j = hashSet;
            hashSet.add(str);
        }
    }

    public final void c(com.tencent.mm.ui.base.preference.h0 h0Var) {
        com.tencent.mm.ui.base.preference.h0 h0Var2;
        com.tencent.mm.ui.base.preference.h0 h0Var3;
        if (this.f100243l) {
            return;
        }
        if (h0Var != null) {
            WeakReference weakReference = this.f100242k;
            if (!kotlin.jvm.internal.o.b(h0Var, weakReference != null ? (com.tencent.mm.ui.base.preference.h0) weakReference.get() : null)) {
                WeakReference weakReference2 = this.f100242k;
                if (weakReference2 != null && (h0Var3 = (com.tencent.mm.ui.base.preference.h0) weakReference2.get()) != null) {
                    ah0.v.V(new x4(h0Var3, this));
                }
                StringBuilder sb6 = new StringBuilder("attach adapter=");
                sb6.append(h0Var);
                sb6.append(",origin=");
                WeakReference weakReference3 = this.f100242k;
                sb6.append(weakReference3 != null ? (com.tencent.mm.ui.base.preference.h0) weakReference3.get() : null);
                sb6.append(",origin onScrollListener=");
                sb6.append(this.f100244m);
                sb6.append('!');
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqCtrlExposeHelper", sb6.toString(), null);
                this.f100244m = null;
                this.f100242k = new WeakReference(h0Var);
            }
        }
        WeakReference weakReference4 = this.f100242k;
        if (weakReference4 == null || (h0Var2 = (com.tencent.mm.ui.base.preference.h0) weakReference4.get()) == null) {
            return;
        }
        this.f100243l = true;
        this.f100245n = false;
        ListView listView = h0Var2.f186229u;
        kotlin.jvm.internal.o.f(listView, "getListView(...)");
        ah0.v.b(listView, new w4(h0Var2, this));
        AbsListView.OnScrollListener v4Var = this.f100244m;
        if (v4Var == null) {
            v4Var = new v4(new WeakReference(this));
        }
        this.f100244m = v4Var;
        h0Var2.u(v4Var);
        h0Var2.c(this.f100244m);
    }

    public final void d() {
        List list = this.f100237f;
        if (list != null) {
            list.clear();
        }
        List list2 = this.f100238g;
        if (list2 != null) {
            list2.clear();
        }
        List list3 = this.f100239h;
        if (list3 != null) {
            list3.clear();
        }
        List list4 = this.f100240i;
        if (list4 != null) {
            list4.clear();
        }
        HashSet hashSet = this.f100241j;
        if (hashSet != null) {
            hashSet.clear();
        }
    }

    public final List e() {
        LinkedList linkedList;
        List list = this.f100239h;
        if (list == null) {
            return null;
        }
        synchronized (list) {
            linkedList = new LinkedList(list);
        }
        return linkedList;
    }

    public final boolean f(String str, int i16) {
        List list;
        m3 m3Var = r4.H;
        if (m3Var.e().contains(str)) {
            return !r4.L.contains(str) || ((list = (List) m3Var.d().get(str)) != null && list.contains(Integer.valueOf(i16)));
        }
        return false;
    }

    public final List g() {
        LinkedList linkedList;
        LinkedList linkedList2;
        List[] listArr = new List[3];
        List list = this.f100237f;
        LinkedList linkedList3 = null;
        if (list != null) {
            synchronized (list) {
                linkedList = new LinkedList(list);
            }
        } else {
            linkedList = null;
        }
        listArr[0] = linkedList;
        List list2 = this.f100238g;
        if (list2 != null) {
            synchronized (list2) {
                linkedList2 = new LinkedList(list2);
            }
        } else {
            linkedList2 = null;
        }
        listArr[1] = linkedList2;
        List list3 = this.f100240i;
        if (list3 != null) {
            synchronized (list3) {
                linkedList3 = new LinkedList(list3);
            }
        }
        listArr[2] = linkedList3;
        return ph5.d0.r(ph5.z.G(listArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[LOOP:0: B:8:0x0010->B:40:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(wq4.v14 r10) {
        /*
            r9 = this;
            boolean r0 = r9.f100235d
            r1 = 0
            if (r0 == 0) goto L5b
            java.util.List r0 = r9.f100236e
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L58
            monitor-enter(r0)
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L55
        L10:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L51
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L55
            r6 = r5
            wq4.v14 r6 = (wq4.v14) r6     // Catch: java.lang.Throwable -> L55
            r7 = 2
            java.lang.String r8 = r6.getString(r7)     // Catch: java.lang.Throwable -> L55
            java.lang.String r7 = r10.getString(r7)     // Catch: java.lang.Throwable -> L55
            boolean r7 = kotlin.jvm.internal.o.b(r8, r7)     // Catch: java.lang.Throwable -> L55
            if (r7 == 0) goto L4d
            r7 = 3
            com.tencent.mm.protobuf.f r6 = r6.getCustom(r7)     // Catch: java.lang.Throwable -> L55
            wq4.lk2 r6 = (wq4.lk2) r6     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L38
            java.lang.String r6 = r6.f404151x     // Catch: java.lang.Throwable -> L55
            goto L39
        L38:
            r6 = r3
        L39:
            com.tencent.mm.protobuf.f r7 = r10.getCustom(r7)     // Catch: java.lang.Throwable -> L55
            wq4.lk2 r7 = (wq4.lk2) r7     // Catch: java.lang.Throwable -> L55
            if (r7 == 0) goto L44
            java.lang.String r7 = r7.f404151x     // Catch: java.lang.Throwable -> L55
            goto L45
        L44:
            r7 = r3
        L45:
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L4d
            r6 = r2
            goto L4e
        L4d:
            r6 = r1
        L4e:
            if (r6 == 0) goto L10
            r3 = r5
        L51:
            monitor-exit(r0)
            wq4.v14 r3 = (wq4.v14) r3
            goto L58
        L55:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        L58:
            if (r3 == 0) goto L5b
            r1 = r2
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.y4.h(wq4.v14):boolean");
    }
}
