package l;

import android.content.Context;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.tencent.msdk.dns.base.jni.Jni;
import java.io.IOException;
import java.nio.channels.Selector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class j {

    /* renamed from: a */
    public static final Map f294789a = new ArrayMap();

    /* renamed from: b */
    public static final Map f294790b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final r f294791c = new v.a();

    /* renamed from: d */
    public static final q f294792d = new u.a();

    /* renamed from: e */
    public static final kb5.c f294793e = new w.a();

    static {
        d(new lb5.b());
        d(new q.a(1));
        d(new q.a(2));
        d(new q.a(3));
        d(new p.a(1));
        d(new p.a(2));
        d(new p.a(3));
        d(new r.a(1));
        d(new r.a(2));
        d(new r.a(3));
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x044d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static kb5.f a(java.util.concurrent.CountDownLatch r34, l.t r35, l.w r36, l.i r37, java.util.List r38, long r39) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l.j.a(java.util.concurrent.CountDownLatch, l.t, l.w, l.i, java.util.List, long):kb5.f");
    }

    public static kb5.f b(w wVar) {
        int networkStack;
        g gVar = (g) ((ArrayMap) f294789a).get(wVar.f294825f);
        Context context = wVar.f294820a;
        if (gVar == null) {
            return new kb5.f(kb5.e.f288282g, new nb5.c(context));
        }
        t tVar = new t(wVar);
        int i16 = wVar.f294830k;
        if (c.a.s(i16) || i16 <= 0) {
            int i17 = e.a.f217639a;
            try {
                networkStack = Jni.getNetworkStack();
            } catch (Throwable unused) {
                g.b.e("Get cur network stack failed", new Object[0]);
                networkStack = 0;
            }
            tVar.a(networkStack);
        } else {
            tVar.a(i16);
        }
        int iE = tVar.e();
        ((v.a) f294791c).getClass();
        v.b bVar = new v.b(iE);
        tVar.c(bVar);
        kb5.d dVarA = ((w.a) f294793e).a(wVar.f294824e.getClass(), context);
        tVar.b(dVarA);
        p pVar = iE != 1 ? iE != 2 ? gVar.f294783a : gVar.f294785c : gVar.f294784b;
        kb5.f fVarA = pVar.a(wVar);
        dVarA.a(tVar);
        boolean zD = fVarA.f288287e.d();
        o oVar = fVarA.f288287e;
        if (!zD && !oVar.f()) {
            return new kb5.f(kb5.e.f288282g, dVarA);
        }
        ((v.b) tVar.h()).c(pVar, fVarA.f288286d.f288285f);
        tVar.i().b(pVar, oVar);
        kb5.e eVarB = bVar.b();
        dVarA.g(eVarB);
        kb5.f fVar = new kb5.f(eVarB, dVarA);
        g.b.b("getResultFromCache by httpdns cache:" + eVarB + "; " + dVarA, new Object[0]);
        return fVar;
    }

    public static void c(g gVar, t tVar) throws IOException {
        int iE = tVar.e();
        boolean z16 = tVar.f294795a.f294829j;
        p pVar = gVar.f294783a;
        if (pVar != null && (z16 || iE == 3 || (pVar instanceof lb5.b))) {
            e(pVar, tVar);
            return;
        }
        p pVar2 = gVar.f294784b;
        if (pVar2 != null && (z16 || iE == 1)) {
            e(pVar2, tVar);
            return;
        }
        p pVar3 = gVar.f294785c;
        if (pVar3 != null) {
            if (z16 || iE == 2) {
                e(pVar3, tVar);
            }
        }
    }

    public static synchronized void d(p pVar) {
        g gVar;
        String str = pVar.a().f294780a;
        Map map = f294789a;
        if (map.containsKey(str)) {
            gVar = (g) map.get(str);
        } else {
            g gVar2 = new g();
            map.put(str, gVar2);
            gVar = gVar2;
        }
        int i16 = pVar.a().f294781b;
        if (i16 == 1) {
            gVar.f294784b = pVar;
        } else if (i16 == 2) {
            gVar.f294785c = pVar;
        } else if (i16 == 3) {
            gVar.f294783a = pVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(l.p r5, l.t r6) throws java.io.IOException {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "prepareTask:"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            g.b.b(r0, r2)
            java.util.Set r0 = r6.f()
            r0.add(r5)
            l.w r0 = r6.f294795a
            boolean r2 = r0.f294827h
            if (r2 != 0) goto L69
            l.e r2 = r5.a()
            java.lang.String r2 = r2.f294780a
            java.lang.String r3 = "Local"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L30
            goto L69
        L30:
            java.lang.String r0 = r0.f294825f
            java.lang.String r2 = "Https"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L65
            java.nio.channels.Selector r0 = r6.f294801g
            if (r0 != 0) goto L5b
            java.nio.channels.Selector r0 = java.nio.channels.Selector.open()     // Catch: java.lang.Exception -> L4f
            r6.f294801g = r0     // Catch: java.lang.Exception -> L4f
            java.lang.String r2 = "%s opened"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L4f
            g.b.b(r2, r0)     // Catch: java.lang.Exception -> L4f
            r0 = 1
            goto L59
        L4f:
            r0 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 3
            java.lang.String r4 = "Open selector failed"
            g.b.a(r3, r0, r4, r2)
            r0 = r1
        L59:
            if (r0 == 0) goto L65
        L5b:
            l.n r0 = r5.c(r6)
            if (r0 == 0) goto L65
            c.a.h(r0, r6, r1)
            goto L68
        L65:
            c.a.i(r5, r6)
        L68:
            return
        L69:
            c.a.i(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l.j.e(l.p, l.t):void");
    }

    public static void f(t tVar) {
        Iterator it = tVar.g().iterator();
        while (it.hasNext()) {
            if (4 == ((mb5.c) ((n) it.next())).f303810a) {
                it.remove();
            }
        }
    }

    public static kb5.f g(w wVar) throws IOException {
        int networkStack;
        long j16;
        int i16;
        kb5.f fVar;
        if (wVar == null) {
            throw new IllegalArgumentException("lookupParams".concat(" can not be null"));
        }
        g.b.d("DnsManager.lookup(%s) called", wVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f294790b;
        h hVar = (h) concurrentHashMap.get(wVar);
        if (hVar != null) {
            g.b.b("The same lookup task(for %s) is running, just wait for it", wVar);
            try {
                if (hVar.f294786a.await((long) (wVar.f294822c * 1.2f), TimeUnit.MILLISECONDS)) {
                    fVar = hVar.f294787b.f294788a;
                } else {
                    g.b.b("Await for running lookup for %s timeout", wVar);
                    fVar = new kb5.f(kb5.e.f288282g, new nb5.c(wVar.f294820a));
                }
                return fVar;
            } catch (Exception e16) {
                g.b.a(5, e16, "Await for running lookup for %s failed", wVar);
                int iElapsedRealtime = (int) (wVar.f294822c - (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (iElapsedRealtime <= 0) {
                    return new kb5.f(kb5.e.f288282g, new nb5.c(wVar.f294820a));
                }
                v vVar = new v(wVar);
                vVar.a(iElapsedRealtime);
                return g(vVar.e());
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        i iVar = new i();
        concurrentHashMap.put(wVar, new h(countDownLatch, iVar));
        l lVar = wVar.f294824e;
        String str = wVar.f294825f;
        boolean z16 = wVar.f294826g;
        t tVar = new t(wVar);
        g gVar = null;
        g gVar2 = z16 ? (g) ((ArrayMap) f294789a).get("Local") : null;
        if ("Local".equals(str)) {
            gVar2 = (g) ((ArrayMap) f294789a).get("Local");
        } else {
            gVar = (g) ((ArrayMap) f294789a).get(str);
        }
        if (c.a.s(wVar.f294830k) || (i16 = wVar.f294830k) <= 0) {
            int i17 = e.a.f217639a;
            try {
                networkStack = Jni.getNetworkStack();
            } catch (Throwable unused) {
                g.b.e("Get cur network stack failed", new Object[0]);
                networkStack = 0;
            }
            tVar.a(networkStack);
        } else {
            tVar.a(i16);
        }
        r rVar = f294791c;
        int iE = tVar.e();
        ((v.a) rVar).getClass();
        tVar.c(new v.b(iE));
        kb5.d dVarA = ((w.a) f294793e).a(lVar.getClass(), wVar.f294820a);
        tVar.b(dVarA);
        d dVar = new d();
        tVar.f294799e = dVar;
        Set setSynchronizedSet = Collections.synchronizedSet(new ArraySet());
        if (setSynchronizedSet == null) {
            throw new IllegalArgumentException("dnses".concat(" can not be null"));
        }
        tVar.f294802h = setSynchronizedSet;
        ArrayList arrayList = new ArrayList();
        tVar.f294803i = arrayList;
        try {
            if (gVar != null) {
                kb5.f fVarB = b(wVar);
                j16 = jElapsedRealtime;
                g.b.b("getResultFromCache: " + fVarB, new Object[0]);
                if (((kb5.d) fVarB.f288287e).d()) {
                    if (!((kb5.d) fVarB.f288287e).f()) {
                        iVar.f294788a = fVarB;
                        g.b.b("DnsManager lookup getResultFromCache success", new Object[0]);
                        h(tVar);
                        countDownLatch.countDown();
                        concurrentHashMap.remove(wVar);
                        g.b.b("FINALLY statMerge: %s", dVarA.e());
                        f(tVar);
                        setSynchronizedSet.clear();
                        Selector selector = tVar.f294801g;
                        if (selector != null) {
                            try {
                                selector.close();
                                g.b.b("%s closed", selector);
                            } catch (IOException e17) {
                                g.b.c("exception: %s", e17);
                            }
                        }
                        return fVarB;
                    }
                    s sVarH = tVar.h();
                    kb5.e eVar = fVarB.f288286d;
                    v.b bVar = (v.b) sVarH;
                    synchronized (bVar) {
                        String[] strArr = eVar.f288283d;
                        String[] strArr2 = eVar.f288284e;
                        if (strArr != null && strArr.length > 0) {
                            bVar.f377350f = Arrays.asList(strArr);
                        }
                        if (strArr2 != null && strArr2.length > 0) {
                            bVar.f377351g = Arrays.asList(strArr2);
                        }
                    }
                    ((ib5.c) ib5.d.f269223c).execute(new f(fVarB));
                }
                dVarA.a(tVar);
                c(gVar, tVar);
                Set set = tVar.f294802h;
                if (set == null) {
                    throw new IllegalStateException("mDnses".concat(" is not initialized yet"));
                }
                if (!set.isEmpty() && gVar2 != null) {
                    c(gVar2, tVar);
                }
            } else {
                j16 = jElapsedRealtime;
                if (gVar2 != null) {
                    c(gVar2, tVar);
                }
            }
            CountDownLatch countDownLatchA = dVar.a();
            tVar.f294800f = countDownLatchA;
            kb5.f fVarA = a(countDownLatchA, tVar, wVar, iVar, arrayList, j16);
            h(tVar);
            countDownLatch.countDown();
            concurrentHashMap.remove(wVar);
            g.b.b("FINALLY statMerge: %s", dVarA.e());
            f(tVar);
            setSynchronizedSet.clear();
            Selector selector2 = tVar.f294801g;
            if (selector2 != null) {
                try {
                    selector2.close();
                    g.b.b("%s closed", selector2);
                } catch (IOException e18) {
                    g.b.c("exception: %s", e18);
                }
            }
            return fVarA;
        } finally {
        }
    }

    public static void h(t tVar) {
        Iterator it = tVar.g().iterator();
        while (it.hasNext()) {
            mb5.c cVar = (mb5.c) ((n) it.next());
            cVar.b();
            tVar.i().b(cVar.f303812c, cVar.f303814e);
        }
    }

    public static kb5.f i(w wVar) throws IOException {
        kb5.f fVarG = g(wVar);
        g.b.b("LookupResult %s", fVarG.f288286d);
        return fVarG;
    }
}
