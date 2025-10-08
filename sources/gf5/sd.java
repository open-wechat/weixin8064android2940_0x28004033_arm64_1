package gf5;

/* loaded from: classes2.dex */
public class sd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244242d;

    /* renamed from: e, reason: collision with root package name */
    public String f244243e;

    /* renamed from: f, reason: collision with root package name */
    public String f244244f;

    /* renamed from: g, reason: collision with root package name */
    public String f244245g;

    /* renamed from: h, reason: collision with root package name */
    public String f244246h;

    /* renamed from: i, reason: collision with root package name */
    public String f244247i;

    /* renamed from: m, reason: collision with root package name */
    public String f244248m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f244249n = new boolean[8];

    static {
        new sd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sd parseFrom(byte[] bArr) {
        return (sd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sd)) {
            return false;
        }
        sd sdVar = (sd) fVar;
        return oy0.f.a(this.f244242d, sdVar.f244242d) && oy0.f.a(this.f244243e, sdVar.f244243e) && oy0.f.a(this.f244244f, sdVar.f244244f) && oy0.f.a(this.f244245g, sdVar.f244245g) && oy0.f.a(this.f244246h, sdVar.f244246h) && oy0.f.a(this.f244247i, sdVar.f244247i) && oy0.f.a(this.f244248m, sdVar.f244248m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244249n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244242d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244243e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244244f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f244245g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f244246h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f244247i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f244248m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f244242d;
            if (str8 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str8);
            }
            String str9 = this.f244243e;
            if (str9 != null && zArr[2]) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f244244f;
            if (str10 != null && zArr[3]) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f244245g;
            if (str11 != null && zArr[4]) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f244246h;
            if (str12 != null && zArr[5]) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f244247i;
            if (str13 != null && zArr[6]) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f244248m;
            return (str14 == null || !zArr[7]) ? iJ : iJ + gl5.a.j(7, str14);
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
                this.f244242d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244243e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244244f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244245g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244246h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244247i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244248m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
