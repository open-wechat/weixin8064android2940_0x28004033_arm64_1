package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class zq extends com.tencent.mm.protobuf.f {
    public String A;
    public s20 B;
    public String C;
    public s20 D;
    public boolean E;
    public boolean F;
    public s20 G;
    public s20 H;

    /* renamed from: d */
    public int f416314d;

    /* renamed from: e */
    public int f416315e;

    /* renamed from: f */
    public int f416316f;

    /* renamed from: n */
    public int f416321n;

    /* renamed from: o */
    public String f416322o;

    /* renamed from: p */
    public int f416323p;

    /* renamed from: r */
    public long f416325r;

    /* renamed from: s */
    public int f416326s;

    /* renamed from: t */
    public String f416327t;

    /* renamed from: u */
    public s20 f416328u;

    /* renamed from: w */
    public s20 f416330w;

    /* renamed from: x */
    public s20 f416331x;

    /* renamed from: y */
    public s20 f416332y;

    /* renamed from: z */
    public na0 f416333z;

    /* renamed from: g */
    public LinkedList f416317g = new LinkedList();

    /* renamed from: h */
    public LinkedList f416318h = new LinkedList();

    /* renamed from: i */
    public LinkedList f416319i = new LinkedList();

    /* renamed from: m */
    public LinkedList f416320m = new LinkedList();

    /* renamed from: q */
    public LinkedList f416324q = new LinkedList();

    /* renamed from: v */
    public LinkedList f416329v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zq)) {
            return false;
        }
        zq zqVar = (zq) fVar;
        return oy0.f.a(Integer.valueOf(this.f416314d), Integer.valueOf(zqVar.f416314d)) && oy0.f.a(Integer.valueOf(this.f416315e), Integer.valueOf(zqVar.f416315e)) && oy0.f.a(Integer.valueOf(this.f416316f), Integer.valueOf(zqVar.f416316f)) && oy0.f.a(this.f416317g, zqVar.f416317g) && oy0.f.a(this.f416318h, zqVar.f416318h) && oy0.f.a(this.f416319i, zqVar.f416319i) && oy0.f.a(this.f416320m, zqVar.f416320m) && oy0.f.a(Integer.valueOf(this.f416321n), Integer.valueOf(zqVar.f416321n)) && oy0.f.a(this.f416322o, zqVar.f416322o) && oy0.f.a(Integer.valueOf(this.f416323p), Integer.valueOf(zqVar.f416323p)) && oy0.f.a(this.f416324q, zqVar.f416324q) && oy0.f.a(Long.valueOf(this.f416325r), Long.valueOf(zqVar.f416325r)) && oy0.f.a(Integer.valueOf(this.f416326s), Integer.valueOf(zqVar.f416326s)) && oy0.f.a(this.f416327t, zqVar.f416327t) && oy0.f.a(this.f416328u, zqVar.f416328u) && oy0.f.a(this.f416329v, zqVar.f416329v) && oy0.f.a(this.f416330w, zqVar.f416330w) && oy0.f.a(this.f416331x, zqVar.f416331x) && oy0.f.a(this.f416332y, zqVar.f416332y) && oy0.f.a(this.f416333z, zqVar.f416333z) && oy0.f.a(this.A, zqVar.A) && oy0.f.a(this.B, zqVar.B) && oy0.f.a(this.C, zqVar.C) && oy0.f.a(this.D, zqVar.D) && oy0.f.a(Boolean.valueOf(this.E), Boolean.valueOf(zqVar.E)) && oy0.f.a(Boolean.valueOf(this.F), Boolean.valueOf(zqVar.F)) && oy0.f.a(this.G, zqVar.G) && oy0.f.a(this.H, zqVar.H);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f416314d);
            aVar.e(2, this.f416315e);
            aVar.e(3, this.f416316f);
            aVar.g(4, 8, this.f416317g);
            aVar.g(5, 8, this.f416318h);
            aVar.g(6, 8, this.f416319i);
            aVar.g(7, 1, this.f416320m);
            aVar.e(8, this.f416321n);
            String str = this.f416322o;
            if (str != null) {
                aVar.j(9, str);
            }
            aVar.e(10, this.f416323p);
            aVar.g(11, 8, this.f416324q);
            aVar.h(12, this.f416325r);
            aVar.e(13, this.f416326s);
            String str2 = this.f416327t;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            s20 s20Var = this.f416328u;
            if (s20Var != null) {
                aVar.i(15, s20Var.computeSize());
                this.f416328u.writeFields(aVar);
            }
            aVar.g(16, 8, this.f416329v);
            s20 s20Var2 = this.f416330w;
            if (s20Var2 != null) {
                aVar.i(17, s20Var2.computeSize());
                this.f416330w.writeFields(aVar);
            }
            s20 s20Var3 = this.f416331x;
            if (s20Var3 != null) {
                aVar.i(18, s20Var3.computeSize());
                this.f416331x.writeFields(aVar);
            }
            s20 s20Var4 = this.f416332y;
            if (s20Var4 != null) {
                aVar.i(19, s20Var4.computeSize());
                this.f416332y.writeFields(aVar);
            }
            na0 na0Var = this.f416333z;
            if (na0Var != null) {
                aVar.i(20, na0Var.computeSize());
                this.f416333z.writeFields(aVar);
            }
            String str3 = this.A;
            if (str3 != null) {
                aVar.j(21, str3);
            }
            s20 s20Var5 = this.B;
            if (s20Var5 != null) {
                aVar.i(22, s20Var5.computeSize());
                this.B.writeFields(aVar);
            }
            String str4 = this.C;
            if (str4 != null) {
                aVar.j(23, str4);
            }
            s20 s20Var6 = this.D;
            if (s20Var6 != null) {
                aVar.i(24, s20Var6.computeSize());
                this.D.writeFields(aVar);
            }
            aVar.a(25, this.E);
            aVar.a(26, this.F);
            s20 s20Var7 = this.G;
            if (s20Var7 != null) {
                aVar.i(29, s20Var7.computeSize());
                this.G.writeFields(aVar);
            }
            s20 s20Var8 = this.H;
            if (s20Var8 != null) {
                aVar.i(30, s20Var8.computeSize());
                this.H.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f416314d) + 0 + gl5.a.e(2, this.f416315e) + gl5.a.e(3, this.f416316f) + gl5.a.g(4, 8, this.f416317g) + gl5.a.g(5, 8, this.f416318h) + gl5.a.g(6, 8, this.f416319i) + gl5.a.g(7, 1, this.f416320m) + gl5.a.e(8, this.f416321n);
            String str5 = this.f416322o;
            if (str5 != null) {
                iE += gl5.a.j(9, str5);
            }
            int iE2 = iE + gl5.a.e(10, this.f416323p) + gl5.a.g(11, 8, this.f416324q) + gl5.a.h(12, this.f416325r) + gl5.a.e(13, this.f416326s);
            String str6 = this.f416327t;
            if (str6 != null) {
                iE2 += gl5.a.j(14, str6);
            }
            s20 s20Var9 = this.f416328u;
            if (s20Var9 != null) {
                iE2 += gl5.a.i(15, s20Var9.computeSize());
            }
            int iG = iE2 + gl5.a.g(16, 8, this.f416329v);
            s20 s20Var10 = this.f416330w;
            if (s20Var10 != null) {
                iG += gl5.a.i(17, s20Var10.computeSize());
            }
            s20 s20Var11 = this.f416331x;
            if (s20Var11 != null) {
                iG += gl5.a.i(18, s20Var11.computeSize());
            }
            s20 s20Var12 = this.f416332y;
            if (s20Var12 != null) {
                iG += gl5.a.i(19, s20Var12.computeSize());
            }
            na0 na0Var2 = this.f416333z;
            if (na0Var2 != null) {
                iG += gl5.a.i(20, na0Var2.computeSize());
            }
            String str7 = this.A;
            if (str7 != null) {
                iG += gl5.a.j(21, str7);
            }
            s20 s20Var13 = this.B;
            if (s20Var13 != null) {
                iG += gl5.a.i(22, s20Var13.computeSize());
            }
            String str8 = this.C;
            if (str8 != null) {
                iG += gl5.a.j(23, str8);
            }
            s20 s20Var14 = this.D;
            if (s20Var14 != null) {
                iG += gl5.a.i(24, s20Var14.computeSize());
            }
            int iA = iG + gl5.a.a(25, this.E) + gl5.a.a(26, this.F);
            s20 s20Var15 = this.G;
            if (s20Var15 != null) {
                iA += gl5.a.i(29, s20Var15.computeSize());
            }
            s20 s20Var16 = this.H;
            return s20Var16 != null ? iA + gl5.a.i(30, s20Var16.computeSize()) : iA;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f416317g.clear();
            this.f416318h.clear();
            this.f416319i.clear();
            this.f416320m.clear();
            this.f416324q.clear();
            this.f416329v.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        zq zqVar = (zq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zqVar.f416314d = aVar3.g(iIntValue);
                return 0;
            case 2:
                zqVar.f416315e = aVar3.g(iIntValue);
                return 0;
            case 3:
                zqVar.f416316f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ts tsVar = new ts();
                    if (bArr2 != null && bArr2.length > 0) {
                        tsVar.parseFrom(bArr2);
                    }
                    zqVar.f416317g.add(tsVar);
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ts tsVar2 = new ts();
                    if (bArr3 != null && bArr3.length > 0) {
                        tsVar2.parseFrom(bArr3);
                    }
                    zqVar.f416318h.add(tsVar2);
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    ts tsVar3 = new ts();
                    if (bArr4 != null && bArr4.length > 0) {
                        tsVar3.parseFrom(bArr4);
                    }
                    zqVar.f416319i.add(tsVar3);
                }
                return 0;
            case 7:
                zqVar.f416320m.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                zqVar.f416321n = aVar3.g(iIntValue);
                return 0;
            case 9:
                zqVar.f416322o = aVar3.k(iIntValue);
                return 0;
            case 10:
                zqVar.f416323p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    s20 s20Var17 = new s20();
                    if (bArr5 != null && bArr5.length > 0) {
                        s20Var17.parseFrom(bArr5);
                    }
                    zqVar.f416324q.add(s20Var17);
                }
                return 0;
            case 12:
                zqVar.f416325r = aVar3.i(iIntValue);
                return 0;
            case 13:
                zqVar.f416326s = aVar3.g(iIntValue);
                return 0;
            case 14:
                zqVar.f416327t = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    s20 s20Var18 = new s20();
                    if (bArr6 != null && bArr6.length > 0) {
                        s20Var18.parseFrom(bArr6);
                    }
                    zqVar.f416328u = s20Var18;
                }
                return 0;
            case 16:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    s1 s1Var = new s1();
                    if (bArr7 != null && bArr7.length > 0) {
                        s1Var.parseFrom(bArr7);
                    }
                    zqVar.f416329v.add(s1Var);
                }
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    s20 s20Var19 = new s20();
                    if (bArr8 != null && bArr8.length > 0) {
                        s20Var19.parseFrom(bArr8);
                    }
                    zqVar.f416330w = s20Var19;
                }
                return 0;
            case 18:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    s20 s20Var20 = new s20();
                    if (bArr9 != null && bArr9.length > 0) {
                        s20Var20.parseFrom(bArr9);
                    }
                    zqVar.f416331x = s20Var20;
                }
                return 0;
            case 19:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i37);
                    s20 s20Var21 = new s20();
                    if (bArr10 != null && bArr10.length > 0) {
                        s20Var21.parseFrom(bArr10);
                    }
                    zqVar.f416332y = s20Var21;
                }
                return 0;
            case 20:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i38);
                    na0 na0Var3 = new na0();
                    if (bArr11 != null && bArr11.length > 0) {
                        na0Var3.parseFrom(bArr11);
                    }
                    zqVar.f416333z = na0Var3;
                }
                return 0;
            case 21:
                zqVar.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i39);
                    s20 s20Var22 = new s20();
                    if (bArr12 != null && bArr12.length > 0) {
                        s20Var22.parseFrom(bArr12);
                    }
                    zqVar.B = s20Var22;
                }
                return 0;
            case 23:
                zqVar.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i46);
                    s20 s20Var23 = new s20();
                    if (bArr13 != null && bArr13.length > 0) {
                        s20Var23.parseFrom(bArr13);
                    }
                    zqVar.D = s20Var23;
                }
                return 0;
            case 25:
                zqVar.E = aVar3.c(iIntValue);
                return 0;
            case 26:
                zqVar.F = aVar3.c(iIntValue);
                return 0;
            case 27:
            case 28:
            default:
                return -1;
            case 29:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i47);
                    s20 s20Var24 = new s20();
                    if (bArr14 != null && bArr14.length > 0) {
                        s20Var24.parseFrom(bArr14);
                    }
                    zqVar.G = s20Var24;
                }
                return 0;
            case 30:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i48);
                    s20 s20Var25 = new s20();
                    if (bArr15 != null && bArr15.length > 0) {
                        s20Var25.parseFrom(bArr15);
                    }
                    zqVar.H = s20Var25;
                }
                return 0;
        }
    }
}
