package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c extends com.tencent.mm.protobuf.f {
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public long f238717d;

    /* renamed from: e, reason: collision with root package name */
    public long f238718e;

    /* renamed from: f, reason: collision with root package name */
    public j70 f238719f;

    /* renamed from: g, reason: collision with root package name */
    public String f238720g;

    /* renamed from: h, reason: collision with root package name */
    public String f238721h;

    /* renamed from: i, reason: collision with root package name */
    public String f238722i;

    /* renamed from: m, reason: collision with root package name */
    public String f238723m;

    /* renamed from: n, reason: collision with root package name */
    public String f238724n;

    /* renamed from: o, reason: collision with root package name */
    public String f238725o;

    /* renamed from: p, reason: collision with root package name */
    public String f238726p;

    /* renamed from: q, reason: collision with root package name */
    public String f238727q;

    /* renamed from: r, reason: collision with root package name */
    public int f238728r;

    /* renamed from: s, reason: collision with root package name */
    public String f238729s;

    /* renamed from: t, reason: collision with root package name */
    public String f238730t;

    /* renamed from: u, reason: collision with root package name */
    public int f238731u;

    /* renamed from: v, reason: collision with root package name */
    public String f238732v;

    /* renamed from: w, reason: collision with root package name */
    public String f238733w;

    /* renamed from: x, reason: collision with root package name */
    public String f238734x;

    /* renamed from: z, reason: collision with root package name */
    public String f238736z;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f238735y = new LinkedList();
    public final LinkedList B = new LinkedList();
    public final boolean[] C = new boolean[24];

    static {
        new c();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c parseFrom(byte[] bArr) {
        return (c) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Long.valueOf(this.f238717d), Long.valueOf(cVar.f238717d)) && oy0.f.a(Long.valueOf(this.f238718e), Long.valueOf(cVar.f238718e)) && oy0.f.a(this.f238719f, cVar.f238719f) && oy0.f.a(this.f238720g, cVar.f238720g) && oy0.f.a(this.f238721h, cVar.f238721h) && oy0.f.a(this.f238722i, cVar.f238722i) && oy0.f.a(this.f238723m, cVar.f238723m) && oy0.f.a(this.f238724n, cVar.f238724n) && oy0.f.a(this.f238725o, cVar.f238725o) && oy0.f.a(this.f238726p, cVar.f238726p) && oy0.f.a(this.f238727q, cVar.f238727q) && oy0.f.a(Integer.valueOf(this.f238728r), Integer.valueOf(cVar.f238728r)) && oy0.f.a(this.f238729s, cVar.f238729s) && oy0.f.a(this.f238730t, cVar.f238730t) && oy0.f.a(Integer.valueOf(this.f238731u), Integer.valueOf(cVar.f238731u)) && oy0.f.a(this.f238732v, cVar.f238732v) && oy0.f.a(this.f238733w, cVar.f238733w) && oy0.f.a(this.f238734x, cVar.f238734x) && oy0.f.a(this.f238735y, cVar.f238735y) && oy0.f.a(this.f238736z, cVar.f238736z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(cVar.A)) && oy0.f.a(this.B, cVar.B);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.C;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238717d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238718e);
            }
            j70 j70Var = this.f238719f;
            if (j70Var != null && zArr[3]) {
                aVar.i(3, j70Var.computeSize());
                this.f238719f.writeFields(aVar);
            }
            String str = this.f238720g;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            String str2 = this.f238721h;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            String str3 = this.f238722i;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f238723m;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            String str5 = this.f238724n;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            String str6 = this.f238725o;
            if (str6 != null && zArr[10]) {
                aVar.j(10, str6);
            }
            String str7 = this.f238726p;
            if (str7 != null && zArr[11]) {
                aVar.j(11, str7);
            }
            String str8 = this.f238727q;
            if (str8 != null && zArr[12]) {
                aVar.j(12, str8);
            }
            if (zArr[13]) {
                aVar.e(13, this.f238728r);
            }
            String str9 = this.f238729s;
            if (str9 != null && zArr[14]) {
                aVar.j(14, str9);
            }
            String str10 = this.f238730t;
            if (str10 != null && zArr[15]) {
                aVar.j(15, str10);
            }
            if (zArr[16]) {
                aVar.e(16, this.f238731u);
            }
            String str11 = this.f238732v;
            if (str11 != null && zArr[17]) {
                aVar.j(17, str11);
            }
            String str12 = this.f238733w;
            if (str12 != null && zArr[18]) {
                aVar.j(18, str12);
            }
            String str13 = this.f238734x;
            if (str13 != null && zArr[19]) {
                aVar.j(19, str13);
            }
            aVar.g(20, 8, this.f238735y);
            String str14 = this.f238736z;
            if (str14 != null && zArr[21]) {
                aVar.j(21, str14);
            }
            if (zArr[22]) {
                aVar.e(22, this.A);
            }
            aVar.g(23, 8, this.B);
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f238717d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f238718e);
            }
            j70 j70Var2 = this.f238719f;
            if (j70Var2 != null && zArr[3]) {
                iH += gl5.a.i(3, j70Var2.computeSize());
            }
            String str15 = this.f238720g;
            if (str15 != null && zArr[5]) {
                iH += gl5.a.j(5, str15);
            }
            String str16 = this.f238721h;
            if (str16 != null && zArr[6]) {
                iH += gl5.a.j(6, str16);
            }
            String str17 = this.f238722i;
            if (str17 != null && zArr[7]) {
                iH += gl5.a.j(7, str17);
            }
            String str18 = this.f238723m;
            if (str18 != null && zArr[8]) {
                iH += gl5.a.j(8, str18);
            }
            String str19 = this.f238724n;
            if (str19 != null && zArr[9]) {
                iH += gl5.a.j(9, str19);
            }
            String str20 = this.f238725o;
            if (str20 != null && zArr[10]) {
                iH += gl5.a.j(10, str20);
            }
            String str21 = this.f238726p;
            if (str21 != null && zArr[11]) {
                iH += gl5.a.j(11, str21);
            }
            String str22 = this.f238727q;
            if (str22 != null && zArr[12]) {
                iH += gl5.a.j(12, str22);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f238728r);
            }
            String str23 = this.f238729s;
            if (str23 != null && zArr[14]) {
                iH += gl5.a.j(14, str23);
            }
            String str24 = this.f238730t;
            if (str24 != null && zArr[15]) {
                iH += gl5.a.j(15, str24);
            }
            if (zArr[16]) {
                iH += gl5.a.e(16, this.f238731u);
            }
            String str25 = this.f238732v;
            if (str25 != null && zArr[17]) {
                iH += gl5.a.j(17, str25);
            }
            String str26 = this.f238733w;
            if (str26 != null && zArr[18]) {
                iH += gl5.a.j(18, str26);
            }
            String str27 = this.f238734x;
            if (str27 != null && zArr[19]) {
                iH += gl5.a.j(19, str27);
            }
            int iG = iH + gl5.a.g(20, 8, this.f238735y);
            String str28 = this.f238736z;
            if (str28 != null && zArr[21]) {
                iG += gl5.a.j(21, str28);
            }
            if (zArr[22]) {
                iG += gl5.a.e(22, this.A);
            }
            return iG + gl5.a.g(23, 8, this.B);
        }
        if (i16 == 2) {
            this.f238735y.clear();
            this.B.clear();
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
                this.f238717d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238718e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    j70 j70Var3 = new j70();
                    if (bArr != null && bArr.length > 0) {
                        j70Var3.parseFrom(bArr);
                    }
                    this.f238719f = j70Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                this.f238720g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238721h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238722i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238723m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238724n = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238725o = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238726p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238727q = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238728r = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238729s = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238730t = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f238731u = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238732v = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f238733w = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f238734x = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    k70 k70Var = new k70();
                    if (bArr2 != null && bArr2.length > 0) {
                        k70Var.parseFrom(bArr2);
                    }
                    this.f238735y.add(k70Var);
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.f238736z = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.A = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k70 k70Var2 = new k70();
                    if (bArr3 != null && bArr3.length > 0) {
                        k70Var2.parseFrom(bArr3);
                    }
                    this.B.add(k70Var2);
                }
                zArr[23] = true;
                return 0;
        }
    }
}
