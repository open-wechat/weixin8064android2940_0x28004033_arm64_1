package com.tencent.mm.ui;

import android.content.Context;
import android.util.SparseArray;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes10.dex */
public abstract class l3 extends BaseAdapter {

    /* renamed from: v */
    public static final /* synthetic */ int f195892v = 0;

    /* renamed from: d */
    public String f195893d;

    /* renamed from: e */
    public boolean f195894e;

    /* renamed from: f */
    public g3 f195895f;

    /* renamed from: g */
    public HashMap f195896g;

    /* renamed from: h */
    public Context f195897h;

    /* renamed from: i */
    public e3 f195898i;

    /* renamed from: m */
    public int f195899m;

    /* renamed from: n */
    public int f195900n;

    /* renamed from: o */
    public boolean f195901o;

    /* renamed from: p */
    public int f195902p;

    /* renamed from: q */
    public int f195903q;

    /* renamed from: r */
    public int f195904r;

    /* renamed from: s */
    public final boolean f195905s;

    /* renamed from: t */
    public final boolean f195906t;

    /* renamed from: u */
    public k3 f195907u;

    public l3(boolean z16, Context context, int i16) {
        this.f195893d = "MicroMsg.CursorDataAdapter";
        this.f195894e = true;
        this.f195899m = 1000;
        this.f195900n = 3000;
        this.f195901o = true;
        this.f195902p = 0;
        this.f195904r = 0;
        this.f195897h = context;
        this.f195905s = z16;
        this.f195903q = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CursorDataAdapter", "newCursor setPageSize %d", Integer.valueOf(i16));
    }

