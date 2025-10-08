package com.tencent.mm.xcompat.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class c implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public final a f201093d;

    /* renamed from: a, reason: collision with root package name */
    public final f4.e f201090a = new f4.f(30);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f201091b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f201092c = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public int f201095f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final h0 f201094e = new h0(this);

    public c(a aVar) {
        this.f201093d = aVar;
    }

    public final boolean a(int i16) {
        ArrayList arrayList = this.f201092c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            b bVar = (b) arrayList.get(i17);
            int i18 = bVar.f201075a;
            if (i18 == 8) {
                if (f(bVar.f201078d, i17 + 1) == i16) {
                    return true;
                }
            } else if (i18 == 1) {
                int i19 = bVar.f201076b;
                int i26 = bVar.f201078d + i19;
                while (i19 < i26) {
                    if (f(i19, i17 + 1) == i16) {
                        return true;
                    }
                    i19++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void b() {
        ArrayList arrayList = this.f201092c;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((s0) this.f201093d).a((b) arrayList.get(i16));
        }
        l(arrayList);
        this.f201095f = 0;
    }

    public void c() {
        b();
        ArrayList arrayList = this.f201091b;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            b bVar = (b) arrayList.get(i16);
            int i17 = bVar.f201075a;
            a aVar = this.f201093d;
            if (i17 == 1) {
                s0 s0Var = (s0) aVar;
                s0Var.a(bVar);
                s0Var.d(bVar.f201076b, bVar.f201078d);
            } else if (i17 == 2) {
                s0 s0Var2 = (s0) aVar;
                s0Var2.a(bVar);
                int i18 = bVar.f201076b;
                int i19 = bVar.f201078d;
                RecyclerView recyclerView = s0Var2.f201253a;
                recyclerView.O(i18, i19, true);
                recyclerView.B1 = true;
                recyclerView.f201044y1.f201270c += i19;
            } else if (i17 == 4) {
                s0 s0Var3 = (s0) aVar;
                s0Var3.a(bVar);
                s0Var3.c(bVar.f201076b, bVar.f201078d, bVar.f201077c);
            } else if (i17 == 8) {
                s0 s0Var4 = (s0) aVar;
                s0Var4.a(bVar);
                s0Var4.e(bVar.f201076b, bVar.f201078d);
            }
        }
        l(arrayList);
        this.f201095f = 0;
    }

    public final void d(b bVar) {
        int i16;
        int i17 = bVar.f201075a;
        if (i17 == 1 || i17 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(bVar.f201076b, i17);
        int i18 = bVar.f201076b;
        int i19 = bVar.f201075a;
        if (i19 == 2) {
            i16 = 0;
        } else {
            if (i19 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i16 = 1;
        }
        int i26 = 1;
        for (int i27 = 1; i27 < bVar.f201078d; i27++) {
            int iM2 = m(bVar.f201076b + (i16 * i27), bVar.f201075a);
            int i28 = bVar.f201075a;
            if (i28 == 2 ? iM2 == iM : i28 == 4 && iM2 == iM + 1) {
                i26++;
            } else {
                b bVarH = h(i28, iM, i26, bVar.f201077c);
                e(bVarH, i18);
                k(bVarH);
                if (bVar.f201075a == 4) {
                    i18 += i26;
                }
                i26 = 1;
                iM = iM2;
            }
        }
        Object obj = bVar.f201077c;
        k(bVar);
        if (i26 > 0) {
            b bVarH2 = h(bVar.f201075a, iM, i26, obj);
            e(bVarH2, i18);
            k(bVarH2);
        }
    }

    public void e(b bVar, int i16) {
        s0 s0Var = (s0) this.f201093d;
        s0Var.a(bVar);
        int i17 = bVar.f201075a;
        if (i17 != 2) {
            if (i17 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            s0Var.c(i16, bVar.f201078d, bVar.f201077c);
        } else {
            int i18 = bVar.f201078d;
            RecyclerView recyclerView = s0Var.f201253a;
            recyclerView.O(i16, i18, true);
            recyclerView.B1 = true;
            recyclerView.f201044y1.f201270c += i18;
        }
    }

    public int f(int i16, int i17) {
        ArrayList arrayList = this.f201092c;
        int size = arrayList.size();
        while (i17 < size) {
            b bVar = (b) arrayList.get(i17);
            int i18 = bVar.f201075a;
            if (i18 == 8) {
                int i19 = bVar.f201076b;
                if (i19 == i16) {
                    i16 = bVar.f201078d;
                } else {
                    if (i19 < i16) {
                        i16--;
                    }
                    if (bVar.f201078d <= i16) {
                        i16++;
                    }
                }
            } else {
                int i26 = bVar.f201076b;
                if (i26 > i16) {
                    continue;
                } else if (i18 == 2) {
                    int i27 = bVar.f201078d;
                    if (i16 < i26 + i27) {
                        return -1;
                    }
                    i16 -= i27;
                } else if (i18 == 1) {
                    i16 += bVar.f201078d;
                }
            }
            i17++;
        }
        return i16;
    }

    public boolean g() {
        return this.f201091b.size() > 0;
    }

    public b h(int i16, int i17, int i18, Object obj) {
        b bVar = (b) ((f4.f) this.f201090a).a();
        if (bVar == null) {
            return new b(i16, i17, i18, obj);
        }
        bVar.f201075a = i16;
        bVar.f201076b = i17;
        bVar.f201078d = i18;
        bVar.f201077c = obj;
        return bVar;
    }

    public final void i(b bVar) {
        this.f201092c.add(bVar);
        int i16 = bVar.f201075a;
        a aVar = this.f201093d;
        if (i16 == 1) {
            ((s0) aVar).d(bVar.f201076b, bVar.f201078d);
            return;
        }
        if (i16 == 2) {
            int i17 = bVar.f201076b;
            int i18 = bVar.f201078d;
            RecyclerView recyclerView = ((s0) aVar).f201253a;
            recyclerView.O(i17, i18, false);
            recyclerView.B1 = true;
            return;
        }
        if (i16 == 4) {
            ((s0) aVar).c(bVar.f201076b, bVar.f201078d, bVar.f201077c);
        } else if (i16 == 8) {
            ((s0) aVar).e(bVar.f201076b, bVar.f201078d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x011f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.c.j():void");
    }

    public void k(b bVar) {
        bVar.f201077c = null;
        ((f4.f) this.f201090a).b(bVar);
    }

    public void l(List list) {
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            k((b) list.get(i16));
        }
        list.clear();
    }

    public final int m(int i16, int i17) {
        int i18;
        int i19;
        ArrayList arrayList = this.f201092c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = (b) arrayList.get(size);
            int i26 = bVar.f201075a;
            if (i26 == 8) {
                int i27 = bVar.f201076b;
                int i28 = bVar.f201078d;
                if (i27 < i28) {
                    i19 = i27;
                    i18 = i28;
                } else {
                    i18 = i27;
                    i19 = i28;
                }
                if (i16 < i19 || i16 > i18) {
                    if (i16 < i27) {
                        if (i17 == 1) {
                            bVar.f201076b = i27 + 1;
                            bVar.f201078d = i28 + 1;
                        } else if (i17 == 2) {
                            bVar.f201076b = i27 - 1;
                            bVar.f201078d = i28 - 1;
                        }
                    }
                } else if (i19 == i27) {
                    if (i17 == 1) {
                        bVar.f201078d = i28 + 1;
                    } else if (i17 == 2) {
                        bVar.f201078d = i28 - 1;
                    }
                    i16++;
                } else {
                    if (i17 == 1) {
                        bVar.f201076b = i27 + 1;
                    } else if (i17 == 2) {
                        bVar.f201076b = i27 - 1;
                    }
                    i16--;
                }
            } else {
                int i29 = bVar.f201076b;
                if (i29 <= i16) {
                    if (i26 == 1) {
                        i16 -= bVar.f201078d;
                    } else if (i26 == 2) {
                        i16 += bVar.f201078d;
                    }
                } else if (i17 == 1) {
                    bVar.f201076b = i29 + 1;
                } else if (i17 == 2) {
                    bVar.f201076b = i29 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) arrayList.get(size2);
            if (bVar2.f201075a == 8) {
                int i36 = bVar2.f201078d;
                if (i36 == bVar2.f201076b || i36 < 0) {
                    arrayList.remove(size2);
                    k(bVar2);
                }
            } else if (bVar2.f201078d <= 0) {
                arrayList.remove(size2);
                k(bVar2);
            }
        }
        return i16;
    }
}
