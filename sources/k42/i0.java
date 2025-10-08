package k42;

import android.util.SparseArray;
import b32.l1;
import b32.n1;
import b32.o1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import rg0.j1;
import wq4.hh0;
import wq4.ih0;
import wq4.ms0;

/* loaded from: classes9.dex */
public final class i0 implements n1, u0 {

    /* renamed from: p */
    public static final SparseArray f286197p = new SparseArray();

    /* renamed from: q */
    public static final CopyOnWriteArraySet f286198q;

    /* renamed from: r */
    public static final HashSet f286199r;

    /* renamed from: d */
    public final ConcurrentLinkedQueue f286200d;

    /* renamed from: e */
    public a f286201e;

    /* renamed from: f */
    public int f286202f;

    /* renamed from: g */
    public int f286203g;

    /* renamed from: h */
    public final int f286204h;

    /* renamed from: i */
    public final int f286205i;

    /* renamed from: m */
    public final q3 f286206m;

    /* renamed from: n */
    public final Runnable f286207n;

    /* renamed from: o */
    public final Runnable f286208o;

    static {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.add(new m0());
        f286198q = copyOnWriteArraySet;
        f286199r = new HashSet();
    }

    public i0() {
        com.tencent.mm.app.x.INSTANCE.a(new d0(this));
        this.f286200d = new ConcurrentLinkedQueue();
        this.f286204h = 3;
        this.f286205i = i31.i.CTRL_INDEX;
        this.f286206m = new q3("finder_sync_thread", new g0(this));
        this.f286207n = new e0(this);
        this.f286208o = new h0(this);
    }

    public void b(int i16, o1 handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        SparseArray sparseArray = f286197p;
        if (((HashSet) sparseArray.get(i16)) == null) {
            sparseArray.append(i16, new HashSet());
        }
        ((HashSet) sparseArray.get(i16)).add(handler);
    }

    public final void c() {
        int i16 = this.f286203g;
        int i17 = this.f286204h;
        HashSet hashSet = f286199r;
        if (i16 >= i17) {
            m2.j("Finder.SyncExtension", "checkLoop finderAliveUI " + hashSet.size() + " sync_fail_count " + this.f286203g + " so ignore checkloop", null);
        }
        if (hashSet.size() > 0) {
            q3 q3Var = this.f286206m;
            Runnable runnable = this.f286208o;
            q3Var.removeCallbacks(runnable);
            a20 a20Var = a20.f118939a;
            q3Var.postDelayed(runnable, a20.f119238u);
        }
    }

    public void d(List cmdItemList, int i16, int i17) {
        kotlin.jvm.internal.o.g(cmdItemList, "cmdItemList");
        Iterator it = cmdItemList.iterator();
        while (it.hasNext()) {
            ms0 ms0Var = (ms0) it.next();
            Iterator it5 = f286198q.iterator();
            while (it5.hasNext()) {
                ((o1) it5.next()).e1(ms0Var, i16, i17);
            }
            HashSet hashSet = (HashSet) f286197p.get(ms0Var.getInteger(0));
            if (hashSet != null) {
                synchronized (hashSet) {
                    Iterator it6 = hashSet.iterator();
                    while (it6.hasNext()) {
                        ((o1) it6.next()).e1(ms0Var, i16, i17);
                    }
                }
            }
        }
    }