    public final void a(String str, boolean z16) {
        if (this.f195902p == 0) {
            return;
        }
        boolean z17 = this.f195901o;
        if (z17 || z16) {
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor cache needRefresh : needRefreshInfront :%b from : %s", Boolean.valueOf(z17), str);
            }
            v(false, true);
        }
    }

    public final void c() {
        boolean z16;
        if (this.f195905s) {
            int i16 = this.f195895f.f439830a.s() ? 1 : 2;
            int i17 = this.f195904r;
            if (i16 != i17 && i17 != 0) {
                k3 k3Var = this.f195907u;
                if (k3Var != null) {
                    synchronized (k3Var) {
                        z16 = k3Var.f195856d != 0;
                    }
                    if (z16) {
                        r(h(f()), true, false);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor change update stats  %d ", Integer.valueOf(i16));
            }
            this.f195904r = i16;
        }
    }

    public void d(boolean z16) {
        k3 k3Var;
        g3 g3Var = this.f195895f;
        if (g3Var != null) {
            g3Var.f439830a.close();
            g3Var.f439830a = null;
            this.f195895f = null;
        }
        if (z16 && (k3Var = this.f195907u) != null) {
            synchronized (k3Var) {
                com.tencent.mm.sdk.platformtools.m2.j(k3Var.f195857e.f195893d, "newcursor quit ", null);
                k3Var.b();
            }
            this.f195907u = null;
            HashMap map = this.f195896g;
            if (map != null) {
                map.clear();
                com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor closeCursor,clear events", null);
            }
        }
        this.f195902p = 0;
        this.f195904r = 0;
    }

    public abstract yu4.e f();

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f195895f == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            y(f());
            com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor createCursor last : %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        a("getcount", false);
        g3 g3Var = this.f195895f;
        if (g3Var != null) {
            return g3Var.a();
        }
        com.tencent.mm.sdk.platformtools.m2.s(this.f195893d, "[getCount] is zero!", null);
        return 0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    public abstract g3 h(yu4.e eVar);

    public abstract yu4.a j();

    public int k() {
        HashMap map = this.f195896g;
        if (map == null || map.size() == 0) {
            return 0;
        }
        return this.f195896g.containsKey(null) ? 2 : 1;
    }

    public int l(int i16) {
        yu4.e eVar;
        g3 g3Var = this.f195895f;
        if (g3Var == null || (eVar = g3Var.f439830a) == null) {
            return 0;
        }
        if (eVar instanceof yu4.g) {
            return ((yu4.g) eVar).f439815f[i16].getCount();
        }
        throw new RuntimeException("the cursor is not instanceof MergeHeapCursor ,please call getCount() instead ");
    }

    @Override // android.widget.Adapter
    /* renamed from: m */
    public yu4.a getItem(int i16) {
        if (this.f195895f == null) {
            y(f());
        }
        a("getItem", false);
        this.f195895f.f439830a.moveToPosition(i16);
        yu4.a item = this.f195895f.f439830a.getItem(i16);
        if (item != null) {
            yu4.e eVar = this.f195895f.f439830a;
            item.u();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(this.f195893d, "newcursor getItem error %d", Integer.valueOf(i16));
        }
        return item;
    }

    public yu4.a n(Object obj) {
        g3 g3Var = this.f195895f;
        if (g3Var == null) {
            return null;
        }
        return g3Var.f439830a.A1(obj);
    }

    public HashMap o() {
        g3 g3Var = this.f195895f;
        if (g3Var == null) {
            return null;
        }
        return g3Var.f439830a.W();
    }

    public SparseArray[] p() {
        SparseArray[] sparseArrayArrT1;
        g3 g3Var = this.f195895f;
        if (g3Var == null || (sparseArrayArrT1 = g3Var.f439830a.t1()) == null) {
            return null;
        }
        int length = sparseArrayArrT1.length;
        SparseArray[] sparseArrayArr = new SparseArray[length];
        for (int i16 = 0; i16 < length; i16++) {
            sparseArrayArr[i16] = new SparseArray();
            for (int i17 = 0; i17 < sparseArrayArrT1[i16].size(); i17++) {
                sparseArrayArr[i16].put(i17, sparseArrayArrT1[i16].get(i17));
            }
        }
        return sparseArrayArr;
    }

    public final void q() {
        g3 g3Var = this.f195895f;
        if (g3Var == null || g3Var.f439830a.isClosed() || this.f195896g.size() != 0) {
            z(new z2(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "events size is 0  ", null);
        }
    }

    public final void r(g3 g3Var, boolean z16, boolean z17) {
        boolean z18;
        if (z16) {
            k3 k3Var = this.f195907u;
            if (k3Var != null) {
                synchronized (k3Var) {
                    z18 = k3Var.f195856d != 0;
                }
                if (z18) {
                    k3 k3Var2 = this.f195907u;
                    synchronized (k3Var2) {
                        com.tencent.mm.sdk.platformtools.m2.j(k3Var2.f195857e.f195893d, "newcursor resetQueue ", null);
                        k3Var2.b();
                        k3Var2.c();
                    }
                }
            }
            HashMap map = this.f195896g;
            if (map != null) {
                map.clear();
            }
        }
        if (z17 && g3Var != null && !g3Var.f439831b) {
            z(new a3(this, g3Var));
        } else if (g3Var != null && g3Var.f439831b && z17) {
            ((rd5.t0) rd5.t0.f344539d).g(new d3(this, g3Var));
        } else {
            x(g3Var);
        }
    }

    public void s(Object obj, int i16) {
        t(obj, i16, null, true);
    }

    public void t(Object obj, int i16, yu4.a aVar, boolean z16) {
        boolean z17;
        if (this.f195895f == null) {
            return;
        }
        if (this.f195896g == null) {
            this.f195896g = new HashMap();
        }
        boolean zContainsKey = this.f195896g.containsKey(null);
        if (i16 == 5 || !this.f195905s || i16 == 1) {
            if (i16 != 5) {
                this.f195896g.clear();
                this.f195896g.put(null, null);
            } else if (!zContainsKey) {
                this.f195896g.put(obj, new f3(obj, i16, aVar));
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor syncHandle is true ,changeType is %d  ", Integer.valueOf(i16));
            z17 = true;
        } else {
            if (zContainsKey) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor need reset ,return ", null);
                return;
            }
            if (this.f195904r != 1) {
                this.f195896g.clear();
                this.f195896g.put(null, null);
            } else if (this.f195895f.f439830a.n0(obj) || i16 == 2) {
                HashMap map = this.f195896g;
                f3 f3Var = new f3(obj, i16, aVar);
                if (f3Var.f195456b == 2 && this.f195895f.f439830a.n0(obj)) {
                    f3Var.f195456b = 3;
                }
                f3 f3Var2 = (f3) map.get(obj);
                if (f3Var2 != null) {
                    map.remove(f3Var2);
                    int i17 = f3Var.f195456b;
                    if (i17 == 2) {
                        int i18 = f3Var2.f195456b;
                        if (i18 == 2) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor processEvent last insert, now insert, impossible", null);
                            f3Var.f195456b = 2;
                        } else if (i18 != 5) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor processEvent last update, now insert, impossible", null);
                            f3Var.f195456b = 2;
                        } else {
                            f3Var.f195456b = 3;
                        }
                    } else if (i17 != 5) {
                        int i19 = f3Var2.f195456b;
                        if (i19 == 2) {
                            f3Var.f195456b = 2;
                        } else if (i19 != 5) {
                            f3Var.f195456b = 3;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor processEvent last delete, now update, impossible", null);
                            f3Var.f195456b = 3;
                        }
                    } else {
                        int i26 = f3Var2.f195456b;
                        if (i26 != 2) {
                            if (i26 != 5) {
                                f3Var.f195456b = 5;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor processEvent last delete, now delete, impossible", null);
                                f3Var.f195456b = 5;
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor add event events size %d", Integer.valueOf(this.f195896g.size()));
                    }
                    map.put(obj, f3Var);
                } else {
                    map.put(obj, f3Var);
                }
                if (!this.f195895f.f439830a.O0(map.size())) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor events size exceed limit :size is :  %d", Integer.valueOf(map.size()));
                    map.clear();
                    map.put(null, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor add event events size %d", Integer.valueOf(this.f195896g.size()));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor event pass ", null);
            }
            z17 = false;
        }
        int iK = k();
        this.f195902p = iK;
        String str = this.f195893d;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(iK);
        objArr[1] = Boolean.valueOf(this.f195904r == 1);
        objArr[2] = Integer.valueOf(i16);
        com.tencent.mm.sdk.platformtools.m2.j(str, "newcursor refreshStatus: %d ,hasLoadedAllDataStatus %b changeType :%d ", objArr);
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor event is refresh sync ", null);
            v(true, z16);
        } else if (this.f195894e && this.f195901o) {
            v(false, z16);
        }
    }

    public abstract ArrayList u(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:118:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(boolean r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.l3.v(boolean, boolean):void");
    }

    public abstract SparseArray[] w(HashSet hashSet, SparseArray[] sparseArrayArr);

    public final void x(g3 g3Var) {
        d(false);
        this.f195895f = g3Var;
        g3Var.a();
        c();
    }

    public void y(yu4.e eVar) {
        d(true);
        g3 g3Var = this.f195895f;
        if (g3Var == null || g3Var.f439830a != eVar) {
            if (g3Var != null && !g3Var.f439830a.isClosed()) {
                g3 g3Var2 = this.f195895f;
                g3Var2.f439830a.close();
                g3Var2.f439830a = null;
                this.f195895f = null;
            }
            g3 g3VarH = h(eVar);
            this.f195895f = g3VarH;
            g3VarH.a();
            c();
            notifyDataSetChanged();
        }
    }

    public final void z(h3 h3Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        e3 e3Var = this.f195898i;
        if (e3Var != null) {
            e3Var.a(this);
        }
        if (h3Var != null) {
            h3Var.a();
        }
        notifyDataSetChanged();
        e3 e3Var2 = this.f195898i;
        if (e3Var2 != null) {
            e3Var2.b(this);
        }
        k3 k3Var = this.f195907u;
        if (k3Var != null) {
            synchronized (k3Var) {
                j3 j3Var = k3Var.f195854b;
                int i16 = j3.f195810g;
                j3Var.getClass();
                j3Var.f195811a = System.currentTimeMillis();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "newcursor update callback last :%d ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0023 A[PHI: r4
  0x0023: PHI (r4v4 int) = (r4v1 int), (r4v2 int) binds: [B:18:0x0021, B:21:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public l3(android.content.Context r4, int r5, int r6) {
        /*
            r3 = this;
            r3.<init>()
            java.lang.String r0 = "MicroMsg.CursorDataAdapter"
            r3.f195893d = r0
            r0 = 1
            r3.f195894e = r0
            r1 = 1000(0x3e8, float:1.401E-42)
            r3.f195899m = r1
            r2 = 3000(0xbb8, float:4.204E-42)
            r3.f195900n = r2
            r3.f195901o = r0
            r2 = 0
            r3.f195902p = r2
            r3.f195904r = r2
            r3.f195897h = r4
            r3.f195905s = r0
            r3.f195906t = r2
            r4 = 2000(0x7d0, float:2.803E-42)
            if (r5 <= r4) goto L25
        L23:
            r5 = r4
            goto L2a
        L25:
            r4 = 100
            if (r5 >= r4) goto L2a
            goto L23
        L2a:
            r4 = 5000(0x1388, float:7.006E-42)
            if (r6 <= r4) goto L30
            r6 = r4
            goto L33
        L30:
            if (r6 >= r1) goto L33
            r6 = r1
        L33:
            r3.f195899m = r5
            r3.f195900n = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.l3.<init>(android.content.Context, int, int):void");
    }
}
