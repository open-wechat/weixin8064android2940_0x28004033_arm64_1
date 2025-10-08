package de4;

/* loaded from: classes13.dex */
public class r extends com.tencent.mm.protobuf.f {

    /* renamed from: n, reason: collision with root package name */
    public static final r f210747n = new r();

    /* renamed from: d, reason: collision with root package name */
    public String f210748d;

    /* renamed from: e, reason: collision with root package name */
    public String f210749e;

    /* renamed from: f, reason: collision with root package name */
    public String f210750f;

    /* renamed from: g, reason: collision with root package name */
    public String f210751g;

    /* renamed from: h, reason: collision with root package name */
    public long f210752h;

    /* renamed from: i, reason: collision with root package name */
    public String f210753i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f210754m = new boolean[7];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(this.f210748d, rVar.f210748d) && oy0.f.a(this.f210749e, rVar.f210749e) && oy0.f.a(this.f210750f, rVar.f210750f) && oy0.f.a(this.f210751g, rVar.f210751g) && oy0.f.a(Long.valueOf(this.f210752h), Long.valueOf(rVar.f210752h)) && oy0.f.a(this.f210753i, rVar.f210753i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f210754m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f210748d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f210749e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f210750f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f210751g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.h(5, this.f210752h);
            }
            String str5 = this.f210753i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f210748d;
            if (str6 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f210749e;
            if (str7 != null && zArr[2]) {
                iH += gl5.a.j(2, str7);
            }
            String str8 = this.f210750f;
            if (str8 != null && zArr[3]) {
                iH += gl5.a.j(3, str8);
            }
            String str9 = this.f210751g;
            if (str9 != null && zArr[4]) {
                iH += gl5.a.j(4, str9);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f210752h);
            }
            String str10 = this.f210753i;
            return (str10 == null || !zArr[6]) ? iH : iH + gl5.a.j(6, str10);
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
                this.f210748d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f210749e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f210750f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f210751g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f210752h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f210753i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (r) super.parseFrom(bArr);
    }
}
