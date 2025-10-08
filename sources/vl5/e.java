package vl5;

import java.util.Arrays;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: a */
    public final bm5.k f384454a;

    /* renamed from: c */
    public boolean f384456c;

    /* renamed from: b */
    public int f384455b = Integer.MAX_VALUE;

    /* renamed from: e */
    public c[] f384458e = new c[8];

    /* renamed from: f */
    public int f384459f = 7;

    /* renamed from: g */
    public int f384460g = 0;

    /* renamed from: h */
    public int f384461h = 0;

    /* renamed from: d */
    public int f384457d = 4096;

    public e(bm5.k kVar) {
        this.f384454a = kVar;
    }

    public final int a(int i16) {
        int i17;
        int i18 = 0;
        if (i16 > 0) {
            int length = this.f384458e.length;
            while (true) {
                length--;
                i17 = this.f384459f;
                if (length < i17 || i16 <= 0) {
                    break;
                }
                int i19 = this.f384458e[length].f384436c;
                i16 -= i19;
                this.f384461h -= i19;
                this.f384460g--;
                i18++;
            }
            c[] cVarArr = this.f384458e;
            System.arraycopy(cVarArr, i17 + 1, cVarArr, i17 + 1 + i18, this.f384460g);
            c[] cVarArr2 = this.f384458e;
            int i26 = this.f384459f;
            Arrays.fill(cVarArr2, i26 + 1, i26 + 1 + i18, (Object) null);
            this.f384459f += i18;
        }
        return i18;
    }

    public final void b(c cVar) {
        int i16 = cVar.f384436c;
        int i17 = this.f384457d;
        if (i16 > i17) {
            Arrays.fill(this.f384458e, (Object) null);
            this.f384459f = this.f384458e.length - 1;
            this.f384460g = 0;
            this.f384461h = 0;
            return;
        }
        a((this.f384461h + i16) - i17);
        int i18 = this.f384460g + 1;
        c[] cVarArr = this.f384458e;
        if (i18 > cVarArr.length) {
            c[] cVarArr2 = new c[cVarArr.length * 2];
            System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
            this.f384459f = this.f384458e.length - 1;
            this.f384458e = cVarArr2;
        }
        int i19 = this.f384459f;
        this.f384459f = i19 - 1;
        this.f384458e[i19] = cVar;
        this.f384460g++;
        this.f384461h += i16;
    }

    public void c(bm5.o oVar) {
        j0.f384511d.getClass();
        long j16 = 0;
        long j17 = 0;
        for (int i16 = 0; i16 < oVar.l(); i16++) {
            j17 += j0.f384510c[oVar.o(i16) & 255];
        }
        int i17 = (int) ((j17 + 7) >> 3);
        int iL = oVar.l();
        bm5.k kVar = this.f384454a;
        if (i17 >= iL) {
            e(oVar.l(), 127, 0);
            kVar.A(oVar);
            return;
        }
        bm5.k kVar2 = new bm5.k();
        j0.f384511d.getClass();
        int i18 = 0;
        for (int i19 = 0; i19 < oVar.l(); i19++) {
            int iO = oVar.o(i19) & 255;
            int i26 = j0.f384509b[iO];
            byte b16 = j0.f384510c[iO];
            j16 = (j16 << b16) | i26;
            i18 += b16;
            while (i18 >= 8) {
                i18 -= 8;
                kVar2.e((int) (j16 >> i18));
            }
        }
        if (i18 > 0) {
            kVar2.e((int) ((j16 << (8 - i18)) | (255 >>> i18)));
        }
        bm5.o oVarT = kVar2.t();
        e(oVarT.l(), 127, 128);
        kVar.A(oVarT);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.List r14) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl5.e.d(java.util.List):void");
    }

    public void e(int i16, int i17, int i18) {
        bm5.k kVar = this.f384454a;
        if (i16 < i17) {
            kVar.E(i16 | i18);
            return;
        }
        kVar.E(i18 | i17);
        int i19 = i16 - i17;
        while (i19 >= 128) {
            kVar.E(128 | (i19 & 127));
            i19 >>>= 7;
        }
        kVar.E(i19);
    }
}
