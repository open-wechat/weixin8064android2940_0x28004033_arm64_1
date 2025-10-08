package gf5;

/* loaded from: classes2.dex */
public class ge extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240325d;

    /* renamed from: e, reason: collision with root package name */
    public String f240326e;

    /* renamed from: f, reason: collision with root package name */
    public String f240327f;

    /* renamed from: g, reason: collision with root package name */
    public String f240328g;

    /* renamed from: h, reason: collision with root package name */
    public String f240329h;

    /* renamed from: i, reason: collision with root package name */
    public int f240330i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f240331m = new boolean[7];

    static {
        new ge();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ge parseFrom(byte[] bArr) {
        return (ge) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ge)) {
            return false;
        }
        ge geVar = (ge) fVar;
        return oy0.f.a(this.f240325d, geVar.f240325d) && oy0.f.a(this.f240326e, geVar.f240326e) && oy0.f.a(this.f240327f, geVar.f240327f) && oy0.f.a(this.f240328g, geVar.f240328g) && oy0.f.a(this.f240329h, geVar.f240329h) && oy0.f.a(Integer.valueOf(this.f240330i), Integer.valueOf(geVar.f240330i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ge();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240331m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240325d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240326e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240327f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f240328g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f240329h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240330i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f240325d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f240326e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f240327f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f240328g;
            if (str9 != null && zArr[4]) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f240329h;
            if (str10 != null && zArr[5]) {
                iJ += gl5.a.j(5, str10);
            }
            return zArr[6] ? iJ + gl5.a.e(6, this.f240330i) : iJ;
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
                this.f240325d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240326e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240327f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240328g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240329h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240330i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
