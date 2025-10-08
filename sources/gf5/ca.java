package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ca extends com.tencent.mm.protobuf.f {
    public y9 A;
    public int B;
    public String D;
    public aa E;
    public da F;
    public ba G;
    public int H;
    public String I;

    /* renamed from: J */
    public ea f238879J;
    public z9 K;

    /* renamed from: d */
    public long f238880d;

    /* renamed from: e */
    public f9 f238881e;

    /* renamed from: f */
    public String f238882f;

    /* renamed from: g */
    public String f238883g;

    /* renamed from: h */
    public int f238884h;

    /* renamed from: i */
    public String f238885i;

    /* renamed from: m */
    public long f238886m;

    /* renamed from: n */
    public int f238887n;

    /* renamed from: o */
    public int f238888o;

    /* renamed from: p */
    public String f238889p;

    /* renamed from: q */
    public String f238890q;

    /* renamed from: r */
    public String f238891r;

    /* renamed from: s */
    public int f238892s;

    /* renamed from: t */
    public long f238893t;

    /* renamed from: u */
    public int f238894u;

    /* renamed from: v */
    public xd f238895v;

    /* renamed from: w */
    public wr f238896w;

    /* renamed from: x */
    public long f238897x;

    /* renamed from: y */
    public fa f238898y;

    /* renamed from: z */
    public xd f238899z;
    public final LinkedList C = new LinkedList();
    public final boolean[] L = new boolean[32];

    static {
        new ca();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ca parseFrom(byte[] bArr) {
        return (ca) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ca)) {
            return false;
        }
        ca caVar = (ca) fVar;
        return oy0.f.a(Long.valueOf(this.f238880d), Long.valueOf(caVar.f238880d)) && oy0.f.a(this.f238881e, caVar.f238881e) && oy0.f.a(this.f238882f, caVar.f238882f) && oy0.f.a(this.f238883g, caVar.f238883g) && oy0.f.a(Integer.valueOf(this.f238884h), Integer.valueOf(caVar.f238884h)) && oy0.f.a(this.f238885i, caVar.f238885i) && oy0.f.a(Long.valueOf(this.f238886m), Long.valueOf(caVar.f238886m)) && oy0.f.a(Integer.valueOf(this.f238887n), Integer.valueOf(caVar.f238887n)) && oy0.f.a(Integer.valueOf(this.f238888o), Integer.valueOf(caVar.f238888o)) && oy0.f.a(this.f238889p, caVar.f238889p) && oy0.f.a(this.f238890q, caVar.f238890q) && oy0.f.a(this.f238891r, caVar.f238891r) && oy0.f.a(Integer.valueOf(this.f238892s), Integer.valueOf(caVar.f238892s)) && oy0.f.a(Long.valueOf(this.f238893t), Long.valueOf(caVar.f238893t)) && oy0.f.a(Integer.valueOf(this.f238894u), Integer.valueOf(caVar.f238894u)) && oy0.f.a(this.f238895v, caVar.f238895v) && oy0.f.a(this.f238896w, caVar.f238896w) && oy0.f.a(Long.valueOf(this.f238897x), Long.valueOf(caVar.f238897x)) && oy0.f.a(this.f238898y, caVar.f238898y) && oy0.f.a(this.f238899z, caVar.f238899z) && oy0.f.a(this.A, caVar.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(caVar.B)) && oy0.f.a(this.C, caVar.C) && oy0.f.a(this.D, caVar.D) && oy0.f.a(this.E, caVar.E) && oy0.f.a(this.F, caVar.F) && oy0.f.a(this.G, caVar.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(caVar.H)) && oy0.f.a(this.I, caVar.I) && oy0.f.a(this.f238879J, caVar.f238879J) && oy0.f.a(this.K, caVar.K);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ca();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.L;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238880d);
            }
            f9 f9Var = this.f238881e;
            if (f9Var != null && zArr[2]) {
                aVar.i(2, f9Var.computeSize());
                this.f238881e.writeFields(aVar);
            }
            String str = this.f238882f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f238883g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f238884h);
            }
            String str3 = this.f238885i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            if (zArr[7]) {
                aVar.h(7, this.f238886m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f238887n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f238888o);
            }
            String str4 = this.f238889p;
            if (str4 != null && zArr[10]) {
                aVar.j(10, str4);
            }
            String str5 = this.f238890q;
            if (str5 != null && zArr[11]) {
                aVar.j(11, str5);
            }
            String str6 = this.f238891r;
            if (str6 != null && zArr[12]) {
                aVar.j(12, str6);
            }
            if (zArr[13]) {
                aVar.e(13, this.f238892s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f238893t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f238894u);
            }
            xd xdVar = this.f238895v;
            if (xdVar != null && zArr[16]) {
                aVar.i(16, xdVar.computeSize());
                this.f238895v.writeFields(aVar);
            }
            wr wrVar = this.f238896w;
            if (wrVar != null && zArr[17]) {
                aVar.i(17, wrVar.computeSize());
                this.f238896w.writeFields(aVar);
            }
            if (zArr[18]) {
                aVar.h(18, this.f238897x);
            }
            fa faVar = this.f238898y;
            if (faVar != null && zArr[19]) {
                aVar.i(19, faVar.computeSize());
                this.f238898y.writeFields(aVar);
            }
            xd xdVar2 = this.f238899z;
            if (xdVar2 != null && zArr[20]) {
                aVar.i(20, xdVar2.computeSize());
                this.f238899z.writeFields(aVar);
            }
            y9 y9Var = this.A;
            if (y9Var != null && zArr[21]) {
                aVar.i(21, y9Var.computeSize());
                this.A.writeFields(aVar);
            }
            if (zArr[22]) {
                aVar.e(22, this.B);
            }
            aVar.g(23, 8, this.C);
            String str7 = this.D;
            if (str7 != null && zArr[24]) {
                aVar.j(24, str7);
            }
            aa aaVar = this.E;
            if (aaVar != null && zArr[25]) {
                aVar.i(25, aaVar.computeSize());
                this.E.writeFields(aVar);
            }
            da daVar = this.F;
            if (daVar != null && zArr[26]) {
                aVar.i(26, daVar.computeSize());
                this.F.writeFields(aVar);
            }
            ba baVar = this.G;
            if (baVar != null && zArr[27]) {
                aVar.i(27, baVar.computeSize());
                this.G.writeFields(aVar);
            }
            if (zArr[28]) {
                aVar.e(28, this.H);
            }
            String str8 = this.I;
            if (str8 != null && zArr[29]) {
                aVar.j(29, str8);
            }
            ea eaVar = this.f238879J;
            if (eaVar != null && zArr[30]) {
                aVar.i(30, eaVar.computeSize());
                this.f238879J.writeFields(aVar);
            }
            z9 z9Var = this.K;
            if (z9Var != null && zArr[31]) {
                aVar.i(31, z9Var.computeSize());
                this.K.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f238880d) + 0 : 0;
            f9 f9Var2 = this.f238881e;
            if (f9Var2 != null && zArr[2]) {
                iH += gl5.a.i(2, f9Var2.computeSize());
            }
            String str9 = this.f238882f;
            if (str9 != null && zArr[3]) {
                iH += gl5.a.j(3, str9);
            }
            String str10 = this.f238883g;
            if (str10 != null && zArr[4]) {
                iH += gl5.a.j(4, str10);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f238884h);
            }
            String str11 = this.f238885i;
            if (str11 != null && zArr[6]) {
                iH += gl5.a.j(6, str11);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f238886m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f238887n);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f238888o);
            }
            String str12 = this.f238889p;
            if (str12 != null && zArr[10]) {
                iH += gl5.a.j(10, str12);
            }
            String str13 = this.f238890q;
            if (str13 != null && zArr[11]) {
                iH += gl5.a.j(11, str13);
            }
            String str14 = this.f238891r;
            if (str14 != null && zArr[12]) {
                iH += gl5.a.j(12, str14);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f238892s);
            }
            if (zArr[14]) {
                iH += gl5.a.h(14, this.f238893t);
            }
            if (zArr[15]) {
                iH += gl5.a.e(15, this.f238894u);
            }
            xd xdVar3 = this.f238895v;
            if (xdVar3 != null && zArr[16]) {
                iH += gl5.a.i(16, xdVar3.computeSize());
            }
            wr wrVar2 = this.f238896w;
            if (wrVar2 != null && zArr[17]) {
                iH += gl5.a.i(17, wrVar2.computeSize());
            }
            if (zArr[18]) {
                iH += gl5.a.h(18, this.f238897x);
            }
            fa faVar2 = this.f238898y;
            if (faVar2 != null && zArr[19]) {
                iH += gl5.a.i(19, faVar2.computeSize());
            }
            xd xdVar4 = this.f238899z;
            if (xdVar4 != null && zArr[20]) {
                iH += gl5.a.i(20, xdVar4.computeSize());
            }
            y9 y9Var2 = this.A;
            if (y9Var2 != null && zArr[21]) {
                iH += gl5.a.i(21, y9Var2.computeSize());
            }
            if (zArr[22]) {
                iH += gl5.a.e(22, this.B);
            }
            int iG = iH + gl5.a.g(23, 8, this.C);
            String str15 = this.D;
            if (str15 != null && zArr[24]) {
                iG += gl5.a.j(24, str15);
            }
            aa aaVar2 = this.E;
            if (aaVar2 != null && zArr[25]) {
                iG += gl5.a.i(25, aaVar2.computeSize());
            }
            da daVar2 = this.F;
            if (daVar2 != null && zArr[26]) {
                iG += gl5.a.i(26, daVar2.computeSize());
            }
            ba baVar2 = this.G;
            if (baVar2 != null && zArr[27]) {
                iG += gl5.a.i(27, baVar2.computeSize());
            }
            if (zArr[28]) {
                iG += gl5.a.e(28, this.H);
            }
            String str16 = this.I;
            if (str16 != null && zArr[29]) {
                iG += gl5.a.j(29, str16);
            }
            ea eaVar2 = this.f238879J;
            if (eaVar2 != null && zArr[30]) {
                iG += gl5.a.i(30, eaVar2.computeSize());
            }
            z9 z9Var2 = this.K;
            return (z9Var2 == null || !zArr[31]) ? iG : iG + gl5.a.i(31, z9Var2.computeSize());
        }
        if (i16 == 2) {
            this.C.clear();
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
                this.f238880d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f238881e = f9Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f238882f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238883g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238884h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238885i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238886m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238887n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238888o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238889p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238890q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238891r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238892s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238893t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238894u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xd xdVar5 = new xd();
                    if (bArr2 != null && bArr2.length > 0) {
                        xdVar5.parseFrom(bArr2);
                    }
                    this.f238895v = xdVar5;
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    wr wrVar3 = new wr();
                    if (bArr3 != null && bArr3.length > 0) {
                        wrVar3.parseFrom(bArr3);
                    }
                    this.f238896w = wrVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                this.f238897x = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    fa faVar3 = new fa();
                    if (bArr4 != null && bArr4.length > 0) {
                        faVar3.parseFrom(bArr4);
                    }
                    this.f238898y = faVar3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    xd xdVar6 = new xd();
                    if (bArr5 != null && bArr5.length > 0) {
                        xdVar6.parseFrom(bArr5);
                    }
                    this.f238899z = xdVar6;
                }
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    y9 y9Var3 = new y9();
                    if (bArr6 != null && bArr6.length > 0) {
                        y9Var3.parseFrom(bArr6);
                    }
                    this.A = y9Var3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    xd xdVar7 = new xd();
                    if (bArr7 != null && bArr7.length > 0) {
                        xdVar7.parseFrom(bArr7);
                    }
                    this.C.add(xdVar7);
                }
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.k(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    aa aaVar3 = new aa();
                    if (bArr8 != null && bArr8.length > 0) {
                        aaVar3.parseFrom(bArr8);
                    }
                    this.E = aaVar3;
                }
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    da daVar3 = new da();
                    if (bArr9 != null && bArr9.length > 0) {
                        daVar3.parseFrom(bArr9);
                    }
                    this.F = daVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    ba baVar3 = new ba();
                    if (bArr10 != null && bArr10.length > 0) {
                        baVar3.parseFrom(bArr10);
                    }
                    this.G = baVar3;
                }
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.k(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    ea eaVar3 = new ea();
                    if (bArr11 != null && bArr11.length > 0) {
                        eaVar3.parseFrom(bArr11);
                    }
                    this.f238879J = eaVar3;
                }
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    z9 z9Var3 = new z9();
                    if (bArr12 != null && bArr12.length > 0) {
                        z9Var3.parseFrom(bArr12);
                    }
                    this.K = z9Var3;
                }
                zArr[31] = true;
                return 0;
            default:
                return -1;
        }
    }
}