    public void e(int i16, int i17) {
        n1.a(this, i16, i17, null, null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:474:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:767:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:837:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x06a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(int r21, int r22, wq4.al2 r23, b32.m1 r24) {
        /*
            Method dump skipped, instructions count: 2050
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k42.i0.f(int, int, wq4.al2, b32.m1):void");
    }

    public long g(int i16) {
        hh0 hh0Var;
        hh0 hh0Var2;
        long j16 = 0;
        if (i16 == 24) {
            a aVar = this.f286201e;
            if (aVar != null) {
                ih0 ih0Var = aVar.f286168a;
                if (!((ih0Var == null || (hh0Var = (hh0) ih0Var.getCustom(11)) == null || hh0Var.getInteger(0) != 1) ? false : true)) {
                    aVar = null;
                }
                if (aVar != null) {
                    j16 = aVar.f286179l;
                }
            }
        } else if (i16 != 25) {
            j16 = -1;
        } else {
            a aVar2 = this.f286201e;
            if (aVar2 != null) {
                ih0 ih0Var2 = aVar2.f286168a;
                if (!((ih0Var2 == null || (hh0Var2 = (hh0) ih0Var2.getCustom(15)) == null || hh0Var2.getInteger(0) != 1) ? false : true)) {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    j16 = aVar2.f286180m;
                }
            }
        }
        m2.j("Finder.SyncExtension", "getEntranceReportTime type=" + i16 + " socialHotSpot,discovery tab sync time = " + j16, null);
        return j16;
    }

    public final boolean h(int i16) {
        String strV = j1.u().d().v(y2.USERINFO_FINDER_SYNC_MERGE_SCENE_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        Set setV0 = ph5.n0.V0(wk5.n0.b0(wk5.n0.T(wk5.n0.W(strV, "]"), "["), new String[]{","}, false, 0, 6, null));
        ArrayList arrayList = new ArrayList(ph5.d0.q(setV0, 10));
        Iterator it = setV0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        m2.j("Finder.SyncExtension", "[isMergeScene] mergeSet=" + arrayList, null);
        return arrayList.isEmpty() ^ true ? arrayList.contains(Integer.valueOf(i16)) : i16 == 13 || i16 == 14 || i16 == 15 || i16 == 16 || i16 == 17 || i16 == 18 || i16 == 19 || i16 == 20 || i16 == 22 || i16 == 23;
    }

    public void i(int i16, o1 handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        HashSet hashSet = (HashSet) f286197p.get(i16);
        if (hashSet != null) {
            hashSet.remove(handler);
        }
    }

    public final String j(int i16) {
        StringBuffer stringBuffer = new StringBuffer();
        n1.f11587f0.getClass();
        oh5.l[] lVarArr = l1.f11573b;
        for (int i17 = 0; i17 < 13; i17++) {
            oh5.l lVar = lVarArr[i17];
            if ((((Number) lVar.f319907d).intValue() & i16) != 0) {
                stringBuffer.append(((String) lVar.f319908e) + " ,");
            }
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k(int r9) {
        /*
            r8 = this;
            r0 = 24
            java.lang.String r1 = "updateEntranceReportTime type="
            java.lang.String r2 = "Finder.SyncExtension"
            r3 = 1
            r4 = 0
            r5 = 0
            if (r9 == r0) goto L5c
            r0 = 25
            if (r9 == r0) goto L12
            goto La6
        L12:
            k42.a r0 = r8.f286201e
            if (r0 == 0) goto L2e
            wq4.ih0 r6 = r0.f286168a
            if (r6 == 0) goto L2b
            r7 = 15
            com.tencent.mm.protobuf.f r6 = r6.getCustom(r7)
            wq4.hh0 r6 = (wq4.hh0) r6
            if (r6 == 0) goto L2b
            int r6 = r6.getInteger(r4)
            if (r6 != r3) goto L2b
            r4 = r3
        L2b:
            if (r4 == 0) goto L2e
            goto L2f
        L2e:
            r0 = r5
        L2f:
            if (r0 != 0) goto L32
            goto L38
        L32:
            long r6 = android.os.SystemClock.uptimeMillis()
            r0.f286180m = r6
        L38:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = " socialHotSpot,discovery tab social hot sync time = "
            r0.append(r9)
            k42.a r9 = r8.f286201e
            if (r9 == 0) goto L50
            long r6 = r9.f286180m
            java.lang.Long r9 = java.lang.Long.valueOf(r6)
            goto L51
        L50:
            r9 = r5
        L51:
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r5)
            return r3
        L5c:
            k42.a r0 = r8.f286201e
            if (r0 == 0) goto L79
            wq4.ih0 r6 = r0.f286168a
            if (r6 == 0) goto L75
            r7 = 11
            com.tencent.mm.protobuf.f r6 = r6.getCustom(r7)
            wq4.hh0 r6 = (wq4.hh0) r6
            if (r6 == 0) goto L75
            int r6 = r6.getInteger(r4)
            if (r6 != r3) goto L75
            goto L76
        L75:
            r3 = r4
        L76:
            if (r3 == 0) goto L79
            goto L7a
        L79:
            r0 = r5
        L7a:
            if (r0 != 0) goto L7d
            goto L83
        L7d:
            long r6 = android.os.SystemClock.uptimeMillis()
            r0.f286179l = r6
        L83:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = " socialHotSpot,discovery tab sync time = "
            r0.append(r9)
            k42.a r9 = r8.f286201e
            if (r9 == 0) goto L9b
            long r6 = r9.f286179l
            java.lang.Long r9 = java.lang.Long.valueOf(r6)
            goto L9c
        L9b:
            r9 = r5
        L9c:
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r5)
        La6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: k42.i0.k(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:372:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0422  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r29, int r30, java.lang.String r31, com.tencent.mm.modelbase.n1 r32) {
        /*
            Method dump skipped, instructions count: 1397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k42.i0.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
