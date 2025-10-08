package gf5;

/* loaded from: classes8.dex */
public class uz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245165d;

    /* renamed from: e, reason: collision with root package name */
    public String f245166e;

    /* renamed from: f, reason: collision with root package name */
    public String f245167f;

    /* renamed from: g, reason: collision with root package name */
    public String f245168g;

    /* renamed from: h, reason: collision with root package name */
    public String f245169h;

    /* renamed from: i, reason: collision with root package name */
    public String f245170i;

    /* renamed from: m, reason: collision with root package name */
    public String f245171m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f245172n;

    /* renamed from: o, reason: collision with root package name */
    public String f245173o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f245174p = new boolean[11];

    static {
        new uz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uz parseFrom(byte[] bArr) {
        return (uz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uz)) {
            return false;
        }
        uz uzVar = (uz) fVar;
        return oy0.f.a(this.f245165d, uzVar.f245165d) && oy0.f.a(this.f245166e, uzVar.f245166e) && oy0.f.a(this.f245167f, uzVar.f245167f) && oy0.f.a(this.f245168g, uzVar.f245168g) && oy0.f.a(this.f245169h, uzVar.f245169h) && oy0.f.a(this.f245170i, uzVar.f245170i) && oy0.f.a(this.f245171m, uzVar.f245171m) && oy0.f.a(Boolean.valueOf(this.f245172n), Boolean.valueOf(uzVar.f245172n)) && oy0.f.a(this.f245173o, uzVar.f245173o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f245174p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245165d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245166e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f245167f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f245168g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f245169h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f245170i;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            String str7 = this.f245171m;
            if (str7 != null && zArr[8]) {
                aVar.j(8, str7);
            }
            if (zArr[9]) {
                aVar.a(9, this.f245172n);
            }
            String str8 = this.f245173o;
            if (str8 != null && zArr[10]) {
                aVar.j(10, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f245165d;
            if (str9 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str9);
            }
            String str10 = this.f245166e;
            if (str10 != null && zArr[2]) {
                iA += gl5.a.j(2, str10);
            }
            String str11 = this.f245167f;
            if (str11 != null && zArr[3]) {
                iA += gl5.a.j(3, str11);
            }
            String str12 = this.f245168g;
            if (str12 != null && zArr[4]) {
                iA += gl5.a.j(4, str12);
            }
            String str13 = this.f245169h;
            if (str13 != null && zArr[5]) {
                iA += gl5.a.j(5, str13);
            }
            String str14 = this.f245170i;
            if (str14 != null && zArr[7]) {
                iA += gl5.a.j(7, str14);
            }
            String str15 = this.f245171m;
            if (str15 != null && zArr[8]) {
                iA += gl5.a.j(8, str15);
            }
            if (zArr[9]) {
                iA += gl5.a.a(9, this.f245172n);
            }
            String str16 = this.f245173o;
            return (str16 == null || !zArr[10]) ? iA : iA + gl5.a.j(10, str16);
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
                this.f245165d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245166e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245167f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245168g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245169h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                this.f245170i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245171m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245172n = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245173o = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
        }
    }
}
