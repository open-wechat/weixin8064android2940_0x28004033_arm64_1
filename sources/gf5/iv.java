package gf5;

/* loaded from: classes4.dex */
public class iv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241108d;

    /* renamed from: e, reason: collision with root package name */
    public String f241109e;

    /* renamed from: f, reason: collision with root package name */
    public String f241110f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241111g = new boolean[4];

    static {
        new iv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public iv parseFrom(byte[] bArr) {
        return (iv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iv)) {
            return false;
        }
        iv ivVar = (iv) fVar;
        return oy0.f.a(this.f241108d, ivVar.f241108d) && oy0.f.a(this.f241109e, ivVar.f241109e) && oy0.f.a(this.f241110f, ivVar.f241110f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new iv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241111g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241108d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241109e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f241110f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f241108d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f241109e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f241110f;
            return (str6 == null || !zArr[3]) ? iJ : iJ + gl5.a.j(3, str6);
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
        if (iIntValue == 1) {
            this.f241108d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241109e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241110f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
