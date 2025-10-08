package com.tencent.mm.xcompat.recyclerview.widget;

import java.util.Arrays;

/* loaded from: classes14.dex */
public class x {

    /* renamed from: a */
    public int f201308a;

    /* renamed from: b */
    public int f201309b;

    /* renamed from: c */
    public int[] f201310c;

    /* renamed from: d */
    public int f201311d;

    public void a(int i16, int i17) {
        if (i16 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i17 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i18 = this.f201311d * 2;
        int[] iArr = this.f201310c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f201310c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i18 >= iArr.length) {
            int[] iArr3 = new int[i18 * 2];
            this.f201310c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f201310c;
        iArr4[i18] = i16;
        iArr4[i18 + 1] = i17;
        this.f201311d++;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.tencent.mm.xcompat.recyclerview.widget.RecyclerView r10, boolean r11) {
        /*
            r9 = this;
            r0 = 0
            r9.f201311d = r0
            int[] r1 = r9.f201310c
            r2 = -1
            if (r1 == 0) goto Lb
            java.util.Arrays.fill(r1, r2)
        Lb:
            com.tencent.mm.xcompat.recyclerview.widget.g1 r1 = r10.f201031t
            com.tencent.mm.xcompat.recyclerview.widget.u0 r3 = r10.f201029s
            if (r3 == 0) goto Lbd
            if (r1 == 0) goto Lbd
            boolean r3 = r1.f201149g
            if (r3 == 0) goto Lbd
            r3 = 1
            if (r11 == 0) goto L5e
            com.tencent.mm.xcompat.recyclerview.widget.c r4 = r10.f201016h
            boolean r4 = r4.g()
            if (r4 != 0) goto Lae
            com.tencent.mm.xcompat.recyclerview.widget.u0 r4 = r10.f201029s
            int r4 = r4.a()
            r5 = r1
            com.tencent.mm.xcompat.recyclerview.widget.e0 r5 = (com.tencent.mm.xcompat.recyclerview.widget.e0) r5
            com.tencent.mm.xcompat.recyclerview.widget.LinearLayoutManager$SavedState r6 = r5.f201123v
            if (r6 == 0) goto L3b
            int r7 = r6.f201007d
            if (r7 < 0) goto L35
            r8 = r3
            goto L36
        L35:
            r8 = r0
        L36:
            if (r8 == 0) goto L3b
            boolean r6 = r6.f201009f
            goto L4a
        L3b:
            r5.W()
            boolean r6 = r5.f201119r
            int r7 = r5.f201121t
            if (r7 != r2) goto L4a
            if (r6 == 0) goto L49
            int r7 = r4 + (-1)
            goto L4a
        L49:
            r7 = r0
        L4a:
            if (r6 == 0) goto L4d
            goto L4e
        L4d:
            r2 = r3
        L4e:
            r3 = r0
        L4f:
            int r6 = r5.f201126y
            if (r3 >= r6) goto Lae
            if (r7 < 0) goto Lae
            if (r7 >= r4) goto Lae
            r9.a(r7, r0)
            int r7 = r7 + r2
            int r3 = r3 + 1
            goto L4f
        L5e:
            boolean r4 = r10.A
            if (r4 == 0) goto L71
            boolean r4 = r10.I
            if (r4 != 0) goto L71
            com.tencent.mm.xcompat.recyclerview.widget.c r4 = r10.f201016h
            boolean r4 = r4.g()
            if (r4 == 0) goto L6f
            goto L71
        L6f:
            r4 = r0
            goto L72
        L71:
            r4 = r3
        L72:
            if (r4 != 0) goto Lae
            int r4 = r9.f201308a
            int r5 = r9.f201309b
            r6 = r1
            com.tencent.mm.xcompat.recyclerview.widget.e0 r6 = (com.tencent.mm.xcompat.recyclerview.widget.e0) r6
            int r7 = r6.f201115n
            if (r7 != 0) goto L80
            goto L81
        L80:
            r4 = r5
        L81:
            int r5 = r6.h()
            if (r5 == 0) goto Lae
            if (r4 != 0) goto L8a
            goto Lae
        L8a:
            r6.J()
            if (r4 <= 0) goto L90
            r2 = r3
        L90:
            int r4 = java.lang.Math.abs(r4)
            com.tencent.mm.xcompat.recyclerview.widget.u1 r5 = r10.f201044y1
            r6.Z(r2, r4, r3, r5)
            com.tencent.mm.xcompat.recyclerview.widget.c0 r2 = r6.f201116o
            int r3 = r2.f201099d
            if (r3 < 0) goto Lae
            int r4 = r5.b()
            if (r3 >= r4) goto Lae
            int r2 = r2.f201102g
            int r0 = java.lang.Math.max(r0, r2)
            r9.a(r3, r0)
        Lae:
            int r0 = r9.f201311d
            int r2 = r1.f201150h
            if (r0 <= r2) goto Lbd
            r1.f201150h = r0
            r1.f201151i = r11
            com.tencent.mm.xcompat.recyclerview.widget.n1 r10 = r10.f201014f
            r10.l()
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.x.b(com.tencent.mm.xcompat.recyclerview.widget.RecyclerView, boolean):void");
    }
}
