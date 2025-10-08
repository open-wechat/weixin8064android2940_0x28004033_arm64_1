package ru0;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import bv4.n0;
import c70.n2;
import com.tencent.mm.app.c5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import rg0.j1;
import yy0.o1;

/* loaded from: classes11.dex */
public class p implements e {
    public static long A = -1;

    /* renamed from: x */
    public static p f349601x;

    /* renamed from: y */
    public static final boolean f349602y;

    /* renamed from: z */
    public static int f349603z;

    /* renamed from: b */
    public u f349605b;

    /* renamed from: c */
    public final Context f349606c;

    /* renamed from: q */
    public String f349620q;

    /* renamed from: r */
    public String f349621r;

    /* renamed from: s */
    public int f349622s;

    /* renamed from: v */
    public final s f349625v;

    /* renamed from: w */
    public final t f349626w;

    /* renamed from: a */
    public boolean f349604a = false;

    /* renamed from: d */
    public final List f349607d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final List f349608e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public final ReentrantLock f349609f = new ReentrantLock();

    /* renamed from: g */
    public long f349610g = 0;

    /* renamed from: h */
    public long f349611h = 0;

    /* renamed from: i */
    public boolean f349612i = false;

    /* renamed from: j */
    public boolean f349613j = false;

    /* renamed from: k */
    public double f349614k = 23.0d;

    /* renamed from: l */
    public double f349615l = 100.0d;

    /* renamed from: m */
    public int f349616m = 0;

    /* renamed from: n */
    public double f349617n = 0.0d;

    /* renamed from: o */
    public double f349618o = 0.0d;

    /* renamed from: p */
    public double f349619p = 0.0d;

    /* renamed from: t */
    public boolean f349623t = false;

    /* renamed from: u */
    public boolean f349624u = false;

    static {
        boolean zEquals = qy1.d.g().j("clicfg_battery_location_tms_enable", "1", false, true).equals("1");
        f349602y = zEquals;
        if (zEquals) {
            c5.b().a(new h());
        }
    }

