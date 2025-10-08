package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class c implements p1 {

    /* renamed from: d */
    public final a f7658d;

    /* renamed from: a */
    public final f4.e f7655a = new f4.f(30);

    /* renamed from: b */
    public final ArrayList f7656b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f7657c = new ArrayList();

    /* renamed from: f */
    public int f7660f = 0;

    /* renamed from: e */
    public final q1 f7659e = new q1(this);

    public c(a aVar) {
        this.f7658d = aVar;
    }

    public final boolean a(int i16) {
        ArrayList arrayList = this.f7657c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            b bVar = (b) arrayList.get(i17);
            int i18 = bVar.f7643a;
            if (i18 == 8) {
                if (f(bVar.f7646d, i17 + 1) == i16) {
                    return true;
                }
            } else if (i18 == 1) {
                int i19 = bVar.f7644b;
                int i26 = bVar.f7646d + i19;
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
        ArrayList arrayList = this.f7657c;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((b2) this.f7658d).a((b) arrayList.get(i16));
        }
        l(arrayList);
        this.f7660f = 0;
    }

    public void c() {
        b();
        ArrayList arrayList = this.f7656b;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            b bVar = (b) arrayList.get(i16);
            int i17 = bVar.f7643a;
            a aVar = this.f7658d;
            if (i17 == 1) {
                b2 b2Var = (b2) aVar;
                b2Var.a(bVar);
                b2Var.c(bVar.f7644b, bVar.f7646d);
            } else if (i17 == 2) {
                b2 b2Var2 = (b2) aVar;
                b2Var2.a(bVar);
                int i18 = bVar.f7644b;
                int i19 = bVar.f7646d;
                RecyclerView recyclerView = b2Var2.f7648a;
                recyclerView.G0(i18, i19, true);
                recyclerView.B1 = true;
                recyclerView.f7594y1.f7699c += i19;
            } else if (i17 == 4) {
                b2 b2Var3 = (b2) aVar;
                b2Var3.a(bVar);
                b2Var3.b(bVar.f7644b, bVar.f7646d, bVar.f7645c);
            } else if (i17 == 8) {
                b2 b2Var4 = (b2) aVar;
                b2Var4.a(bVar);
                b2Var4.d(bVar.f7644b, bVar.f7646d);
            }
        }
        l(arrayList);
        this.f7660f = 0;
    }

    public final void d(b bVar) {
        int i16;
        int i17 = bVar.f7643a;
        if (i17 == 1 || i17 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(bVar.f7644b, i17);
        int i18 = bVar.f7644b;
        int i19 = bVar.f7643a;
        if (i19 == 2) {
            i16 = 0;
        } else {
            if (i19 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i16 = 1;
        }
        int i26 = 1;
        for (int i27 = 1; i27 < bVar.f7646d; i27++) {
            int iM2 = m(bVar.f7644b + (i16 * i27), bVar.f7643a);
            int i28 = bVar.f7643a;
            if (i28 == 2 ? iM2 == iM : i28 == 4 && iM2 == iM + 1) {
                i26++;
            } else {
                b bVarH = h(i28, iM, i26, bVar.f7645c);
                e(bVarH, i18);
                k(bVarH);
                if (bVar.f7643a == 4) {
                    i18 += i26;
                }
                i26 = 1;
                iM = iM2;
            }
        }
        Object obj = bVar.f7645c;
        k(bVar);
        if (i26 > 0) {
            b bVarH2 = h(bVar.f7643a, iM, i26, obj);
            e(bVarH2, i18);
            k(bVarH2);
        }
    }

    public void e(b bVar, int i16) {
        b2 b2Var = (b2) this.f7658d;
        b2Var.a(bVar);
        int i17 = bVar.f7643a;
        if (i17 != 2) {
            if (i17 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            b2Var.b(i16, bVar.f7646d, bVar.f7645c);
        } else {
            int i18 = bVar.f7646d;
            RecyclerView recyclerView = b2Var.f7648a;
            recyclerView.G0(i16, i18, true);
            recyclerView.B1 = true;
            recyclerView.f7594y1.f7699c += i18;
        }
    }

    public int f(int i16, int i17) {
        ArrayList arrayList = this.f7657c;
        int size = arrayList.size();
        while (i17 < size) {
            b bVar = (b) arrayList.get(i17);
            int i18 = bVar.f7643a;
            if (i18 == 8) {
                int i19 = bVar.f7644b;
                if (i19 == i16) {
                    i16 = bVar.f7646d;
                } else {
                    if (i19 < i16) {
                        i16--;
                    }
                    if (bVar.f7646d <= i16) {
                        i16++;
                    }
                }
            } else {
                int i26 = bVar.f7644b;
                if (i26 > i16) {
                    continue;
                } else if (i18 == 2) {
                    int i27 = bVar.f7646d;
                    if (i16 < i26 + i27) {
                        return -1;
                    }
                    i16 -= i27;
                } else if (i18 == 1) {
                    i16 += bVar.f7646d;
                }
            }
            i17++;
        }
        return i16;
    }

    public boolean g() {
        return this.f7656b.size() > 0;
    }

    public b h(int i16, int i17, int i18, Object obj) {
        b bVar = (b) ((f4.f) this.f7655a).a();
        if (bVar == null) {
            return new b(i16, i17, i18, obj);
        }
        bVar.f7643a = i16;
        bVar.f7644b = i17;
        bVar.f7646d = i18;
        bVar.f7645c = obj;
        return bVar;
    }

    public final void i(b bVar) {
        this.f7657c.add(bVar);
        int i16 = bVar.f7643a;
        a aVar = this.f7658d;
        if (i16 == 1) {
            ((b2) aVar).c(bVar.f7644b, bVar.f7646d);
            return;
        }
        if (i16 == 2) {
            int i17 = bVar.f7644b;
            int i18 = bVar.f7646d;
            RecyclerView recyclerView = ((b2) aVar).f7648a;
            recyclerView.G0(i17, i18, false);
            recyclerView.B1 = true;
            return;
        }
        if (i16 == 4) {
            ((b2) aVar).b(bVar.f7644b, bVar.f7646d, bVar.f7645c);
        } else if (i16 == 8) {
            ((b2) aVar).d(bVar.f7644b, bVar.f7646d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x011f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0009 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() {
        /*
            Method dump skipped, instructions count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.c.j():void");
    }

    public void k(b bVar) {
        bVar.f7645c = null;
        ((f4.f) this.f7655a).b(bVar);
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
        ArrayList arrayList = this.f7657c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = (b) arrayList.get(size);
            int i26 = bVar.f7643a;
            if (i26 == 8) {
                int i27 = bVar.f7644b;
                int i28 = bVar.f7646d;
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
                            bVar.f7644b = i27 + 1;
                            bVar.f7646d = i28 + 1;
                        } else if (i17 == 2) {
                            bVar.f7644b = i27 - 1;
                            bVar.f7646d = i28 - 1;
                        }
                    }
                } else if (i19 == i27) {
                    if (i17 == 1) {
                        bVar.f7646d = i28 + 1;
                    } else if (i17 == 2) {
                        bVar.f7646d = i28 - 1;
                    }
                    i16++;
                } else {
                    if (i17 == 1) {
                        bVar.f7644b = i27 + 1;
                    } else if (i17 == 2) {
                        bVar.f7644b = i27 - 1;
                    }
                    i16--;
                }
            } else {
                int i29 = bVar.f7644b;
                if (i29 <= i16) {
                    if (i26 == 1) {
                        i16 -= bVar.f7646d;
                    } else if (i26 == 2) {
                        i16 += bVar.f7646d;
                    }
                } else if (i17 == 1) {
                    bVar.f7644b = i29 + 1;
                } else if (i17 == 2) {
                    bVar.f7644b = i29 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) arrayList.get(size2);
            if (bVar2.f7643a == 8) {
                int i36 = bVar2.f7646d;
                if (i36 == bVar2.f7644b || i36 < 0) {
                    arrayList.remove(size2);
                    k(bVar2);
                }
            } else if (bVar2.f7646d <= 0) {
                arrayList.remove(size2);
                k(bVar2);
            }
        }
        return i16;
    }
}
