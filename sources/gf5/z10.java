package gf5;

/* loaded from: classes2.dex */
public class z10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246524d;

    /* renamed from: e, reason: collision with root package name */
    public String f246525e;

    /* renamed from: f, reason: collision with root package name */
    public String f246526f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246527g = new boolean[4];

    static {
        new z10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z10 parseFrom(byte[] bArr) {
        return (z10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z10)) {
            return false;
        }
        z10 z10Var = (z10) fVar;
        return oy0.f.a(this.f246524d, z10Var.f246524d) && oy0.f.a(this.f246525e, z10Var.f246525e) && oy0.f.a(this.f246526f, z10Var.f246526f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246527g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f246524d;
            if (gVar != null && zArr[1]) {
                aVar.b(1, gVar);
            }
            String str = this.f246525e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f246526f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f246524d;
            if (gVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.b(1, gVar2);
            }
            String str3 = this.f246525e;
            if (str3 != null && zArr[2]) {
                iJ += gl5.a.j(2, str3);
            }
            String str4 = this.f246526f;
            return (str4 == null || !zArr[3]) ? iJ : iJ + gl5.a.j(3, str4);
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
            this.f246524d = aVar3.d(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246525e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246526f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
