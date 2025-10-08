package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pr extends com.tencent.mm.protobuf.f {
    public int A;
    public lr B;
    public String C;
    public vn E;
    public nr F;
    public int G;
    public String H;
    public boolean I;

    /* renamed from: d */
    public int f243434d;

    /* renamed from: e */
    public int f243435e;

    /* renamed from: f */
    public String f243436f;

    /* renamed from: g */
    public String f243437g;

    /* renamed from: h */
    public int f243438h;

    /* renamed from: i */
    public String f243439i;

    /* renamed from: m */
    public String f243440m;

    /* renamed from: n */
    public int f243441n;

    /* renamed from: o */
    public com.tencent.mm.protobuf.g f243442o;

    /* renamed from: q */
    public v2 f243444q;

    /* renamed from: r */
    public int f243445r;

    /* renamed from: s */
    public int f243446s;

    /* renamed from: t */
    public int f243447t;

    /* renamed from: u */
    public int f243448u;

    /* renamed from: v */
    public int f243449v;

    /* renamed from: w */
    public mr f243450w;

    /* renamed from: x */
    public a1 f243451x;

    /* renamed from: y */
    public int f243452y;

    /* renamed from: z */
    public String f243453z;

    /* renamed from: p */
    public final LinkedList f243443p = new LinkedList();
    public final LinkedList D = new LinkedList();

    /* renamed from: J */
    public final boolean[] f243433J = new boolean[30];

    static {
        new pr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public pr parseFrom(byte[] bArr) {
        return (pr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pr)) {
            return false;
        }
        pr prVar = (pr) fVar;
        return oy0.f.a(Integer.valueOf(this.f243434d), Integer.valueOf(prVar.f243434d)) && oy0.f.a(Integer.valueOf(this.f243435e), Integer.valueOf(prVar.f243435e)) && oy0.f.a(this.f243436f, prVar.f243436f) && oy0.f.a(this.f243437g, prVar.f243437g) && oy0.f.a(Integer.valueOf(this.f243438h), Integer.valueOf(prVar.f243438h)) && oy0.f.a(this.f243439i, prVar.f243439i) && oy0.f.a(this.f243440m, prVar.f243440m) && oy0.f.a(Integer.valueOf(this.f243441n), Integer.valueOf(prVar.f243441n)) && oy0.f.a(this.f243442o, prVar.f243442o) && oy0.f.a(this.f243443p, prVar.f243443p) && oy0.f.a(this.f243444q, prVar.f243444q) && oy0.f.a(Integer.valueOf(this.f243445r), Integer.valueOf(prVar.f243445r)) && oy0.f.a(Integer.valueOf(this.f243446s), Integer.valueOf(prVar.f243446s)) && oy0.f.a(Integer.valueOf(this.f243447t), Integer.valueOf(prVar.f243447t)) && oy0.f.a(Integer.valueOf(this.f243448u), Integer.valueOf(prVar.f243448u)) && oy0.f.a(Integer.valueOf(this.f243449v), Integer.valueOf(prVar.f243449v)) && oy0.f.a(this.f243450w, prVar.f243450w) && oy0.f.a(this.f243451x, prVar.f243451x) && oy0.f.a(Integer.valueOf(this.f243452y), Integer.valueOf(prVar.f243452y)) && oy0.f.a(this.f243453z, prVar.f243453z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(prVar.A)) && oy0.f.a(this.B, prVar.B) && oy0.f.a(this.C, prVar.C) && oy0.f.a(this.D, prVar.D) && oy0.f.a(this.E, prVar.E) && oy0.f.a(this.F, prVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(prVar.G)) && oy0.f.a(this.H, prVar.H) && oy0.f.a(Boolean.valueOf(this.I), Boolean.valueOf(prVar.I));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243433J;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243434d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243435e);
            }
            String str = this.f243436f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f243437g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243438h);
            }
            String str3 = this.f243439i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f243440m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243441n);
            }
            com.tencent.mm.protobuf.g gVar = this.f243442o;
            if (gVar != null && zArr[9]) {
                aVar.b(9, gVar);
            }
            aVar.g(10, 1, this.f243443p);
            v2 v2Var = this.f243444q;
            if (v2Var != null && zArr[11]) {
                aVar.i(11, v2Var.computeSize());
                this.f243444q.writeFields(aVar);
            }
            if (zArr[12]) {
                aVar.e(12, this.f243445r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f243446s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f243447t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f243448u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f243449v);
            }
            mr mrVar = this.f243450w;
            if (mrVar != null && zArr[17]) {
                aVar.i(17, mrVar.computeSize());
                this.f243450w.writeFields(aVar);
            }
            a1 a1Var = this.f243451x;
            if (a1Var != null && zArr[18]) {
                aVar.i(18, a1Var.computeSize());
                this.f243451x.writeFields(aVar);
            }
            if (zArr[19]) {
                aVar.e(19, this.f243452y);
            }
            String str5 = this.f243453z;
            if (str5 != null && zArr[20]) {
                aVar.j(20, str5);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            lr lrVar = this.B;
            if (lrVar != null && zArr[22]) {
                aVar.i(22, lrVar.computeSize());
                this.B.writeFields(aVar);
            }
            String str6 = this.C;
            if (str6 != null && zArr[23]) {
                aVar.j(23, str6);
            }
            aVar.g(24, 8, this.D);
            vn vnVar = this.E;
            if (vnVar != null && zArr[25]) {
                aVar.i(25, vnVar.computeSize());
                this.E.writeFields(aVar);
            }
            nr nrVar = this.F;
            if (nrVar != null && zArr[26]) {
                aVar.i(26, nrVar.computeSize());
                this.F.writeFields(aVar);
            }
            if (zArr[27]) {
                aVar.e(27, this.G);
            }
            String str7 = this.H;
            if (str7 != null && zArr[28]) {
                aVar.j(28, str7);
            }
            if (zArr[29]) {
                aVar.a(29, this.I);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f243434d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243435e);
            }
            String str8 = this.f243436f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f243437g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f243438h);
            }
            String str10 = this.f243439i;
            if (str10 != null && zArr[6]) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f243440m;
            if (str11 != null && zArr[7]) {
                iE += gl5.a.j(7, str11);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f243441n);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243442o;
            if (gVar2 != null && zArr[9]) {
                iE += gl5.a.b(9, gVar2);
            }
            int iG = iE + gl5.a.g(10, 1, this.f243443p);
            v2 v2Var2 = this.f243444q;
            if (v2Var2 != null && zArr[11]) {
                iG += gl5.a.i(11, v2Var2.computeSize());
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f243445r);
            }
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f243446s);
            }
            if (zArr[14]) {
                iG += gl5.a.e(14, this.f243447t);
            }
            if (zArr[15]) {
                iG += gl5.a.e(15, this.f243448u);
            }
            if (zArr[16]) {
                iG += gl5.a.e(16, this.f243449v);
            }
            mr mrVar2 = this.f243450w;
            if (mrVar2 != null && zArr[17]) {
                iG += gl5.a.i(17, mrVar2.computeSize());
            }
            a1 a1Var2 = this.f243451x;
            if (a1Var2 != null && zArr[18]) {
                iG += gl5.a.i(18, a1Var2.computeSize());
            }
            if (zArr[19]) {
                iG += gl5.a.e(19, this.f243452y);
            }
            String str12 = this.f243453z;
            if (str12 != null && zArr[20]) {
                iG += gl5.a.j(20, str12);
            }
            if (zArr[21]) {
                iG += gl5.a.e(21, this.A);
            }
            lr lrVar2 = this.B;
            if (lrVar2 != null && zArr[22]) {
                iG += gl5.a.i(22, lrVar2.computeSize());
            }
            String str13 = this.C;
            if (str13 != null && zArr[23]) {
                iG += gl5.a.j(23, str13);
            }
            int iG2 = iG + gl5.a.g(24, 8, this.D);
            vn vnVar2 = this.E;
            if (vnVar2 != null && zArr[25]) {
                iG2 += gl5.a.i(25, vnVar2.computeSize());
            }
            nr nrVar2 = this.F;
            if (nrVar2 != null && zArr[26]) {
                iG2 += gl5.a.i(26, nrVar2.computeSize());
            }
            if (zArr[27]) {
                iG2 += gl5.a.e(27, this.G);
            }
            String str14 = this.H;
            if (str14 != null && zArr[28]) {
                iG2 += gl5.a.j(28, str14);
            }
            return zArr[29] ? iG2 + gl5.a.a(29, this.I) : iG2;
        }
        if (i16 == 2) {
            this.f243443p.clear();
            this.D.clear();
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
                this.f243434d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243435e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243436f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243437g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243438h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243439i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243440m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243441n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243442o = aVar3.d(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243443p.add(aVar3.k(iIntValue));
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    v2 v2Var3 = new v2();
                    if (bArr != null && bArr.length > 0) {
                        v2Var3.parseFrom(bArr);
                    }
                    this.f243444q = v2Var3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f243445r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243446s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243447t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243448u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f243449v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    mr mrVar3 = new mr();
                    if (bArr2 != null && bArr2.length > 0) {
                        mrVar3.parseFrom(bArr2);
                    }
                    this.f243450w = mrVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a1 a1Var3 = new a1();
                    if (bArr3 != null && bArr3.length > 0) {
                        a1Var3.parseFrom(bArr3);
                    }
                    this.f243451x = a1Var3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f243452y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f243453z = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    lr lrVar3 = new lr();
                    if (bArr4 != null && bArr4.length > 0) {
                        lrVar3.parseFrom(bArr4);
                    }
                    this.B = lrVar3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    or orVar = new or();
                    if (bArr5 != null && bArr5.length > 0) {
                        orVar.parseFrom(bArr5);
                    }
                    this.D.add(orVar);
                }
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    vn vnVar3 = new vn();
                    if (bArr6 != null && bArr6.length > 0) {
                        vnVar3.parseFrom(bArr6);
                    }
                    this.E = vnVar3;
                }
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    nr nrVar3 = new nr();
                    if (bArr7 != null && bArr7.length > 0) {
                        nrVar3.parseFrom(bArr7);
                    }
                    this.F = nrVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.g(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.k(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.c(iIntValue);
                zArr[29] = true;
                return 0;
            default:
                return -1;
        }
    }
}
