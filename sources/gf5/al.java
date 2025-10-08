package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class al extends com.tencent.mm.protobuf.f {
    public String A;
    public at B;
    public final boolean[] C = new boolean[23];

    /* renamed from: d, reason: collision with root package name */
    public String f238332d;

    /* renamed from: e, reason: collision with root package name */
    public String f238333e;

    /* renamed from: f, reason: collision with root package name */
    public String f238334f;

    /* renamed from: g, reason: collision with root package name */
    public String f238335g;

    /* renamed from: h, reason: collision with root package name */
    public String f238336h;

    /* renamed from: i, reason: collision with root package name */
    public String f238337i;

    /* renamed from: m, reason: collision with root package name */
    public String f238338m;

    /* renamed from: n, reason: collision with root package name */
    public String f238339n;

    /* renamed from: o, reason: collision with root package name */
    public String f238340o;

    /* renamed from: p, reason: collision with root package name */
    public int f238341p;

    /* renamed from: q, reason: collision with root package name */
    public int f238342q;

    /* renamed from: r, reason: collision with root package name */
    public int f238343r;

    /* renamed from: s, reason: collision with root package name */
    public int f238344s;

    /* renamed from: t, reason: collision with root package name */
    public int f238345t;

    /* renamed from: u, reason: collision with root package name */
    public String f238346u;

    /* renamed from: v, reason: collision with root package name */
    public int f238347v;

    /* renamed from: w, reason: collision with root package name */
    public String f238348w;

    /* renamed from: x, reason: collision with root package name */
    public int f238349x;

    /* renamed from: y, reason: collision with root package name */
    public String f238350y;

    /* renamed from: z, reason: collision with root package name */
    public String f238351z;

    static {
        new al();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public al parseFrom(byte[] bArr) {
        return (al) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof al)) {
            return false;
        }
        al alVar = (al) fVar;
        return oy0.f.a(this.f238332d, alVar.f238332d) && oy0.f.a(this.f238333e, alVar.f238333e) && oy0.f.a(this.f238334f, alVar.f238334f) && oy0.f.a(this.f238335g, alVar.f238335g) && oy0.f.a(this.f238336h, alVar.f238336h) && oy0.f.a(this.f238337i, alVar.f238337i) && oy0.f.a(this.f238338m, alVar.f238338m) && oy0.f.a(this.f238339n, alVar.f238339n) && oy0.f.a(this.f238340o, alVar.f238340o) && oy0.f.a(Integer.valueOf(this.f238341p), Integer.valueOf(alVar.f238341p)) && oy0.f.a(Integer.valueOf(this.f238342q), Integer.valueOf(alVar.f238342q)) && oy0.f.a(Integer.valueOf(this.f238343r), Integer.valueOf(alVar.f238343r)) && oy0.f.a(Integer.valueOf(this.f238344s), Integer.valueOf(alVar.f238344s)) && oy0.f.a(Integer.valueOf(this.f238345t), Integer.valueOf(alVar.f238345t)) && oy0.f.a(this.f238346u, alVar.f238346u) && oy0.f.a(Integer.valueOf(this.f238347v), Integer.valueOf(alVar.f238347v)) && oy0.f.a(this.f238348w, alVar.f238348w) && oy0.f.a(Integer.valueOf(this.f238349x), Integer.valueOf(alVar.f238349x)) && oy0.f.a(this.f238350y, alVar.f238350y) && oy0.f.a(this.f238351z, alVar.f238351z) && oy0.f.a(this.A, alVar.A) && oy0.f.a(this.B, alVar.B);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new al();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.C;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238332d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238333e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238334f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f238335g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f238336h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f238337i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f238338m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f238339n;
            if (str8 != null && zArr[8]) {
                aVar.j(8, str8);
            }
            String str9 = this.f238340o;
            if (str9 != null && zArr[9]) {
                aVar.j(9, str9);
            }
            if (zArr[10]) {
                aVar.e(10, this.f238341p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f238342q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f238343r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f238344s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f238345t);
            }
            String str10 = this.f238346u;
            if (str10 != null && zArr[15]) {
                aVar.j(15, str10);
            }
            if (zArr[16]) {
                aVar.e(16, this.f238347v);
            }
            String str11 = this.f238348w;
            if (str11 != null && zArr[17]) {
                aVar.j(17, str11);
            }
            if (zArr[18]) {
                aVar.e(18, this.f238349x);
            }
            String str12 = this.f238350y;
            if (str12 != null && zArr[19]) {
                aVar.j(19, str12);
            }
            String str13 = this.f238351z;
            if (str13 != null && zArr[20]) {
                aVar.j(20, str13);
            }
            String str14 = this.A;
            if (str14 != null && zArr[21]) {
                aVar.j(21, str14);
            }
            at atVar = this.B;
            if (atVar != null && zArr[22]) {
                aVar.i(22, atVar.computeSize());
                this.B.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str15 = this.f238332d;
            if (str15 != null && zArr[1]) {
                iJ = gl5.a.j(1, str15) + 0;
            }
            String str16 = this.f238333e;
            if (str16 != null && zArr[2]) {
                iJ += gl5.a.j(2, str16);
            }
            String str17 = this.f238334f;
            if (str17 != null && zArr[3]) {
                iJ += gl5.a.j(3, str17);
            }
            String str18 = this.f238335g;
            if (str18 != null && zArr[4]) {
                iJ += gl5.a.j(4, str18);
            }
            String str19 = this.f238336h;
            if (str19 != null && zArr[5]) {
                iJ += gl5.a.j(5, str19);
            }
            String str20 = this.f238337i;
            if (str20 != null && zArr[6]) {
                iJ += gl5.a.j(6, str20);
            }
            String str21 = this.f238338m;
            if (str21 != null && zArr[7]) {
                iJ += gl5.a.j(7, str21);
            }
            String str22 = this.f238339n;
            if (str22 != null && zArr[8]) {
                iJ += gl5.a.j(8, str22);
            }
            String str23 = this.f238340o;
            if (str23 != null && zArr[9]) {
                iJ += gl5.a.j(9, str23);
            }
            if (zArr[10]) {
                iJ += gl5.a.e(10, this.f238341p);
            }
            if (zArr[11]) {
                iJ += gl5.a.e(11, this.f238342q);
            }
            if (zArr[12]) {
                iJ += gl5.a.e(12, this.f238343r);
            }
            if (zArr[13]) {
                iJ += gl5.a.e(13, this.f238344s);
            }
            if (zArr[14]) {
                iJ += gl5.a.e(14, this.f238345t);
            }
            String str24 = this.f238346u;
            if (str24 != null && zArr[15]) {
                iJ += gl5.a.j(15, str24);
            }
            if (zArr[16]) {
                iJ += gl5.a.e(16, this.f238347v);
            }
            String str25 = this.f238348w;
            if (str25 != null && zArr[17]) {
                iJ += gl5.a.j(17, str25);
            }
            if (zArr[18]) {
                iJ += gl5.a.e(18, this.f238349x);
            }
            String str26 = this.f238350y;
            if (str26 != null && zArr[19]) {
                iJ += gl5.a.j(19, str26);
            }
            String str27 = this.f238351z;
            if (str27 != null && zArr[20]) {
                iJ += gl5.a.j(20, str27);
            }
            String str28 = this.A;
            if (str28 != null && zArr[21]) {
                iJ += gl5.a.j(21, str28);
            }
            at atVar2 = this.B;
            return (atVar2 == null || !zArr[22]) ? iJ : iJ + gl5.a.i(22, atVar2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f238332d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238333e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238334f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238335g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238336h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238337i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238338m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238339n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238340o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238341p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238342q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238343r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238344s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238345t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238346u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f238347v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238348w = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f238349x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f238350y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f238351z = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    at atVar3 = new at();
                    if (bArr != null && bArr.length > 0) {
                        atVar3.parseFrom(bArr);
                    }
                    this.B = atVar3;
                }
                zArr[22] = true;
                return 0;
            default:
                return -1;
        }
    }
}
