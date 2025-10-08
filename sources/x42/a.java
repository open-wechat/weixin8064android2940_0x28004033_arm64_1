package x42;

import android.graphics.Point;
import android.util.SparseArray;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f419975a;

    /* renamed from: b, reason: collision with root package name */
    public int f419976b;

    /* renamed from: e, reason: collision with root package name */
    public boolean f419979e = false;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f419977c = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f419978d = new SparseArray();

    public a(int i16, int i17) {
        this.f419975a = i16;
        this.f419976b = i17;
    }

    public final void a(b bVar, Point point, int i16) {
        bVar.f419980a++;
        bVar.f419981b += point.x;
        int i17 = point.y;
        int i18 = bVar.f419982c;
        if (i17 > i18) {
            i18 = i17;
        }
        bVar.f419982c = i18;
        if (i17 == i18) {
            bVar.f419983d = i16;
        }
    }

    public void b(int i16, int i17) {
        if (g()) {
            c(i16);
            int i18 = i16 + i17;
            SparseArray sparseArray = this.f419977c;
            if (i18 > sparseArray.size()) {
                i17 = sparseArray.size() - i16;
            }
            for (int i19 = 0; i19 < i17; i19++) {
                sparseArray.remove(i16 + i19);
            }
            e();
        }
    }

    public final void c(int i16) {
        if (this.f419979e) {
            return;
        }
        int iD = d(i16);
        SparseArray sparseArray = this.f419978d;
        b bVar = (b) sparseArray.get(iD, null);
        if (bVar == null && sparseArray.size() > 0) {
            sparseArray.remove(sparseArray.size() - 1);
        }
        while (bVar != null) {
            sparseArray.remove(iD);
            iD++;
            bVar = (b) sparseArray.get(iD, null);
        }
    }

    public int d(int i16) {
        if (!g()) {
            return -1;
        }
        int i17 = 0;
        int i18 = 0;
        while (true) {
            SparseArray sparseArray = this.f419978d;
            if (i17 >= sparseArray.size()) {
                return -1;
            }
            i18 += ((b) sparseArray.get(i17)).f419980a;
            if (i18 >= i16 + 1) {
                return i17;
            }
            i17++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r11 = this;
            boolean r0 = r11.g()
            if (r0 == 0) goto La9
            boolean r0 = r11.f419979e
            if (r0 == 0) goto Lc
            goto La9
        Lc:
            r0 = 0
            r1 = r0
            r2 = r1
        Lf:
            android.util.SparseArray r3 = r11.f419978d
            int r4 = r3.size()
            if (r1 >= r4) goto L23
            java.lang.Object r3 = r3.get(r1)
            x42.b r3 = (x42.b) r3
            int r3 = r3.f419980a
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L23:
            android.util.SparseArray r1 = r11.f419977c
            int r4 = r1.size()
            if (r2 < r4) goto L2c
            r2 = -1
        L2c:
            r4 = 0
            java.lang.Object r5 = r1.get(r2, r4)
            android.graphics.Point r5 = (android.graphics.Point) r5
            int r6 = r3.size()
            boolean r7 = r11.g()
            if (r7 != 0) goto L3f
        L3d:
            r7 = r4
            goto L50
        L3f:
            int r7 = r11.d(r2)
            boolean r8 = r11.g()
            if (r8 != 0) goto L4a
            goto L3d
        L4a:
            java.lang.Object r7 = r3.get(r7, r4)
            x42.b r7 = (x42.b) r7
        L50:
            if (r7 != 0) goto L58
            x42.b r7 = new x42.b
            r7.<init>()
            goto L5c
        L58:
            int r6 = r11.d(r2)
        L5c:
            int r8 = r7.f419981b
        L5e:
            if (r5 == 0) goto La2
            int r9 = r5.x
            int r8 = r8 + r9
            r9 = 1
            int r0 = r0 + r9
            int r10 = r11.f419976b
            if (r8 > r10) goto L87
            int r10 = r11.f419975a
            if (r10 <= 0) goto L83
            if (r0 <= r10) goto L7f
            r3.put(r6, r7)
            x42.b r0 = new x42.b
            r0.<init>()
            r11.a(r0, r5, r2)
            int r6 = r6 + 1
            int r5 = r5.x
            goto L96
        L7f:
            r11.a(r7, r5, r2)
            goto L99
        L83:
            r11.a(r7, r5, r2)
            goto L99
        L87:
            r3.put(r6, r7)
            x42.b r0 = new x42.b
            r0.<init>()
            r11.a(r0, r5, r2)
            int r6 = r6 + 1
            int r5 = r5.x
        L96:
            r7 = r0
            r8 = r5
            r0 = r9
        L99:
            int r2 = r2 + 1
            java.lang.Object r5 = r1.get(r2, r4)
            android.graphics.Point r5 = (android.graphics.Point) r5
            goto L5e
        La2:
            int r0 = r7.f419980a
            if (r0 <= 0) goto La9
            r3.append(r6, r7)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x42.a.e():void");
    }

    public void f(int i16, Point point) {
        if (g()) {
            SparseArray sparseArray = this.f419977c;
            if (sparseArray.get(i16, null) == null) {
                c(i16);
                sparseArray.put(i16, point);
                e();
            } else {
                if (((Point) sparseArray.get(i16)).equals(point)) {
                    return;
                }
                c(i16);
                sparseArray.put(i16, point);
                e();
            }
        }
    }

    public boolean g() {
        return this.f419976b > 0;
    }
}
