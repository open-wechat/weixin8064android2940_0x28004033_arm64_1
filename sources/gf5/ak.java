package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ak extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238312d;

    /* renamed from: e, reason: collision with root package name */
    public String f238313e;

    /* renamed from: f, reason: collision with root package name */
    public String f238314f;

    /* renamed from: g, reason: collision with root package name */
    public String f238315g;

    /* renamed from: h, reason: collision with root package name */
    public String f238316h;

    /* renamed from: i, reason: collision with root package name */
    public String f238317i;

    /* renamed from: m, reason: collision with root package name */
    public String f238318m;

    /* renamed from: n, reason: collision with root package name */
    public String f238319n;

    /* renamed from: o, reason: collision with root package name */
    public String f238320o;

    /* renamed from: p, reason: collision with root package name */
    public String f238321p;

    /* renamed from: q, reason: collision with root package name */
    public String f238322q;

    /* renamed from: r, reason: collision with root package name */
    public long f238323r;

    /* renamed from: s, reason: collision with root package name */
    public String f238324s;

    /* renamed from: t, reason: collision with root package name */
    public String f238325t;

    /* renamed from: u, reason: collision with root package name */
    public int f238326u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f238327v;

    /* renamed from: w, reason: collision with root package name */
    public String f238328w;

    /* renamed from: x, reason: collision with root package name */
    public zj f238329x;

    /* renamed from: y, reason: collision with root package name */
    public String f238330y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean[] f238331z = new boolean[20];

    static {
        new ak();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ak parseFrom(byte[] bArr) {
        return (ak) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ak)) {
            return false;
        }
        ak akVar = (ak) fVar;
        return oy0.f.a(this.f238312d, akVar.f238312d) && oy0.f.a(this.f238313e, akVar.f238313e) && oy0.f.a(this.f238314f, akVar.f238314f) && oy0.f.a(this.f238315g, akVar.f238315g) && oy0.f.a(this.f238316h, akVar.f238316h) && oy0.f.a(this.f238317i, akVar.f238317i) && oy0.f.a(this.f238318m, akVar.f238318m) && oy0.f.a(this.f238319n, akVar.f238319n) && oy0.f.a(this.f238320o, akVar.f238320o) && oy0.f.a(this.f238321p, akVar.f238321p) && oy0.f.a(this.f238322q, akVar.f238322q) && oy0.f.a(Long.valueOf(this.f238323r), Long.valueOf(akVar.f238323r)) && oy0.f.a(this.f238324s, akVar.f238324s) && oy0.f.a(this.f238325t, akVar.f238325t) && oy0.f.a(Integer.valueOf(this.f238326u), Integer.valueOf(akVar.f238326u)) && oy0.f.a(Boolean.valueOf(this.f238327v), Boolean.valueOf(akVar.f238327v)) && oy0.f.a(this.f238328w, akVar.f238328w) && oy0.f.a(this.f238329x, akVar.f238329x) && oy0.f.a(this.f238330y, akVar.f238330y);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ak();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f238331z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238312d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238313e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238314f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f238315g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f238316h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f238317i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f238318m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f238319n;
            if (str8 != null && zArr[8]) {
                aVar.j(8, str8);
            }
            String str9 = this.f238320o;
            if (str9 != null && zArr[9]) {
                aVar.j(9, str9);
            }
            String str10 = this.f238321p;
            if (str10 != null && zArr[10]) {
                aVar.j(10, str10);
            }
            String str11 = this.f238322q;
            if (str11 != null && zArr[11]) {
                aVar.j(11, str11);
            }
            if (zArr[12]) {
                aVar.h(12, this.f238323r);
            }
            String str12 = this.f238324s;
            if (str12 != null && zArr[13]) {
                aVar.j(13, str12);
            }
            String str13 = this.f238325t;
            if (str13 != null && zArr[14]) {
                aVar.j(14, str13);
            }
            if (zArr[15]) {
                aVar.e(15, this.f238326u);
            }
            if (zArr[16]) {
                aVar.a(16, this.f238327v);
            }
            String str14 = this.f238328w;
            if (str14 != null && zArr[17]) {
                aVar.j(17, str14);
            }
            zj zjVar = this.f238329x;
            if (zjVar != null && zArr[18]) {
                aVar.i(18, zjVar.computeSize());
                this.f238329x.writeFields(aVar);
            }
            String str15 = this.f238330y;
            if (str15 != null && zArr[19]) {
                aVar.j(19, str15);
            }
            return 0;
        }
        if (i16 == 1) {
            String str16 = this.f238312d;
            if (str16 != null && zArr[1]) {
                i17 = gl5.a.j(1, str16) + 0;
            }
            String str17 = this.f238313e;
            if (str17 != null && zArr[2]) {
                i17 += gl5.a.j(2, str17);
            }
            String str18 = this.f238314f;
            if (str18 != null && zArr[3]) {
                i17 += gl5.a.j(3, str18);
            }
            String str19 = this.f238315g;
            if (str19 != null && zArr[4]) {
                i17 += gl5.a.j(4, str19);
            }
            String str20 = this.f238316h;
            if (str20 != null && zArr[5]) {
                i17 += gl5.a.j(5, str20);
            }
            String str21 = this.f238317i;
            if (str21 != null && zArr[6]) {
                i17 += gl5.a.j(6, str21);
            }
            String str22 = this.f238318m;
            if (str22 != null && zArr[7]) {
                i17 += gl5.a.j(7, str22);
            }
            String str23 = this.f238319n;
            if (str23 != null && zArr[8]) {
                i17 += gl5.a.j(8, str23);
            }
            String str24 = this.f238320o;
            if (str24 != null && zArr[9]) {
                i17 += gl5.a.j(9, str24);
            }
            String str25 = this.f238321p;
            if (str25 != null && zArr[10]) {
                i17 += gl5.a.j(10, str25);
            }
            String str26 = this.f238322q;
            if (str26 != null && zArr[11]) {
                i17 += gl5.a.j(11, str26);
            }
            if (zArr[12]) {
                i17 += gl5.a.h(12, this.f238323r);
            }
            String str27 = this.f238324s;
            if (str27 != null && zArr[13]) {
                i17 += gl5.a.j(13, str27);
            }
            String str28 = this.f238325t;
            if (str28 != null && zArr[14]) {
                i17 += gl5.a.j(14, str28);
            }
            if (zArr[15]) {
                i17 += gl5.a.e(15, this.f238326u);
            }
            if (zArr[16]) {
                i17 += gl5.a.a(16, this.f238327v);
            }
            String str29 = this.f238328w;
            if (str29 != null && zArr[17]) {
                i17 += gl5.a.j(17, str29);
            }
            zj zjVar2 = this.f238329x;
            if (zjVar2 != null && zArr[18]) {
                i17 += gl5.a.i(18, zjVar2.computeSize());
            }
            String str30 = this.f238330y;
            return (str30 == null || !zArr[19]) ? i17 : i17 + gl5.a.j(19, str30);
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
                this.f238312d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238313e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238314f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238315g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238316h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238317i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238318m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238319n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238320o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238321p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238322q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238323r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238324s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238325t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238326u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f238327v = aVar3.c(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238328w = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    zj zjVar3 = new zj();
                    if (bArr != null && bArr.length > 0) {
                        zjVar3.parseFrom(bArr);
                    }
                    this.f238329x = zjVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f238330y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
