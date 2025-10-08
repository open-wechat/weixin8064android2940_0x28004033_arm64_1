package ld2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import wq4.th1;
import x52.nl;

/* loaded from: classes3.dex */
public final class e1 implements j1 {

    /* renamed from: l, reason: collision with root package name */
    public static final int f297593l = ((Number) ((o32.g) ((oh5.n) nl.f420556t1).getValue()).p()).intValue();

    /* renamed from: m, reason: collision with root package name */
    public static final int f297594m = ((Number) ((o32.g) ((oh5.n) nl.f420564u1).getValue()).p()).intValue();

    /* renamed from: a, reason: collision with root package name */
    public LinkedList f297595a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f297596b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f297597c;

    /* renamed from: e, reason: collision with root package name */
    public final Set f297599e;

    /* renamed from: k, reason: collision with root package name */
    public final String f297605k;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicLong f297598d = new AtomicLong(1);

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f297600f = kotlinx.coroutines.y0.b();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f297601g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final Vector f297602h = new Vector();

    /* renamed from: i, reason: collision with root package name */
    public final Map f297603i = new LinkedHashMap();

    /* renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f297604j = kotlinx.coroutines.sync.l.a(false, 1, null);

    public e1() {
        String str = "Finder.GiftQueueImpl@" + hashCode();
        this.f297605k = str;
        this.f297595a = new LinkedList();
        this.f297596b = new byte[0];
        this.f297597c = new CopyOnWriteArraySet();
        this.f297599e = new CopyOnWriteArraySet();
        com.tencent.mm.sdk.platformtools.m2.j(str, "MAX_SIZE:" + f297593l + ",COMBOID_LIVE_TIME:" + f297594m, null);
    }

    public boolean a(Collection collection) {
        List<g1> listQ0;
        String nickname;
        FinderContact finderContact;
        boolean zContains;
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            g1 g1Var = (g1) it.next();
            if (!x8.K0(g1Var.f297629d.getString(2))) {
                if (!ph5.n0.M(this.f297599e, g1Var.f297629d.getString(2))) {
                    String str = g1Var.f297633h;
                    if (str == null) {
                        zContains = false;
                    } else {
                        zContains = this.f297602h.contains(str);
                        if (zContains) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "skipComboId:".concat(str), null);
                        }
                    }
                    if (!zContains) {
                        String string = g1Var.f297629d.getString(2);
                        if (string != null) {
                            ((CopyOnWriteArraySet) this.f297599e).add(string);
                        }
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "addAll: duplicate client_msg_id:" + g1Var.f297629d.getString(2), null);
                it.remove();
            }
        }
        synchronized (this.f297596b) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "addAll: incrementMsgId = " + this.f297598d + ", list size = " + this.f297595a.size() + ", collection size = " + collection.size() + ", observerSetSize:" + ((CopyOnWriteArraySet) this.f297597c).size(), null);
            int size = collection.size();
            int i16 = f297593l;
            if (size > i16) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "addAll: oversize, drop origin collection:" + ph5.n0.J0(ph5.n0.Q0(collection), collection.size() - i16), null);
                listQ0 = ph5.n0.I0(collection, i16);
            } else {
                listQ0 = ph5.n0.Q0(collection);
            }
            if (this.f297595a.size() + listQ0.size() > i16) {
                String str2 = this.f297605k;
                StringBuilder sb6 = new StringBuilder();
                sb6.append("offer: oversize, drop list:");
                LinkedList linkedList = this.f297595a;
                sb6.append(ph5.n0.J0(linkedList, (linkedList.size() + listQ0.size()) - i16));
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                LinkedList linkedList2 = this.f297595a;
                this.f297595a = new LinkedList(ph5.n0.Q(linkedList2, (linkedList2.size() + listQ0.size()) - i16));
            }
            for (g1 g1Var2 : listQ0) {
                g1Var2.f297631f = this.f297598d.getAndIncrement();
                String str3 = g1Var2.f297633h;
                if (str3 == null) {
                    str3 = "";
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                th1 th1Var = (th1) g1Var2.f297629d.getCustom(13);
                if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (nickname = finderContact.getNickname()) == null) {
                    nickname = "";
                }
                kotlinx.coroutines.l.d(this.f297600f, null, null, new c1(this, new i1(str3, jCurrentTimeMillis, nickname), null), 3, null);
            }
            this.f297595a.addAll(listQ0);
            ph5.g0.s(this.f297595a);
        }
        h1 h1VarD = d();
        if (h1VarD != null) {
            Iterator it5 = ((CopyOnWriteArraySet) this.f297597c).iterator();
            while (it5.hasNext()) {
                ((f1) it5.next()).q(h1VarD, listQ0);
            }
        }
        return true;
    }

    public void b(j82.f msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        synchronized (this.f297596b) {
            msg.a(this.f297598d.getAndIncrement());
            if (msg.priority() == j82.d.f278524d) {
                this.f297601g.addLast(msg);
            } else {
                this.f297601g.addFirst(msg);
            }
        }
        Iterator it = ((CopyOnWriteArraySet) this.f297597c).iterator();
        while (it.hasNext()) {
            ((f1) it.next()).w();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j82.f c(j82.e r8, java.lang.Long r9) {
        /*
            r7 = this;
            java.lang.String r0 = "slot"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.Object r0 = r7.f297596b
            monitor-enter(r0)
            java.util.LinkedList r1 = r7.f297601g     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r1 = ph5.n0.i0(r1)     // Catch: java.lang.Throwable -> L6f
            j82.f r1 = (j82.f) r1     // Catch: java.lang.Throwable -> L6f
            r2 = 0
            if (r1 == 0) goto L49
            j82.d r3 = r1.priority()     // Catch: java.lang.Throwable -> L6f
            int r3 = r3.ordinal()     // Catch: java.lang.Throwable -> L6f
            if (r3 == 0) goto L42
            r4 = 1
            if (r3 == r4) goto L39
            r4 = 2
            if (r3 == r4) goto L24
            goto L49
        L24:
            j82.e r3 = r1.b()     // Catch: java.lang.Throwable -> L6f
            if (r3 != r8) goto L49
            if (r9 == 0) goto L4a
            long r3 = r1.c()     // Catch: java.lang.Throwable -> L6f
            long r5 = r9.longValue()     // Catch: java.lang.Throwable -> L6f
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L49
            goto L4a
        L39:
            if (r9 != 0) goto L49
            j82.e r3 = r1.b()     // Catch: java.lang.Throwable -> L6f
            if (r3 != r8) goto L49
            goto L4a
        L42:
            j82.e r3 = r1.b()     // Catch: java.lang.Throwable -> L6f
            if (r3 != r8) goto L49
            goto L4a
        L49:
            r1 = r2
        L4a:
            monitor-exit(r0)
            java.lang.String r0 = r7.f297605k
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "[findNextExtraMsg] slot:"
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r8 = ", nextGiftIncId:"
            r3.append(r8)
            r3.append(r9)
            java.lang.String r8 = ", result:"
            r3.append(r8)
            r3.append(r1)
            java.lang.String r8 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r2)
            return r1
        L6f:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.e1.c(j82.e, java.lang.Long):j82.f");
    }

    public h1 d() {
        h1 h1Var;
        synchronized (this.f297596b) {
            g1 g1Var = (g1) this.f297595a.peekFirst();
            h1Var = g1Var != null ? g1Var.f297630e : null;
        }
        return h1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ld2.z0
            if (r0 == 0) goto L13
            r0 = r8
            ld2.z0 r0 = (ld2.z0) r0
            int r1 = r0.f297860g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f297860g = r1
            goto L18
        L13:
            ld2.z0 r0 = new ld2.z0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f297858e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f297860g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.f297857d
            kotlin.jvm.internal.h0 r7 = (kotlin.jvm.internal.h0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4f
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.h0 r8 = new kotlin.jvm.internal.h0
            r8.<init>()
            kotlinx.coroutines.o0 r2 = kotlinx.coroutines.p1.f293216c
            ld2.a1 r4 = new ld2.a1
            r5 = 0
            r4.<init>(r6, r8, r7, r5)
            r0.f297857d = r8
            r0.f297860g = r3
            java.lang.Object r7 = kotlinx.coroutines.l.g(r2, r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r7 = r8
        L4f:
            java.lang.Object r7 = r7.f292782d
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.e1.e(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean f() {
        boolean z16;
        synchronized (this.f297596b) {
            z16 = !this.f297601g.isEmpty();
        }
        return z16;
    }

    public boolean g(g1 g1Var) {
        boolean zContains;
        String nickname;
        FinderContact finderContact;
        if (g1Var == null) {
            return false;
        }
        String str = g1Var.f297633h;
        if (str == null) {
            zContains = false;
        } else {
            zContains = this.f297602h.contains(str);
            if (zContains) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "skipComboId:".concat(str), null);
            }
        }
        if (zContains) {
            return false;
        }
        if (!x8.K0(g1Var.f297629d.getString(2))) {
            if (ph5.n0.M(this.f297599e, g1Var.f297629d.getString(2))) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "offer: duplicate client_msg_id:" + g1Var.f297629d.getString(2), null);
                return false;
            }
            String string = g1Var.f297629d.getString(2);
            if (string != null) {
                ((CopyOnWriteArraySet) this.f297599e).add(string);
            }
        }
        synchronized (this.f297596b) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "offer: incrementMsgId = " + this.f297598d + ", size = " + this.f297595a.size(), null);
            int size = this.f297595a.size();
            int i16 = f297593l;
            if (size >= i16 && i16 >= 1) {
                String str2 = this.f297605k;
                StringBuilder sb6 = new StringBuilder("offer: oversize, drop:");
                LinkedList linkedList = this.f297595a;
                sb6.append(ph5.n0.J0(linkedList, (linkedList.size() - i16) + 1));
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                this.f297595a = new LinkedList(ph5.n0.I0(this.f297595a, i16 - 1));
            }
            g1Var.f297631f = this.f297598d.getAndIncrement();
            this.f297595a.offerLast(g1Var);
            ph5.g0.s(this.f297595a);
            String str3 = g1Var.f297633h;
            if (str3 == null) {
                str3 = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            th1 th1Var = (th1) g1Var.f297629d.getCustom(13);
            if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            kotlinx.coroutines.l.d(this.f297600f, null, null, new c1(this, new i1(str3, jCurrentTimeMillis, nickname), null), 3, null);
        }
        h1 h1VarD = d();
        if (h1VarD != null) {
            List listC = ph5.b0.c(g1Var);
            Iterator it = ((CopyOnWriteArraySet) this.f297597c).iterator();
            while (it.hasNext()) {
                ((f1) it.next()).q(h1VarD, listC);
            }
        }
        return true;
    }

    public g1 h(String comboId) {
        Object next;
        g1 g1Var;
        kotlin.jvm.internal.o.g(comboId, "comboId");
        synchronized (this.f297596b) {
            Iterator it = this.f297595a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (comboId.equals(((g1) next).f297633h)) {
                    break;
                }
            }
            g1Var = (g1) next;
        }
        return g1Var;
    }

    public g1 i(String targetUserName) {
        Object next;
        g1 g1Var;
        kotlin.jvm.internal.o.g(targetUserName, "targetUserName");
        synchronized (this.f297596b) {
            Iterator it = this.f297595a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (targetUserName.equals(((g1) next).f297641s)) {
                    break;
                }
            }
            g1Var = (g1) next;
        }
        return g1Var;
    }

    public g1 j(String targetUserName) {
        Object next;
        g1 g1Var;
        kotlin.jvm.internal.o.g(targetUserName, "targetUserName");
        synchronized (this.f297596b) {
            Iterator it = this.f297595a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                g1 g1Var2 = (g1) next;
                if (kotlin.jvm.internal.o.b(g1Var2.f297636n, "PRECIOUS_GIFT_SCHEDULE_NONE") && targetUserName.equals(g1Var2.f297641s)) {
                    break;
                }
            }
            g1Var = (g1) next;
        }
        return g1Var;
    }

    public g1 k(String comboId) {
        g1 g1VarH;
        kotlin.jvm.internal.o.g(comboId, "comboId");
        synchronized (this.f297596b) {
            g1VarH = h(comboId);
            if (g1VarH != null) {
                this.f297595a.remove(g1VarH);
            }
        }
        return g1VarH;
    }

    public void l(f1 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        StringBuilder sb6 = new StringBuilder("registerObserver ");
        sb6.append(observer);
        sb6.append("  ");
        Set set = this.f297597c;
        sb6.append(((CopyOnWriteArraySet) set).size());
        sb6.append(' ');
        sb6.append(j00.o.f275256a.b());
        com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, sb6.toString(), null);
        ((CopyOnWriteArraySet) set).add(observer);
    }

    public void m(j82.f msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        synchronized (this.f297596b) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, "[removeExtraMsg] msg:" + msg, null);
            this.f297601g.remove(msg);
        }
    }

    public void n(f1 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        StringBuilder sb6 = new StringBuilder("unregisterObserver ");
        sb6.append(observer);
        sb6.append("  ");
        Set set = this.f297597c;
        sb6.append(((CopyOnWriteArraySet) set).size());
        sb6.append(' ');
        sb6.append(j00.o.f275256a.b());
        com.tencent.mm.sdk.platformtools.m2.j(this.f297605k, sb6.toString(), null);
        ((CopyOnWriteArraySet) set).remove(observer);
    }
}
