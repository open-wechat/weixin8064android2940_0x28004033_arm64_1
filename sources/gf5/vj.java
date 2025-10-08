package gf5;

/* loaded from: classes2.dex */
public class vj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245529d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f245530e;

    /* renamed from: f, reason: collision with root package name */
    public String f245531f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f245532g;

    /* renamed from: h, reason: collision with root package name */
    public int f245533h;

    /* renamed from: i, reason: collision with root package name */
    public String f245534i;

    /* renamed from: m, reason: collision with root package name */
    public String f245535m;

    /* renamed from: n, reason: collision with root package name */
    public String f245536n;

    /* renamed from: o, reason: collision with root package name */
    public String f245537o;

    /* renamed from: p, reason: collision with root package name */
    public String f245538p;

    /* renamed from: q, reason: collision with root package name */
    public int f245539q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f245540r;

    /* renamed from: s, reason: collision with root package name */
    public int f245541s;

    /* renamed from: t, reason: collision with root package name */
    public int f245542t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f245543u;

    /* renamed from: v, reason: collision with root package name */
    public int f245544v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f245545w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean[] f245546x = new boolean[18];

    static {
        new vj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vj parseFrom(byte[] bArr) {
        return (vj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vj)) {
            return false;
        }
        vj vjVar = (vj) fVar;
        return oy0.f.a(this.f245529d, vjVar.f245529d) && oy0.f.a(this.f245530e, vjVar.f245530e) && oy0.f.a(this.f245531f, vjVar.f245531f) && oy0.f.a(Boolean.valueOf(this.f245532g), Boolean.valueOf(vjVar.f245532g)) && oy0.f.a(Integer.valueOf(this.f245533h), Integer.valueOf(vjVar.f245533h)) && oy0.f.a(this.f245534i, vjVar.f245534i) && oy0.f.a(this.f245535m, vjVar.f245535m) && oy0.f.a(this.f245536n, vjVar.f245536n) && oy0.f.a(this.f245537o, vjVar.f245537o) && oy0.f.a(this.f245538p, vjVar.f245538p) && oy0.f.a(Integer.valueOf(this.f245539q), Integer.valueOf(vjVar.f245539q)) && oy0.f.a(Boolean.valueOf(this.f245540r), Boolean.valueOf(vjVar.f245540r)) && oy0.f.a(Integer.valueOf(this.f245541s), Integer.valueOf(vjVar.f245541s)) && oy0.f.a(Integer.valueOf(this.f245542t), Integer.valueOf(vjVar.f245542t)) && oy0.f.a(Boolean.valueOf(this.f245543u), Boolean.valueOf(vjVar.f245543u)) && oy0.f.a(Integer.valueOf(this.f245544v), Integer.valueOf(vjVar.f245544v)) && oy0.f.a(Boolean.valueOf(this.f245545w), Boolean.valueOf(vjVar.f245545w));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f245546x;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245529d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f245530e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            String str2 = this.f245531f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.a(4, this.f245532g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245533h);
            }
            String str3 = this.f245534i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f245535m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            String str5 = this.f245536n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            String str6 = this.f245537o;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            String str7 = this.f245538p;
            if (str7 != null && zArr[10]) {
                aVar.j(10, str7);
            }
            if (zArr[11]) {
                aVar.e(11, this.f245539q);
            }
            if (zArr[12]) {
                aVar.a(12, this.f245540r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f245541s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f245542t);
            }
            if (zArr[15]) {
                aVar.a(15, this.f245543u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f245544v);
            }
            if (zArr[17]) {
                aVar.a(17, this.f245545w);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f245529d;
            if (str8 != null && zArr[1]) {
                iE = gl5.a.j(1, str8) + 0;
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245530e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            String str9 = this.f245531f;
            if (str9 != null && zArr[3]) {
                iE += gl5.a.j(3, str9);
            }
            if (zArr[4]) {
                iE += gl5.a.a(4, this.f245532g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f245533h);
            }
            String str10 = this.f245534i;
            if (str10 != null && zArr[6]) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f245535m;
            if (str11 != null && zArr[7]) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f245536n;
            if (str12 != null && zArr[8]) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f245537o;
            if (str13 != null && zArr[9]) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f245538p;
            if (str14 != null && zArr[10]) {
                iE += gl5.a.j(10, str14);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f245539q);
            }
            if (zArr[12]) {
                iE += gl5.a.a(12, this.f245540r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f245541s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f245542t);
            }
            if (zArr[15]) {
                iE += gl5.a.a(15, this.f245543u);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f245544v);
            }
            return zArr[17] ? iE + gl5.a.a(17, this.f245545w) : iE;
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
                this.f245529d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245530e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245531f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245532g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245533h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245534i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245535m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245536n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245537o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245538p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245539q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245540r = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f245541s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f245542t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f245543u = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f245544v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f245545w = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            default:
                return -1;
        }
    }
}
