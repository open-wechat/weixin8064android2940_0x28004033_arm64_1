package gf5;

/* loaded from: classes2.dex */
public class u2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244837d;

    /* renamed from: e, reason: collision with root package name */
    public String f244838e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f244839f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244840g = new boolean[4];

    static {
        new u2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u2 parseFrom(byte[] bArr) {
        return (u2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) fVar;
        return oy0.f.a(this.f244837d, u2Var.f244837d) && oy0.f.a(this.f244838e, u2Var.f244838e) && oy0.f.a(Boolean.valueOf(this.f244839f), Boolean.valueOf(u2Var.f244839f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244840g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f244837d;
            if (gVar != null && zArr[1]) {
                aVar.b(1, gVar);
            }
            String str = this.f244838e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f244839f);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f244837d;
            if (gVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.b(1, gVar2);
            }
            String str2 = this.f244838e;
            if (str2 != null && zArr[2]) {
                iJ += gl5.a.j(2, str2);
            }
            return zArr[3] ? iJ + gl5.a.a(3, this.f244839f) : iJ;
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
            this.f244837d = aVar3.d(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244838e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244839f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
