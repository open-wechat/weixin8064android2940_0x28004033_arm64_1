package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class ab extends com.tencent.mm.protobuf.f {
    public int A;
    public nh5 B;
    public nh5 C;
    public int D;
    public nh5 E;

    /* renamed from: d */
    public int f394572d;

    /* renamed from: e */
    public lc0 f394573e;

    /* renamed from: f */
    public nh5 f394574f;

    /* renamed from: g */
    public nh5 f394575g;

    /* renamed from: h */
    public int f394576h;

    /* renamed from: i */
    public nh5 f394577i;

    /* renamed from: m */
    public xs6 f394578m;

    /* renamed from: n */
    public pz6 f394579n;

    /* renamed from: o */
    public nh5 f394580o;

    /* renamed from: p */
    public nh5 f394581p;

    /* renamed from: q */
    public String f394582q;

    /* renamed from: r */
    public nh5 f394583r;

    /* renamed from: s */
    public String f394584s;

    /* renamed from: t */
    public ft5 f394585t;

    /* renamed from: u */
    public String f394586u;

    /* renamed from: v */
    public int f394587v;

    /* renamed from: w */
    public int f394588w;

    /* renamed from: x */
    public int f394589x;

    /* renamed from: y */
    public String f394590y;

    /* renamed from: z */
    public int f394591z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ab)) {
            return false;
        }
        ab abVar = (ab) fVar;
        return oy0.f.a(Integer.valueOf(this.f394572d), Integer.valueOf(abVar.f394572d)) && oy0.f.a(this.f394573e, abVar.f394573e) && oy0.f.a(this.f394574f, abVar.f394574f) && oy0.f.a(this.f394575g, abVar.f394575g) && oy0.f.a(Integer.valueOf(this.f394576h), Integer.valueOf(abVar.f394576h)) && oy0.f.a(this.f394577i, abVar.f394577i) && oy0.f.a(this.f394578m, abVar.f394578m) && oy0.f.a(this.f394579n, abVar.f394579n) && oy0.f.a(this.f394580o, abVar.f394580o) && oy0.f.a(this.f394581p, abVar.f394581p) && oy0.f.a(this.f394582q, abVar.f394582q) && oy0.f.a(this.f394583r, abVar.f394583r) && oy0.f.a(this.f394584s, abVar.f394584s) && oy0.f.a(this.f394585t, abVar.f394585t) && oy0.f.a(this.f394586u, abVar.f394586u) && oy0.f.a(Integer.valueOf(this.f394587v), Integer.valueOf(abVar.f394587v)) && oy0.f.a(Integer.valueOf(this.f394588w), Integer.valueOf(abVar.f394588w)) && oy0.f.a(Integer.valueOf(this.f394589x), Integer.valueOf(abVar.f394589x)) && oy0.f.a(this.f394590y, abVar.f394590y) && oy0.f.a(Integer.valueOf(this.f394591z), Integer.valueOf(abVar.f394591z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(abVar.A)) && oy0.f.a(this.B, abVar.B) && oy0.f.a(this.C, abVar.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(abVar.D)) && oy0.f.a(this.E, abVar.E);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394572d);
            lc0 lc0Var = this.f394573e;
            if (lc0Var != null) {
                aVar.i(2, lc0Var.computeSize());
                this.f394573e.writeFields(aVar);
            }
            nh5 nh5Var = this.f394574f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f394574f.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f394575g;
            if (nh5Var2 != null) {
                aVar.i(4, nh5Var2.computeSize());
                this.f394575g.writeFields(aVar);
            }
            aVar.e(5, this.f394576h);
            nh5 nh5Var3 = this.f394577i;
            if (nh5Var3 != null) {
                aVar.i(6, nh5Var3.computeSize());
                this.f394577i.writeFields(aVar);
            }
            xs6 xs6Var = this.f394578m;
            if (xs6Var != null) {
                aVar.i(7, xs6Var.computeSize());
                this.f394578m.writeFields(aVar);
            }
            pz6 pz6Var = this.f394579n;
            if (pz6Var != null) {
                aVar.i(8, pz6Var.computeSize());
                this.f394579n.writeFields(aVar);
            }
            nh5 nh5Var4 = this.f394580o;
            if (nh5Var4 != null) {
                aVar.i(9, nh5Var4.computeSize());
                this.f394580o.writeFields(aVar);
            }
            nh5 nh5Var5 = this.f394581p;
            if (nh5Var5 != null) {
                aVar.i(10, nh5Var5.computeSize());
                this.f394581p.writeFields(aVar);
            }
            String str = this.f394582q;
            if (str != null) {
                aVar.j(11, str);
            }
            nh5 nh5Var6 = this.f394583r;
            if (nh5Var6 != null) {
                aVar.i(12, nh5Var6.computeSize());
                this.f394583r.writeFields(aVar);
            }
            String str2 = this.f394584s;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            ft5 ft5Var = this.f394585t;
            if (ft5Var != null) {
                aVar.i(15, ft5Var.computeSize());
                this.f394585t.writeFields(aVar);
            }
            String str3 = this.f394586u;
            if (str3 != null) {
                aVar.j(16, str3);
            }
            aVar.e(17, this.f394587v);
            aVar.e(18, this.f394588w);
            aVar.e(19, this.f394589x);
            String str4 = this.f394590y;
            if (str4 != null) {
                aVar.j(20, str4);
            }
            aVar.e(21, this.f394591z);
            aVar.e(22, this.A);
            nh5 nh5Var7 = this.B;
            if (nh5Var7 != null) {
                aVar.i(23, nh5Var7.computeSize());
                this.B.writeFields(aVar);
            }
            nh5 nh5Var8 = this.C;
            if (nh5Var8 != null) {
                aVar.i(24, nh5Var8.computeSize());
                this.C.writeFields(aVar);
            }
            aVar.e(25, this.D);
            nh5 nh5Var9 = this.E;
            if (nh5Var9 != null) {
                aVar.i(26, nh5Var9.computeSize());
                this.E.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394572d) + 0;
            lc0 lc0Var2 = this.f394573e;
            if (lc0Var2 != null) {
                iE += gl5.a.i(2, lc0Var2.computeSize());
            }
            nh5 nh5Var10 = this.f394574f;
            if (nh5Var10 != null) {
                iE += gl5.a.i(3, nh5Var10.computeSize());
            }
            nh5 nh5Var11 = this.f394575g;
            if (nh5Var11 != null) {
                iE += gl5.a.i(4, nh5Var11.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f394576h);
            nh5 nh5Var12 = this.f394577i;
            if (nh5Var12 != null) {
                iE2 += gl5.a.i(6, nh5Var12.computeSize());
            }
            xs6 xs6Var2 = this.f394578m;
            if (xs6Var2 != null) {
                iE2 += gl5.a.i(7, xs6Var2.computeSize());
            }
            pz6 pz6Var2 = this.f394579n;
            if (pz6Var2 != null) {
                iE2 += gl5.a.i(8, pz6Var2.computeSize());
            }
            nh5 nh5Var13 = this.f394580o;
            if (nh5Var13 != null) {
                iE2 += gl5.a.i(9, nh5Var13.computeSize());
            }
            nh5 nh5Var14 = this.f394581p;
            if (nh5Var14 != null) {
                iE2 += gl5.a.i(10, nh5Var14.computeSize());
            }
            String str5 = this.f394582q;
            if (str5 != null) {
                iE2 += gl5.a.j(11, str5);
            }
            nh5 nh5Var15 = this.f394583r;
            if (nh5Var15 != null) {
                iE2 += gl5.a.i(12, nh5Var15.computeSize());
            }
            String str6 = this.f394584s;
            if (str6 != null) {
                iE2 += gl5.a.j(14, str6);
            }
            ft5 ft5Var2 = this.f394585t;
            if (ft5Var2 != null) {
                iE2 += gl5.a.i(15, ft5Var2.computeSize());
            }
            String str7 = this.f394586u;
            if (str7 != null) {
                iE2 += gl5.a.j(16, str7);
            }
            int iE3 = iE2 + gl5.a.e(17, this.f394587v) + gl5.a.e(18, this.f394588w) + gl5.a.e(19, this.f394589x);
            String str8 = this.f394590y;
            if (str8 != null) {
                iE3 += gl5.a.j(20, str8);
            }
            int iE4 = iE3 + gl5.a.e(21, this.f394591z) + gl5.a.e(22, this.A);
            nh5 nh5Var16 = this.B;
            if (nh5Var16 != null) {
                iE4 += gl5.a.i(23, nh5Var16.computeSize());
            }
            nh5 nh5Var17 = this.C;
            if (nh5Var17 != null) {
                iE4 += gl5.a.i(24, nh5Var17.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(25, this.D);
            nh5 nh5Var18 = this.E;
            return nh5Var18 != null ? iE5 + gl5.a.i(26, nh5Var18.computeSize()) : iE5;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ab abVar = (ab) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                abVar.f394572d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    lc0 lc0Var3 = new lc0();
                    if (bArr != null && bArr.length > 0) {
                        lc0Var3.parseFrom(bArr);
                    }
                    abVar.f394573e = lc0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var19 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var19.b(bArr2);
                    }
                    abVar.f394574f = nh5Var19;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    nh5 nh5Var20 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var20.b(bArr3);
                    }
                    abVar.f394575g = nh5Var20;
                }
                return 0;
            case 5:
                abVar.f394576h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    nh5 nh5Var21 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var21.b(bArr4);
                    }
                    abVar.f394577i = nh5Var21;
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    xs6 xs6Var3 = new xs6();
                    if (bArr5 != null && bArr5.length > 0) {
                        xs6Var3.parseFrom(bArr5);
                    }
                    abVar.f394578m = xs6Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    pz6 pz6Var3 = new pz6();
                    if (bArr6 != null && bArr6.length > 0) {
                        pz6Var3.parseFrom(bArr6);
                    }
                    abVar.f394579n = pz6Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    nh5 nh5Var22 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var22.b(bArr7);
                    }
                    abVar.f394580o = nh5Var22;
                }
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    nh5 nh5Var23 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var23.b(bArr8);
                    }
                    abVar.f394581p = nh5Var23;
                }
                return 0;
            case 11:
                abVar.f394582q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    nh5 nh5Var24 = new nh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        nh5Var24.b(bArr9);
                    }
                    abVar.f394583r = nh5Var24;
                }
                return 0;
            case 13:
            default:
                return -1;
            case 14:
                abVar.f394584s = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    ft5 ft5Var3 = new ft5();
                    if (bArr10 != null && bArr10.length > 0) {
                        ft5Var3.parseFrom(bArr10);
                    }
                    abVar.f394585t = ft5Var3;
                }
                return 0;
            case 16:
                abVar.f394586u = aVar3.k(iIntValue);
                return 0;
            case 17:
                abVar.f394587v = aVar3.g(iIntValue);
                return 0;
            case 18:
                abVar.f394588w = aVar3.g(iIntValue);
                return 0;
            case 19:
                abVar.f394589x = aVar3.g(iIntValue);
                return 0;
            case 20:
                abVar.f394590y = aVar3.k(iIntValue);
                return 0;
            case 21:
                abVar.f394591z = aVar3.g(iIntValue);
                return 0;
            case 22:
                abVar.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    nh5 nh5Var25 = new nh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        nh5Var25.b(bArr11);
                    }
                    abVar.B = nh5Var25;
                }
                return 0;
            case 24:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    nh5 nh5Var26 = new nh5();
                    if (bArr12 != null && bArr12.length > 0) {
                        nh5Var26.b(bArr12);
                    }
                    abVar.C = nh5Var26;
                }
                return 0;
            case 25:
                abVar.D = aVar3.g(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    nh5 nh5Var27 = new nh5();
                    if (bArr13 != null && bArr13.length > 0) {
                        nh5Var27.b(bArr13);
                    }
                    abVar.E = nh5Var27;
                }
                return 0;
        }
    }
}
