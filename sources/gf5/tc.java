package gf5;

/* loaded from: classes2.dex */
public class tc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244616d;

    /* renamed from: e, reason: collision with root package name */
    public String f244617e;

    /* renamed from: f, reason: collision with root package name */
    public String f244618f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244619g = new boolean[4];

    static {
        new tc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tc parseFrom(byte[] bArr) {
        return (tc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tc)) {
            return false;
        }
        tc tcVar = (tc) fVar;
        return oy0.f.a(this.f244616d, tcVar.f244616d) && oy0.f.a(this.f244617e, tcVar.f244617e) && oy0.f.a(this.f244618f, tcVar.f244618f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244619g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244616d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244617e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244618f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f244616d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f244617e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f244618f;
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
            this.f244616d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244617e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244618f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
