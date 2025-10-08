package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r50 extends com.tencent.mm.protobuf.f {
    public a96 A;
    public d06 B;
    public wm2 C;
    public String D;
    public om2 E;
    public xd0 F;
    public sv5 G;

    /* renamed from: d */
    public String f408746d;

    /* renamed from: e */
    public int f408747e;

    /* renamed from: f */
    public String f408748f;

    /* renamed from: g */
    public String f408749g;

    /* renamed from: i */
    public int f408751i;

    /* renamed from: m */
    public String f408752m;

    /* renamed from: n */
    public q64 f408753n;

    /* renamed from: o */
    public um2 f408754o;

    /* renamed from: p */
    public wm2 f408755p;

    /* renamed from: q */
    public gd f408756q;

    /* renamed from: r */
    public nm2 f408757r;

    /* renamed from: s */
    public s12 f408758s;

    /* renamed from: t */
    public l94 f408759t;

    /* renamed from: u */
    public int f408760u;

    /* renamed from: v */
    public wm2 f408761v;

    /* renamed from: w */
    public rh4 f408762w;

    /* renamed from: x */
    public vm2 f408763x;

    /* renamed from: y */
    public wm2 f408764y;

    /* renamed from: z */
    public m52 f408765z;

    /* renamed from: h */
    public LinkedList f408750h = new LinkedList();
    public LinkedList H = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r50)) {
            return false;
        }
        r50 r50Var = (r50) fVar;
        return oy0.f.a(this.f408746d, r50Var.f408746d) && oy0.f.a(Integer.valueOf(this.f408747e), Integer.valueOf(r50Var.f408747e)) && oy0.f.a(this.f408748f, r50Var.f408748f) && oy0.f.a(this.f408749g, r50Var.f408749g) && oy0.f.a(this.f408750h, r50Var.f408750h) && oy0.f.a(Integer.valueOf(this.f408751i), Integer.valueOf(r50Var.f408751i)) && oy0.f.a(this.f408752m, r50Var.f408752m) && oy0.f.a(this.f408753n, r50Var.f408753n) && oy0.f.a(this.f408754o, r50Var.f408754o) && oy0.f.a(this.f408755p, r50Var.f408755p) && oy0.f.a(this.f408756q, r50Var.f408756q) && oy0.f.a(this.f408757r, r50Var.f408757r) && oy0.f.a(this.f408758s, r50Var.f408758s) && oy0.f.a(this.f408759t, r50Var.f408759t) && oy0.f.a(Integer.valueOf(this.f408760u), Integer.valueOf(r50Var.f408760u)) && oy0.f.a(this.f408761v, r50Var.f408761v) && oy0.f.a(this.f408762w, r50Var.f408762w) && oy0.f.a(this.f408763x, r50Var.f408763x) && oy0.f.a(this.f408764y, r50Var.f408764y) && oy0.f.a(this.f408765z, r50Var.f408765z) && oy0.f.a(this.A, r50Var.A) && oy0.f.a(this.B, r50Var.B) && oy0.f.a(this.C, r50Var.C) && oy0.f.a(this.D, r50Var.D) && oy0.f.a(this.E, r50Var.E) && oy0.f.a(this.F, r50Var.F) && oy0.f.a(this.G, r50Var.G) && oy0.f.a(this.H, r50Var.H);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408746d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f408747e);
            String str2 = this.f408748f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f408749g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.g(5, 8, this.f408750h);
            aVar.e(6, this.f408751i);
            String str4 = this.f408752m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            q64 q64Var = this.f408753n;
            if (q64Var != null) {
                aVar.i(8, q64Var.computeSize());
                this.f408753n.writeFields(aVar);
            }
            um2 um2Var = this.f408754o;
            if (um2Var != null) {
                aVar.i(9, um2Var.computeSize());
                this.f408754o.writeFields(aVar);
            }
            wm2 wm2Var = this.f408755p;
            if (wm2Var != null) {
                aVar.i(10, wm2Var.computeSize());
                this.f408755p.writeFields(aVar);
            }
            gd gdVar = this.f408756q;
            if (gdVar != null) {
                aVar.i(11, gdVar.computeSize());
                this.f408756q.writeFields(aVar);
            }
            nm2 nm2Var = this.f408757r;
            if (nm2Var != null) {
                aVar.i(12, nm2Var.computeSize());
                this.f408757r.writeFields(aVar);
            }
            s12 s12Var = this.f408758s;
            if (s12Var != null) {
                aVar.i(13, s12Var.computeSize());
                this.f408758s.writeFields(aVar);
            }
            l94 l94Var = this.f408759t;
            if (l94Var != null) {
                aVar.i(14, l94Var.computeSize());
                this.f408759t.writeFields(aVar);
            }
            aVar.e(15, this.f408760u);
            wm2 wm2Var2 = this.f408761v;
            if (wm2Var2 != null) {
                aVar.i(16, wm2Var2.computeSize());
                this.f408761v.writeFields(aVar);
            }
            rh4 rh4Var = this.f408762w;
            if (rh4Var != null) {
                aVar.i(17, rh4Var.computeSize());
                this.f408762w.writeFields(aVar);
            }
            vm2 vm2Var = this.f408763x;
            if (vm2Var != null) {
                aVar.i(18, vm2Var.computeSize());
                this.f408763x.writeFields(aVar);
            }
            wm2 wm2Var3 = this.f408764y;
            if (wm2Var3 != null) {
                aVar.i(20, wm2Var3.computeSize());
                this.f408764y.writeFields(aVar);
            }
            m52 m52Var = this.f408765z;
            if (m52Var != null) {
                aVar.i(22, m52Var.computeSize());
                this.f408765z.writeFields(aVar);
            }
            a96 a96Var = this.A;
            if (a96Var != null) {
                aVar.i(30, a96Var.computeSize());
                this.A.writeFields(aVar);
            }
            d06 d06Var = this.B;
            if (d06Var != null) {
                aVar.i(31, d06Var.computeSize());
                this.B.writeFields(aVar);
            }
            wm2 wm2Var4 = this.C;
            if (wm2Var4 != null) {
                aVar.i(32, wm2Var4.computeSize());
                this.C.writeFields(aVar);
            }
            String str5 = this.D;
            if (str5 != null) {
                aVar.j(33, str5);
            }
            om2 om2Var = this.E;
            if (om2Var != null) {
                aVar.i(34, om2Var.computeSize());
                this.E.writeFields(aVar);
            }
            xd0 xd0Var = this.F;
            if (xd0Var != null) {
                aVar.i(35, xd0Var.computeSize());
                this.F.writeFields(aVar);
            }
            sv5 sv5Var = this.G;
            if (sv5Var != null) {
                aVar.i(36, sv5Var.computeSize());
                this.G.writeFields(aVar);
            }
            aVar.g(37, 8, this.H);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f408746d;
            int iJ = (str6 != null ? gl5.a.j(1, str6) + 0 : 0) + gl5.a.e(2, this.f408747e);
            String str7 = this.f408748f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f408749g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            int iG = iJ + gl5.a.g(5, 8, this.f408750h) + gl5.a.e(6, this.f408751i);
            String str9 = this.f408752m;
            if (str9 != null) {
                iG += gl5.a.j(7, str9);
            }
            q64 q64Var2 = this.f408753n;
            if (q64Var2 != null) {
                iG += gl5.a.i(8, q64Var2.computeSize());
            }
            um2 um2Var2 = this.f408754o;
            if (um2Var2 != null) {
                iG += gl5.a.i(9, um2Var2.computeSize());
            }
            wm2 wm2Var5 = this.f408755p;
            if (wm2Var5 != null) {
                iG += gl5.a.i(10, wm2Var5.computeSize());
            }
            gd gdVar2 = this.f408756q;
            if (gdVar2 != null) {
                iG += gl5.a.i(11, gdVar2.computeSize());
            }
            nm2 nm2Var2 = this.f408757r;
            if (nm2Var2 != null) {
                iG += gl5.a.i(12, nm2Var2.computeSize());
            }
            s12 s12Var2 = this.f408758s;
            if (s12Var2 != null) {
                iG += gl5.a.i(13, s12Var2.computeSize());
            }
            l94 l94Var2 = this.f408759t;
            if (l94Var2 != null) {
                iG += gl5.a.i(14, l94Var2.computeSize());
            }
            int iE = iG + gl5.a.e(15, this.f408760u);
            wm2 wm2Var6 = this.f408761v;
            if (wm2Var6 != null) {
                iE += gl5.a.i(16, wm2Var6.computeSize());
            }
            rh4 rh4Var2 = this.f408762w;
            if (rh4Var2 != null) {
                iE += gl5.a.i(17, rh4Var2.computeSize());
            }
            vm2 vm2Var2 = this.f408763x;
            if (vm2Var2 != null) {
                iE += gl5.a.i(18, vm2Var2.computeSize());
            }
            wm2 wm2Var7 = this.f408764y;
            if (wm2Var7 != null) {
                iE += gl5.a.i(20, wm2Var7.computeSize());
            }
            m52 m52Var2 = this.f408765z;
            if (m52Var2 != null) {
                iE += gl5.a.i(22, m52Var2.computeSize());
            }
            a96 a96Var2 = this.A;
            if (a96Var2 != null) {
                iE += gl5.a.i(30, a96Var2.computeSize());
            }
            d06 d06Var2 = this.B;
            if (d06Var2 != null) {
                iE += gl5.a.i(31, d06Var2.computeSize());
            }
            wm2 wm2Var8 = this.C;
            if (wm2Var8 != null) {
                iE += gl5.a.i(32, wm2Var8.computeSize());
            }
            String str10 = this.D;
            if (str10 != null) {
                iE += gl5.a.j(33, str10);
            }
            om2 om2Var2 = this.E;
            if (om2Var2 != null) {
                iE += gl5.a.i(34, om2Var2.computeSize());
            }
            xd0 xd0Var2 = this.F;
            if (xd0Var2 != null) {
                iE += gl5.a.i(35, xd0Var2.computeSize());
            }
            sv5 sv5Var2 = this.G;
            if (sv5Var2 != null) {
                iE += gl5.a.i(36, sv5Var2.computeSize());
            }
            return iE + gl5.a.g(37, 8, this.H);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408750h.clear();
            this.H.clear();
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
        r50 r50Var = (r50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 20) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                wm2 wm2Var9 = new wm2();
                if (bArr2 != null && bArr2.length > 0) {
                    wm2Var9.parseFrom(bArr2);
                }
                r50Var.f408764y = wm2Var9;
            }
            return 0;
        }
        if (iIntValue == 22) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                m52 m52Var3 = new m52();
                if (bArr3 != null && bArr3.length > 0) {
                    m52Var3.parseFrom(bArr3);
                }
                r50Var.f408765z = m52Var3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 1:
                r50Var.f408746d = aVar3.k(iIntValue);
                return 0;
            case 2:
                r50Var.f408747e = aVar3.g(iIntValue);
                return 0;
            case 3:
                r50Var.f408748f = aVar3.k(iIntValue);
                return 0;
            case 4:
                r50Var.f408749g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    q84 q84Var = new q84();
                    if (bArr4 != null && bArr4.length > 0) {
                        q84Var.parseFrom(bArr4);
                    }
                    r50Var.f408750h.add(q84Var);
                }
                return 0;
            case 6:
                r50Var.f408751i = aVar3.g(iIntValue);
                return 0;
            case 7:
                r50Var.f408752m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    q64 q64Var3 = new q64();
                    if (bArr5 != null && bArr5.length > 0) {
                        q64Var3.parseFrom(bArr5);
                    }
                    r50Var.f408753n = q64Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    um2 um2Var3 = new um2();
                    if (bArr6 != null && bArr6.length > 0) {
                        um2Var3.parseFrom(bArr6);
                    }
                    r50Var.f408754o = um2Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    wm2 wm2Var10 = new wm2();
                    if (bArr7 != null && bArr7.length > 0) {
                        wm2Var10.parseFrom(bArr7);
                    }
                    r50Var.f408755p = wm2Var10;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    gd gdVar3 = new gd();
                    if (bArr8 != null && bArr8.length > 0) {
                        gdVar3.parseFrom(bArr8);
                    }
                    r50Var.f408756q = gdVar3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    nm2 nm2Var3 = new nm2();
                    if (bArr9 != null && bArr9.length > 0) {
                        nm2Var3.parseFrom(bArr9);
                    }
                    r50Var.f408757r = nm2Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i37);
                    s12 s12Var3 = new s12();
                    if (bArr10 != null && bArr10.length > 0) {
                        s12Var3.parseFrom(bArr10);
                    }
                    r50Var.f408758s = s12Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i38);
                    l94 l94Var3 = new l94();
                    if (bArr11 != null && bArr11.length > 0) {
                        l94Var3.parseFrom(bArr11);
                    }
                    r50Var.f408759t = l94Var3;
                }
                return 0;
            case 15:
                r50Var.f408760u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i39);
                    wm2 wm2Var11 = new wm2();
                    if (bArr12 != null && bArr12.length > 0) {
                        wm2Var11.parseFrom(bArr12);
                    }
                    r50Var.f408761v = wm2Var11;
                }
                return 0;
            case 17:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i46);
                    rh4 rh4Var3 = new rh4();
                    if (bArr13 != null && bArr13.length > 0) {
                        rh4Var3.parseFrom(bArr13);
                    }
                    r50Var.f408762w = rh4Var3;
                }
                return 0;
            case 18:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i47);
                    vm2 vm2Var3 = new vm2();
                    if (bArr14 != null && bArr14.length > 0) {
                        vm2Var3.parseFrom(bArr14);
                    }
                    r50Var.f408763x = vm2Var3;
                }
                return 0;
            default:
                switch (iIntValue) {
                    case 30:
                        LinkedList linkedListJ14 = aVar3.j(iIntValue);
                        int size14 = linkedListJ14.size();
                        for (int i48 = 0; i48 < size14; i48++) {
                            byte[] bArr15 = (byte[]) linkedListJ14.get(i48);
                            a96 a96Var3 = new a96();
                            if (bArr15 != null && bArr15.length > 0) {
                                a96Var3.parseFrom(bArr15);
                            }
                            r50Var.A = a96Var3;
                        }
                        return 0;
                    case 31:
                        LinkedList linkedListJ15 = aVar3.j(iIntValue);
                        int size15 = linkedListJ15.size();
                        for (int i49 = 0; i49 < size15; i49++) {
                            byte[] bArr16 = (byte[]) linkedListJ15.get(i49);
                            d06 d06Var3 = new d06();
                            if (bArr16 != null && bArr16.length > 0) {
                                d06Var3.parseFrom(bArr16);
                            }
                            r50Var.B = d06Var3;
                        }
                        return 0;
                    case 32:
                        LinkedList linkedListJ16 = aVar3.j(iIntValue);
                        int size16 = linkedListJ16.size();
                        for (int i56 = 0; i56 < size16; i56++) {
                            byte[] bArr17 = (byte[]) linkedListJ16.get(i56);
                            wm2 wm2Var12 = new wm2();
                            if (bArr17 != null && bArr17.length > 0) {
                                wm2Var12.parseFrom(bArr17);
                            }
                            r50Var.C = wm2Var12;
                        }
                        return 0;
                    case 33:
                        r50Var.D = aVar3.k(iIntValue);
                        return 0;
                    case 34:
                        LinkedList linkedListJ17 = aVar3.j(iIntValue);
                        int size17 = linkedListJ17.size();
                        for (int i57 = 0; i57 < size17; i57++) {
                            byte[] bArr18 = (byte[]) linkedListJ17.get(i57);
                            om2 om2Var3 = new om2();
                            if (bArr18 != null && bArr18.length > 0) {
                                om2Var3.parseFrom(bArr18);
                            }
                            r50Var.E = om2Var3;
                        }
                        return 0;
                    case 35:
                        LinkedList linkedListJ18 = aVar3.j(iIntValue);
                        int size18 = linkedListJ18.size();
                        for (int i58 = 0; i58 < size18; i58++) {
                            byte[] bArr19 = (byte[]) linkedListJ18.get(i58);
                            xd0 xd0Var3 = new xd0();
                            if (bArr19 != null && bArr19.length > 0) {
                                xd0Var3.parseFrom(bArr19);
                            }
                            r50Var.F = xd0Var3;
                        }
                        return 0;
                    case 36:
                        LinkedList linkedListJ19 = aVar3.j(iIntValue);
                        int size19 = linkedListJ19.size();
                        for (int i59 = 0; i59 < size19; i59++) {
                            byte[] bArr20 = (byte[]) linkedListJ19.get(i59);
                            sv5 sv5Var3 = new sv5();
                            if (bArr20 != null && bArr20.length > 0) {
                                sv5Var3.parseFrom(bArr20);
                            }
                            r50Var.G = sv5Var3;
                        }
                        return 0;
                    case 37:
                        LinkedList linkedListJ20 = aVar3.j(iIntValue);
                        int size20 = linkedListJ20.size();
                        for (int i66 = 0; i66 < size20; i66++) {
                            byte[] bArr21 = (byte[]) linkedListJ20.get(i66);
                            yv5 yv5Var = new yv5();
                            if (bArr21 != null && bArr21.length > 0) {
                                yv5Var.parseFrom(bArr21);
                            }
                            r50Var.H.add(yv5Var);
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
