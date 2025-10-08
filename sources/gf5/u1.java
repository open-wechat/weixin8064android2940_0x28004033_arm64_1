package gf5;

/* loaded from: classes4.dex */
public class u1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244829d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244830e;

    /* renamed from: f, reason: collision with root package name */
    public String f244831f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244832g = new boolean[4];

    static {
        new u1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u1 parseFrom(byte[] bArr) {
        return (u1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) fVar;
        return oy0.f.a(this.f244829d, u1Var.f244829d) && oy0.f.a(this.f244830e, u1Var.f244830e) && oy0.f.a(this.f244831f, u1Var.f244831f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244832g;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f244829d;
            if (gVar != null && zArr[1]) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244830e;
            if (gVar2 != null && zArr[2]) {
                aVar.b(2, gVar2);
            }
            String str = this.f244831f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f244829d;
            if (gVar3 != null && zArr[1]) {
                iB = 0 + gl5.a.b(1, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f244830e;
            if (gVar4 != null && zArr[2]) {
                iB += gl5.a.b(2, gVar4);
            }
            String str2 = this.f244831f;
            return (str2 == null || !zArr[3]) ? iB : iB + gl5.a.j(3, str2);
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
            this.f244829d = aVar3.d(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244830e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244831f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
