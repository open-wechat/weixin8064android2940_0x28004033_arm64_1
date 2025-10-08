package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sz2 extends yf5 {
    public nh5 A;
    public String B;
    public nh5 C;
    public nh5 D;
    public nh5 E;
    public int F;
    public int G;
    public String I;

    /* renamed from: J */
    public String f410297J;
    public String K;

    /* renamed from: d */
    public String f410298d;

    /* renamed from: e */
    public String f410299e;

    /* renamed from: f */
    public int f410300f;

    /* renamed from: g */
    public String f410301g;

    /* renamed from: h */
    public String f410302h;

    /* renamed from: i */
    public sr3 f410303i;

    /* renamed from: m */
    public yy2 f410304m;

    /* renamed from: n */
    public String f410305n;

    /* renamed from: o */
    public String f410306o;

    /* renamed from: p */
    public int f410307p;

    /* renamed from: r */
    public String f410309r;

    /* renamed from: s */
    public String f410310s;

    /* renamed from: t */
    public String f410311t;

    /* renamed from: u */
    public z70 f410312u;

    /* renamed from: v */
    public nh5 f410313v;

    /* renamed from: w */
    public int f410314w;

    /* renamed from: y */
    public String f410316y;

    /* renamed from: z */
    public String f410317z;

    /* renamed from: q */
    public final LinkedList f410308q = new LinkedList();

    /* renamed from: x */
    public final LinkedList f410315x = new LinkedList();
    public final LinkedList H = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sz2)) {
            return false;
        }
        sz2 sz2Var = (sz2) fVar;
        return oy0.f.a(this.BaseResponse, sz2Var.BaseResponse) && oy0.f.a(this.f410298d, sz2Var.f410298d) && oy0.f.a(this.f410299e, sz2Var.f410299e) && oy0.f.a(Integer.valueOf(this.f410300f), Integer.valueOf(sz2Var.f410300f)) && oy0.f.a(this.f410301g, sz2Var.f410301g) && oy0.f.a(this.f410302h, sz2Var.f410302h) && oy0.f.a(this.f410303i, sz2Var.f410303i) && oy0.f.a(this.f410304m, sz2Var.f410304m) && oy0.f.a(this.f410305n, sz2Var.f410305n) && oy0.f.a(this.f410306o, sz2Var.f410306o) && oy0.f.a(Integer.valueOf(this.f410307p), Integer.valueOf(sz2Var.f410307p)) && oy0.f.a(this.f410308q, sz2Var.f410308q) && oy0.f.a(this.f410309r, sz2Var.f410309r) && oy0.f.a(this.f410310s, sz2Var.f410310s) && oy0.f.a(this.f410311t, sz2Var.f410311t) && oy0.f.a(this.f410312u, sz2Var.f410312u) && oy0.f.a(this.f410313v, sz2Var.f410313v) && oy0.f.a(Integer.valueOf(this.f410314w), Integer.valueOf(sz2Var.f410314w)) && oy0.f.a(this.f410315x, sz2Var.f410315x) && oy0.f.a(this.f410316y, sz2Var.f410316y) && oy0.f.a(this.f410317z, sz2Var.f410317z) && oy0.f.a(this.A, sz2Var.A) && oy0.f.a(this.B, sz2Var.B) && oy0.f.a(this.C, sz2Var.C) && oy0.f.a(this.D, sz2Var.D) && oy0.f.a(this.E, sz2Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(sz2Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(sz2Var.G)) && oy0.f.a(this.H, sz2Var.H) && oy0.f.a(this.I, sz2Var.I) && oy0.f.a(this.f410297J, sz2Var.f410297J) && oy0.f.a(this.K, sz2Var.K);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.H;
        LinkedList linkedList2 = this.f410315x;
        LinkedList linkedList3 = this.f410308q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f410298d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410299e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f410300f);
            String str3 = this.f410301g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f410302h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            sr3 sr3Var = this.f410303i;
            if (sr3Var != null) {
                aVar.i(7, sr3Var.computeSize());
                this.f410303i.writeFields(aVar);
            }
            yy2 yy2Var = this.f410304m;
            if (yy2Var != null) {
                aVar.i(8, yy2Var.computeSize());
                this.f410304m.writeFields(aVar);
            }
            String str5 = this.f410305n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f410306o;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            aVar.e(16, this.f410307p);
            aVar.g(17, 8, linkedList3);
            String str7 = this.f410309r;
            if (str7 != null) {
                aVar.j(18, str7);
            }
            String str8 = this.f410310s;
            if (str8 != null) {
                aVar.j(20, str8);
            }
            String str9 = this.f410311t;
            if (str9 != null) {
                aVar.j(21, str9);
            }
            z70 z70Var = this.f410312u;
            if (z70Var != null) {
                aVar.i(22, z70Var.computeSize());
                this.f410312u.writeFields(aVar);
            }
            nh5 nh5Var = this.f410313v;
            if (nh5Var != null) {
                aVar.i(23, nh5Var.computeSize());
                this.f410313v.writeFields(aVar);
            }
            aVar.e(24, this.f410314w);
            aVar.g(25, 8, linkedList2);
            String str10 = this.f410316y;
            if (str10 != null) {
                aVar.j(26, str10);
            }
            String str11 = this.f410317z;
            if (str11 != null) {
                aVar.j(27, str11);
            }
            nh5 nh5Var2 = this.A;
            if (nh5Var2 != null) {
                aVar.i(28, nh5Var2.computeSize());
                this.A.writeFields(aVar);
            }
            String str12 = this.B;
            if (str12 != null) {
                aVar.j(29, str12);
            }
            nh5 nh5Var3 = this.C;
            if (nh5Var3 != null) {
                aVar.i(30, nh5Var3.computeSize());
                this.C.writeFields(aVar);
            }
            nh5 nh5Var4 = this.D;
            if (nh5Var4 != null) {
                aVar.i(31, nh5Var4.computeSize());
                this.D.writeFields(aVar);
            }
            nh5 nh5Var5 = this.E;
            if (nh5Var5 != null) {
                aVar.i(32, nh5Var5.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.e(33, this.F);
            aVar.e(34, this.G);
            aVar.g(35, 8, linkedList);
            String str13 = this.I;
            if (str13 != null) {
                aVar.j(36, str13);
            }
            String str14 = this.f410297J;
            if (str14 != null) {
                aVar.j(37, str14);
            }
            String str15 = this.K;
            if (str15 != null) {
                aVar.j(38, str15);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str16 = this.f410298d;
            if (str16 != null) {
                i17 += gl5.a.j(2, str16);
            }
            String str17 = this.f410299e;
            if (str17 != null) {
                i17 += gl5.a.j(3, str17);
            }
            int iE = i17 + gl5.a.e(4, this.f410300f);
            String str18 = this.f410301g;
            if (str18 != null) {
                iE += gl5.a.j(5, str18);
            }
            String str19 = this.f410302h;
            if (str19 != null) {
                iE += gl5.a.j(6, str19);
            }
            sr3 sr3Var2 = this.f410303i;
            if (sr3Var2 != null) {
                iE += gl5.a.i(7, sr3Var2.computeSize());
            }
            yy2 yy2Var2 = this.f410304m;
            if (yy2Var2 != null) {
                iE += gl5.a.i(8, yy2Var2.computeSize());
            }
            String str20 = this.f410305n;
            if (str20 != null) {
                iE += gl5.a.j(9, str20);
            }
            String str21 = this.f410306o;
            if (str21 != null) {
                iE += gl5.a.j(15, str21);
            }
            int iE2 = iE + gl5.a.e(16, this.f410307p) + gl5.a.g(17, 8, linkedList3);
            String str22 = this.f410309r;
            if (str22 != null) {
                iE2 += gl5.a.j(18, str22);
            }
            String str23 = this.f410310s;
            if (str23 != null) {
                iE2 += gl5.a.j(20, str23);
            }
            String str24 = this.f410311t;
            if (str24 != null) {
                iE2 += gl5.a.j(21, str24);
            }
            z70 z70Var2 = this.f410312u;
            if (z70Var2 != null) {
                iE2 += gl5.a.i(22, z70Var2.computeSize());
            }
            nh5 nh5Var6 = this.f410313v;
            if (nh5Var6 != null) {
                iE2 += gl5.a.i(23, nh5Var6.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(24, this.f410314w) + gl5.a.g(25, 8, linkedList2);
            String str25 = this.f410316y;
            if (str25 != null) {
                iE3 += gl5.a.j(26, str25);
            }
            String str26 = this.f410317z;
            if (str26 != null) {
                iE3 += gl5.a.j(27, str26);
            }
            nh5 nh5Var7 = this.A;
            if (nh5Var7 != null) {
                iE3 += gl5.a.i(28, nh5Var7.computeSize());
            }
            String str27 = this.B;
            if (str27 != null) {
                iE3 += gl5.a.j(29, str27);
            }
            nh5 nh5Var8 = this.C;
            if (nh5Var8 != null) {
                iE3 += gl5.a.i(30, nh5Var8.computeSize());
            }
            nh5 nh5Var9 = this.D;
            if (nh5Var9 != null) {
                iE3 += gl5.a.i(31, nh5Var9.computeSize());
            }
            nh5 nh5Var10 = this.E;
            if (nh5Var10 != null) {
                iE3 += gl5.a.i(32, nh5Var10.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(33, this.F) + gl5.a.e(34, this.G) + gl5.a.g(35, 8, linkedList);
            String str28 = this.I;
            if (str28 != null) {
                iE4 += gl5.a.j(36, str28);
            }
            String str29 = this.f410297J;
            if (str29 != null) {
                iE4 += gl5.a.j(37, str29);
            }
            String str30 = this.K;
            return str30 != null ? iE4 + gl5.a.j(38, str30) : iE4;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
        sz2 sz2Var = (sz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    sz2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                sz2Var.f410298d = aVar3.k(iIntValue);
                return 0;
            case 3:
                sz2Var.f410299e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sz2Var.f410300f = aVar3.g(iIntValue);
                return 0;
            case 5:
                sz2Var.f410301g = aVar3.k(iIntValue);
                return 0;
            case 6:
                sz2Var.f410302h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    sr3 sr3Var3 = new sr3();
                    if (bArr3 != null && bArr3.length > 0) {
                        sr3Var3.parseFrom(bArr3);
                    }
                    sz2Var.f410303i = sr3Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    yy2 yy2Var3 = new yy2();
                    if (bArr4 != null && bArr4.length > 0) {
                        yy2Var3.parseFrom(bArr4);
                    }
                    sz2Var.f410304m = yy2Var3;
                }
                return 0;
            case 9:
                sz2Var.f410305n = aVar3.k(iIntValue);
                return 0;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 19:
            default:
                return -1;
            case 15:
                sz2Var.f410306o = aVar3.k(iIntValue);
                return 0;
            case 16:
                sz2Var.f410307p = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    vk vkVar = new vk();
                    if (bArr5 != null && bArr5.length > 0) {
                        vkVar.parseFrom(bArr5);
                    }
                    sz2Var.f410308q.add(vkVar);
                }
                return 0;
            case 18:
                sz2Var.f410309r = aVar3.k(iIntValue);
                return 0;
            case 20:
                sz2Var.f410310s = aVar3.k(iIntValue);
                return 0;
            case 21:
                sz2Var.f410311t = aVar3.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    z70 z70Var3 = new z70();
                    if (bArr6 != null && bArr6.length > 0) {
                        z70Var3.parseFrom(bArr6);
                    }
                    sz2Var.f410312u = z70Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var11 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var11.b(bArr7);
                    }
                    sz2Var.f410313v = nh5Var11;
                }
                return 0;
            case 24:
                sz2Var.f410314w = aVar3.g(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    wn3 wn3Var = new wn3();
                    if (bArr8 != null && bArr8.length > 0) {
                        wn3Var.parseFrom(bArr8);
                    }
                    sz2Var.f410315x.add(wn3Var);
                }
                return 0;
            case 26:
                sz2Var.f410316y = aVar3.k(iIntValue);
                return 0;
            case 27:
                sz2Var.f410317z = aVar3.k(iIntValue);
                return 0;
            case 28:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    nh5 nh5Var12 = new nh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        nh5Var12.b(bArr9);
                    }
                    sz2Var.A = nh5Var12;
                }
                return 0;
            case 29:
                sz2Var.B = aVar3.k(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    nh5 nh5Var13 = new nh5();
                    if (bArr10 != null && bArr10.length > 0) {
                        nh5Var13.b(bArr10);
                    }
                    sz2Var.C = nh5Var13;
                }
                return 0;
            case 31:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    nh5 nh5Var14 = new nh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        nh5Var14.b(bArr11);
                    }
                    sz2Var.D = nh5Var14;
                }
                return 0;
            case 32:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    nh5 nh5Var15 = new nh5();
                    if (bArr12 != null && bArr12.length > 0) {
                        nh5Var15.b(bArr12);
                    }
                    sz2Var.E = nh5Var15;
                }
                return 0;
            case 33:
                sz2Var.F = aVar3.g(iIntValue);
                return 0;
            case 34:
                sz2Var.G = aVar3.g(iIntValue);
                return 0;
            case 35:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    cc5 cc5Var = new cc5();
                    if (bArr13 != null && bArr13.length > 0) {
                        cc5Var.parseFrom(bArr13);
                    }
                    sz2Var.H.add(cc5Var);
                }
                return 0;
            case 36:
                sz2Var.I = aVar3.k(iIntValue);
                return 0;
            case 37:
                sz2Var.f410297J = aVar3.k(iIntValue);
                return 0;
            case 38:
                sz2Var.K = aVar3.k(iIntValue);
                return 0;
        }
    }
}