    public p(Context context) {
        new q3(Looper.getMainLooper());
        this.f349625v = new l(this);
        this.f349626w = new n(this);
        this.f349606c = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(ru0.p r18, boolean r19, double r20, double r22, double r24, double r26, boolean r28) {
        /*
            r0 = r18
            r1 = r26
            if (r19 == 0) goto Lc
            boolean r3 = r0.f349623t
            if (r3 == 0) goto Lc
            goto Lbc
        Lc:
            if (r19 != 0) goto L14
            boolean r3 = r0.f349624u
            if (r3 == 0) goto L17
            goto Lbc
        L14:
            r18.getClass()
        L17:
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r0.f349610g
            long r5 = r3 - r5
            r7 = 500(0x1f4, double:2.47E-321)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 > 0) goto L26
            goto L4a
        L26:
            r7 = 1000(0x3e8, double:4.94E-321)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 > 0) goto L2f
            r5 = 12
            goto L4c
        L2f:
            r7 = 2000(0x7d0, double:9.88E-321)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 > 0) goto L38
            r5 = 14
            goto L4c
        L38:
            r7 = 4000(0xfa0, double:1.9763E-320)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 > 0) goto L41
            r5 = 16
            goto L4c
        L41:
            r7 = 8000(0x1f40, double:3.9525E-320)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 > 0) goto L4a
            r5 = 18
            goto L4c
        L4a:
            r5 = 10
        L4c:
            if (r19 != 0) goto L50
            int r5 = r5 + 1
        L50:
            com.tencent.mm.plugin.report.service.g0 r14 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r7 = 584(0x248, double:2.885E-321)
            long r9 = (long) r5
            r11 = 1
            r13 = 1
            r6 = r14
            r6.idkeyStat(r7, r9, r11, r13)
            r5 = 1
            if (r19 == 0) goto Lba
            r15 = 584(0x248, double:2.885E-321)
            r9 = 30
            r11 = 1
            r17 = 1
            r7 = 584(0x248, double:2.885E-321)
            r13 = 1
            r6 = r14
            r6.idkeyStat(r7, r9, r11, r13)
            r9 = 31
            long r6 = r0.f349610g
            long r11 = r3 - r6
            r6 = r14
            r7 = r15
            r13 = r17
            r6.idkeyStat(r7, r9, r11, r13)
            r0.f349623t = r5
            r0 = 5
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r6 = r20 * r3
            int r6 = (int) r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 0
            r0[r7] = r6
            double r6 = r22 * r3
            int r6 = (int) r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0[r5] = r6
            double r3 = r3 * r1
            int r3 = (int) r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 2
            r0[r4] = r3
            int r1 = (int) r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 3
            r0[r2] = r1
            if (r28 == 0) goto Lac
            goto Lad
        Lac:
            r5 = r4
        Lad:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r2 = 4
            r0[r2] = r1
            r1 = 15391(0x3c1f, float:2.1567E-41)
            r14.c(r1, r0)
            goto Lbc
        Lba:
            r0.f349624u = r5
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru0.p.a(ru0.p, boolean, double, double, double, double, boolean):void");
    }

    public static void b(p pVar, int i16) {
        pVar.getClass();
        if (j1.b().m()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append((int) pVar.f349618o);
            stringBuffer.append(",");
            stringBuffer.append(pVar.f349616m);
            stringBuffer.append(",");
            stringBuffer.append((int) (pVar.f349614k * 1000000.0d));
            stringBuffer.append(",");
            stringBuffer.append((int) (pVar.f349615l * 1000000.0d));
            j1.u().d().w(i16, stringBuffer.toString());
        }
    }

    public static void c(p pVar, boolean z16, double d16, double d17, int i16, double d18, double d19, double d26, Bundle bundle) {
        pVar.getClass();
        LinkedList<c> linkedList = new LinkedList();
        LinkedList<c> linkedList2 = new LinkedList();
        ReentrantLock reentrantLock = pVar.f349609f;
        reentrantLock.lock();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) pVar.f349607d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null) {
                linkedList.add((c) weakReference.get());
            }
        }
        copyOnWriteArrayList.size();
        linkedList.size();
        if (linkedList.isEmpty()) {
            m2.s("MicroMsg.LocationGeo", "no location listener weakrefers, may have leak, stop location", null);
            copyOnWriteArrayList.clear();
            u uVar = pVar.f349605b;
            if (uVar != null) {
                uVar.f349638a.post(new w(uVar));
            }
        }
        boolean zIsEmpty = linkedList.isEmpty();
        List list = pVar.f349608e;
        if (zIsEmpty) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) list;
            if (!copyOnWriteArrayList2.isEmpty()) {
                Iterator it5 = copyOnWriteArrayList2.iterator();
                while (it5.hasNext()) {
                    c cVar = (c) it5.next();
                    if (cVar != null) {
                        linkedList2.add(cVar);
                    }
                }
            }
        }
        m2.j("MicroMsg.LocationGeo", "onCallbackLocation persistListeners:%d, persistlists:%d", Integer.valueOf(((CopyOnWriteArrayList) list).size()), Integer.valueOf(linkedList2.size()));
        reentrantLock.unlock();
        for (c cVar2 : linkedList) {
            if (o1.f440451b && vs4.c.a()) {
                cVar2.onGetLocation(z16, (float) o1.f440476z, (float) o1.f440475y, i16, (float) d18, d19, d26);
            } else {
                cVar2.onGetLocation(z16, (float) d17, (float) d16, i16, (float) d18, d19, d26);
            }
            if (cVar2 instanceof d) {
                ((d) cVar2).m6(z16, (float) d17, (float) d16, i16, (float) d18, d19, d26, bundle);
            }
        }
        for (c cVar3 : linkedList2) {
            if (o1.f440451b && vs4.c.a()) {
                cVar3.onGetLocation(z16, (float) o1.f440476z, (float) o1.f440475y, i16, (float) d18, d19, d26);
            } else {
                cVar3.onGetLocation(z16, (float) d17, (float) d16, i16, (float) d18, d19, d26);
            }
            if (cVar3 instanceof d) {
                ((d) cVar3).m6(z16, (float) d17, (float) d16, i16, (float) d18, d19, d26, bundle);
            }
        }
    }

    public static p d() {
        if (f349601x == null) {
            f349601x = new p(a3.f181960a);
        }
        if (f349601x.f349605b == null && eo.q.b("xmap")) {
            f349601x.f349605b = u.a(a3.f181960a);
        }
        return f349601x;
    }

    public static void g() {
        if (f349602y && !c5.b().f50674a) {
            f349603z++;
            ((n2) n0.c(n2.class)).getClass();
            m2.s("MicroMsg.LocationGeo", "onBgLocateRequest, count = " + f349603z + ", stack = \nnull", null);
        }
    }

    public void e(c cVar) {
        m2.j("MicroMsg.LocationGeo", "getWgs84FromCache wgs84Cache: %s, cacheTime: %s", Boolean.valueOf(this.f349613j), Long.valueOf(this.f349611h));
        if (!this.f349613j || System.currentTimeMillis() - this.f349611h >= 600000) {
            cVar.onGetLocation(false, 0.0f, 0.0f, 0, 0.0d, 0.0d, 0.0d);
        } else {
            cVar.onGetLocation(true, (float) this.f349615l, (float) this.f349614k, this.f349616m, (float) this.f349617n, this.f349618o, this.f349619p);
        }
    }

    public boolean f() {
        return this.f349611h > 0 && this.f349613j && System.currentTimeMillis() - this.f349611h < 600000;
    }

    public void h(c cVar, boolean z16) {
        boolean z17;
        m2.j("MicroMsg.LocationGeo", "startGcj02 %s useCache %s ", cVar, Boolean.valueOf(z16));
        if (this.f349605b == null) {
            m2.s("MicroMsg.LocationGeo", "fail, location service not yet ready", null);
            new q3(Looper.getMainLooper()).post(new j(this, cVar));
            return;
        }
        g();
        ReentrantLock reentrantLock = this.f349609f;
        reentrantLock.lock();
        boolean z18 = this.f349604a;
        s sVar = this.f349625v;
        List list = this.f349607d;
        Context context = this.f349606c;
        if (!z18 && ((CopyOnWriteArrayList) list).size() > 0) {
            this.f349610g = System.currentTimeMillis();
            this.f349623t = false;
            this.f349624u = false;
            u uVar = this.f349605b;
            uVar.f349638a.post(new w(uVar));
            this.f349605b.e(sVar, context, 1, Looper.getMainLooper());
        }
        this.f349604a = true;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z17 = true;
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && ((c) weakReference.get()).equals(cVar)) {
                z17 = false;
                break;
            }
        }
        if (z17) {
            copyOnWriteArrayList.add(new WeakReference(cVar));
        }
        m2.j("MicroMsg.LocationGeo", "add listeners size %d, persistListeners size:%d", Integer.valueOf(copyOnWriteArrayList.size()), Integer.valueOf(((CopyOnWriteArrayList) this.f349608e).size()));
        if (copyOnWriteArrayList.size() == 1 && z17) {
            this.f349610g = System.currentTimeMillis();
            this.f349623t = false;
            this.f349624u = false;
            this.f349605b.e(sVar, context, 1, Looper.getMainLooper());
        }
        if (z16 && this.f349612i && System.currentTimeMillis() - this.f349611h < 600000) {
            sVar.a(true, this.f349614k, this.f349615l, this.f349616m, this.f349617n, this.f349618o, this.f349619p, this.f349620q, this.f349621r, this.f349622s);
        }
        reentrantLock.unlock();
    }

    public void i(c cVar, boolean z16) {
        j(cVar, z16, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public void j(c cVar, boolean z16, boolean z17, boolean z18) {
        boolean z19;
        ?? r16;
        Context context;
        t tVar;
        boolean z26;
        m2.j("MicroMsg.LocationGeo", "startWgs84 %s userCache %s continuous %b", cVar, Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (this.f349605b == null) {
            m2.s("MicroMsg.LocationGeo", "fail, location service not yet ready", null);
            new q3(Looper.getMainLooper()).post(new i(this, cVar));
            return;
        }
        g();
        ReentrantLock reentrantLock = this.f349609f;
        reentrantLock.lock();
        boolean z27 = this.f349604a;
        t tVar2 = this.f349626w;
        List list = this.f349607d;
        Context context2 = this.f349606c;
        if (z27 && ((CopyOnWriteArrayList) list).size() > 0) {
            this.f349610g = System.currentTimeMillis();
            this.f349623t = false;
            this.f349624u = false;
            u uVar = this.f349605b;
            uVar.f349638a.post(new w(uVar));
            this.f349605b.e(tVar2, context2, 0, Looper.getMainLooper());
        }
        this.f349604a = false;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z19 = true;
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && ((c) weakReference.get()).equals(cVar)) {
                z19 = false;
                break;
            }
        }
        if (z19) {
            copyOnWriteArrayList.add(new WeakReference(cVar));
        }
        List list2 = this.f349608e;
        if (z18) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) list2;
            Iterator it5 = copyOnWriteArrayList2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z26 = true;
                    break;
                }
                c cVar2 = (c) it5.next();
                if (cVar2 != null && cVar2.equals(cVar)) {
                    z26 = false;
                    break;
                }
            }
            if (z26) {
                copyOnWriteArrayList2.add(cVar);
            }
        }
        m2.j("MicroMsg.LocationGeo", "add listeners size %d, persistListeners size:%d", Integer.valueOf(copyOnWriteArrayList.size()), Integer.valueOf(((CopyOnWriteArrayList) list2).size()));
        if (z16 && this.f349613j && System.currentTimeMillis() - this.f349611h < 600000) {
            r16 = 0;
            context = context2;
            tVar = tVar2;
            tVar2.a(true, this.f349614k, this.f349615l, this.f349616m, this.f349617n, this.f349618o, this.f349619p, this.f349620q, this.f349621r, this.f349622s);
            if (!z17) {
                m2.j("MicroMsg.LocationGeo", "once location, and can use cache", null);
                reentrantLock.unlock();
                return;
            }
        } else {
            r16 = 0;
            context = context2;
            tVar = tVar2;
        }
        if (copyOnWriteArrayList.size() == 1 && z19) {
            this.f349610g = System.currentTimeMillis();
            this.f349623t = r16;
            this.f349624u = r16;
            this.f349605b.e(tVar, context, r16, Looper.getMainLooper());
        }
        reentrantLock.unlock();
    }

    public void k(c cVar) {
        new q3().post(new o(this, cVar));
    }
}
