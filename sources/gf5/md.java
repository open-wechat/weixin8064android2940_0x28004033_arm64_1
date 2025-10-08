package gf5;

/* loaded from: classes2.dex */
public class md extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242305d;

    /* renamed from: e, reason: collision with root package name */
    public String f242306e;

    /* renamed from: f, reason: collision with root package name */
    public int f242307f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242308g = new boolean[4];

    static {
        new md();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public md parseFrom(byte[] bArr) {
        return (md) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof md)) {
            return false;
        }
        md mdVar = (md) fVar;
        return oy0.f.a(this.f242305d, mdVar.f242305d) && oy0.f.a(this.f242306e, mdVar.f242306e) && oy0.f.a(Integer.valueOf(this.f242307f), Integer.valueOf(mdVar.f242307f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new md();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242308g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242305d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242306e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242307f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f242305d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f242306e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            return zArr[3] ? iJ + gl5.a.e(3, this.f242307f) : iJ;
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
            this.f242305d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242306e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f242307f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
