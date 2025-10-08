package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class xf0 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public String C;
    public wf0 D;
    public zv4 E;
    public String F;
    public tr4 G;
    public int H;
    public int I;

    /* renamed from: J */
    public ag0 f414251J;

    /* renamed from: d */
    public String f414252d;

    /* renamed from: e */
    public String f414253e;

    /* renamed from: f */
    public String f414254f;

    /* renamed from: g */
    public String f414255g;

    /* renamed from: h */
    public String f414256h;

    /* renamed from: i */
    public String f414257i;

    /* renamed from: m */
    public int f414258m;

    /* renamed from: n */
    public int f414259n;

    /* renamed from: o */
    public int f414260o;

    /* renamed from: q */
    public String f414262q;

    /* renamed from: r */
    public int f414263r;

    /* renamed from: s */
    public String f414264s;

    /* renamed from: t */
    public String f414265t;

    /* renamed from: u */
    public String f414266u;

    /* renamed from: v */
    public String f414267v;

    /* renamed from: w */
    public String f414268w;

    /* renamed from: x */
    public int f414269x;

    /* renamed from: z */
    public int f414271z;

    /* renamed from: p */
    public final LinkedList f414261p = new LinkedList();

    /* renamed from: y */
    public final LinkedList f414270y = new LinkedList();

    static {
        new xf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public xf0 parseFrom(byte[] bArr) {
        return (xf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xf0)) {
            return false;
        }
        xf0 xf0Var = (xf0) fVar;
        return oy0.f.a(this.f414252d, xf0Var.f414252d) && oy0.f.a(this.f414253e, xf0Var.f414253e) && oy0.f.a(this.f414254f, xf0Var.f414254f) && oy0.f.a(this.f414255g, xf0Var.f414255g) && oy0.f.a(this.f414256h, xf0Var.f414256h) && oy0.f.a(this.f414257i, xf0Var.f414257i) && oy0.f.a(Integer.valueOf(this.f414258m), Integer.valueOf(xf0Var.f414258m)) && oy0.f.a(Integer.valueOf(this.f414259n), Integer.valueOf(xf0Var.f414259n)) && oy0.f.a(Integer.valueOf(this.f414260o), Integer.valueOf(xf0Var.f414260o)) && oy0.f.a(this.f414261p, xf0Var.f414261p) && oy0.f.a(this.f414262q, xf0Var.f414262q) && oy0.f.a(Integer.valueOf(this.f414263r), Integer.valueOf(xf0Var.f414263r)) && oy0.f.a(this.f414264s, xf0Var.f414264s) && oy0.f.a(this.f414265t, xf0Var.f414265t) && oy0.f.a(this.f414266u, xf0Var.f414266u) && oy0.f.a(this.f414267v, xf0Var.f414267v) && oy0.f.a(this.f414268w, xf0Var.f414268w) && oy0.f.a(Integer.valueOf(this.f414269x), Integer.valueOf(xf0Var.f414269x)) && oy0.f.a(this.f414270y, xf0Var.f414270y) && oy0.f.a(Integer.valueOf(this.f414271z), Integer.valueOf(xf0Var.f414271z)) && oy0.f.a(this.A, xf0Var.A) && oy0.f.a(this.B, xf0Var.B) && oy0.f.a(this.C, xf0Var.C) && oy0.f.a(this.D, xf0Var.D) && oy0.f.a(this.E, xf0Var.E) && oy0.f.a(this.F, xf0Var.F) && oy0.f.a(this.G, xf0Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(xf0Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(xf0Var.I)) && oy0.f.a(this.f414251J, xf0Var.f414251J);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414270y;
        LinkedList linkedList2 = this.f414261p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414252d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414253e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414254f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f414255g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f414256h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f414257i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f414258m);
            aVar.e(8, this.f414259n);
            aVar.e(9, this.f414260o);
            aVar.g(10, 8, linkedList2);
            String str7 = this.f414262q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            aVar.e(12, this.f414263r);
            String str8 = this.f414264s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            String str9 = this.f414265t;
            if (str9 != null) {
                aVar.j(14, str9);
            }
            String str10 = this.f414266u;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            String str11 = this.f414267v;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            String str12 = this.f414268w;
            if (str12 != null) {
                aVar.j(17, str12);
            }
            aVar.e(18, this.f414269x);
            aVar.g(19, 8, linkedList);
            aVar.e(20, this.f414271z);
            String str13 = this.A;
            if (str13 != null) {
                aVar.j(21, str13);
            }
            String str14 = this.B;
            if (str14 != null) {
                aVar.j(22, str14);
            }
            String str15 = this.C;
            if (str15 != null) {
                aVar.j(23, str15);
            }
            wf0 wf0Var = this.D;
            if (wf0Var != null) {
                aVar.i(24, wf0Var.computeSize());
                this.D.writeFields(aVar);
            }
            zv4 zv4Var = this.E;
            if (zv4Var != null) {
                aVar.i(25, zv4Var.computeSize());
                this.E.writeFields(aVar);
            }
            String str16 = this.F;
            if (str16 != null) {
                aVar.j(26, str16);
            }
            tr4 tr4Var = this.G;
            if (tr4Var != null) {
                aVar.i(27, tr4Var.computeSize());
                this.G.writeFields(aVar);
            }
            aVar.e(28, this.H);
            aVar.e(29, this.I);
            ag0 ag0Var = this.f414251J;
            if (ag0Var != null) {
                aVar.i(30, ag0Var.computeSize());
                this.f414251J.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str17 = this.f414252d;
            int iJ = str17 != null ? gl5.a.j(1, str17) + 0 : 0;
            String str18 = this.f414253e;
            if (str18 != null) {
                iJ += gl5.a.j(2, str18);
            }
            String str19 = this.f414254f;
            if (str19 != null) {
                iJ += gl5.a.j(3, str19);
            }
            String str20 = this.f414255g;
            if (str20 != null) {
                iJ += gl5.a.j(4, str20);
            }
            String str21 = this.f414256h;
            if (str21 != null) {
                iJ += gl5.a.j(5, str21);
            }
            String str22 = this.f414257i;
            if (str22 != null) {
                iJ += gl5.a.j(6, str22);
            }
            int iE = iJ + gl5.a.e(7, this.f414258m) + gl5.a.e(8, this.f414259n) + gl5.a.e(9, this.f414260o) + gl5.a.g(10, 8, linkedList2);
            String str23 = this.f414262q;
            if (str23 != null) {
                iE += gl5.a.j(11, str23);
            }
            int iE2 = iE + gl5.a.e(12, this.f414263r);
            String str24 = this.f414264s;
            if (str24 != null) {
                iE2 += gl5.a.j(13, str24);
            }
            String str25 = this.f414265t;
            if (str25 != null) {
                iE2 += gl5.a.j(14, str25);
            }
            String str26 = this.f414266u;
            if (str26 != null) {
                iE2 += gl5.a.j(15, str26);
            }
            String str27 = this.f414267v;
            if (str27 != null) {
                iE2 += gl5.a.j(16, str27);
            }
            String str28 = this.f414268w;
            if (str28 != null) {
                iE2 += gl5.a.j(17, str28);
            }
            int iE3 = iE2 + gl5.a.e(18, this.f414269x) + gl5.a.g(19, 8, linkedList) + gl5.a.e(20, this.f414271z);
            String str29 = this.A;
            if (str29 != null) {
                iE3 += gl5.a.j(21, str29);
            }
            String str30 = this.B;
            if (str30 != null) {
                iE3 += gl5.a.j(22, str30);
            }
            String str31 = this.C;
            if (str31 != null) {
                iE3 += gl5.a.j(23, str31);
            }
            wf0 wf0Var2 = this.D;
            if (wf0Var2 != null) {
                iE3 += gl5.a.i(24, wf0Var2.computeSize());
            }
            zv4 zv4Var2 = this.E;
            if (zv4Var2 != null) {
                iE3 += gl5.a.i(25, zv4Var2.computeSize());
            }
            String str32 = this.F;
            if (str32 != null) {
                iE3 += gl5.a.j(26, str32);
            }
            tr4 tr4Var2 = this.G;
            if (tr4Var2 != null) {
                iE3 += gl5.a.i(27, tr4Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(28, this.H) + gl5.a.e(29, this.I);
            ag0 ag0Var2 = this.f414251J;
            return ag0Var2 != null ? iE4 + gl5.a.i(30, ag0Var2.computeSize()) : iE4;
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f414252d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f414253e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f414254f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f414255g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f414256h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f414257i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f414258m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f414259n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f414260o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var.b(bArr);
                    }
                    linkedList2.add(oh5Var);
                }
                return 0;
            case 11:
                this.f414262q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f414263r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f414264s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f414265t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f414266u = aVar3.k(iIntValue);
                return 0;
            case 16:
                this.f414267v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f414268w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f414269x = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ur4 ur4Var = new ur4();
                    if (bArr2 != null && bArr2.length > 0) {
                        ur4Var.parseFrom(bArr2);
                    }
                    linkedList.add(ur4Var);
                }
                return 0;
            case 20:
                this.f414271z = aVar3.g(iIntValue);
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                this.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    wf0 wf0Var3 = new wf0();
                    if (bArr3 != null && bArr3.length > 0) {
                        wf0Var3.parseFrom(bArr3);
                    }
                    this.D = wf0Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    zv4 zv4Var3 = new zv4();
                    if (bArr4 != null && bArr4.length > 0) {
                        zv4Var3.parseFrom(bArr4);
                    }
                    this.E = zv4Var3;
                }
                return 0;
            case 26:
                this.F = aVar3.k(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    tr4 tr4Var3 = new tr4();
                    if (bArr5 != null && bArr5.length > 0) {
                        tr4Var3.parseFrom(bArr5);
                    }
                    this.G = tr4Var3;
                }
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                return 0;
            case 29:
                this.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ag0 ag0Var3 = new ag0();
                    if (bArr6 != null && bArr6.length > 0) {
                        ag0Var3.parseFrom(bArr6);
                    }
                    this.f414251J = ag0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
