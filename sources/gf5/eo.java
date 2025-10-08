package gf5;

/* loaded from: classes2.dex */
public class eo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f239700d;

    /* renamed from: e, reason: collision with root package name */
    public int f239701e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239702f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239703g = new boolean[4];

    static {
        new eo();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public eo parseFrom(byte[] bArr) {
        return (eo) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eo)) {
            return false;
        }
        eo eoVar = (eo) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239700d), Boolean.valueOf(eoVar.f239700d)) && oy0.f.a(Integer.valueOf(this.f239701e), Integer.valueOf(eoVar.f239701e)) && oy0.f.a(this.f239702f, eoVar.f239702f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new eo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239703g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239700d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239701e);
            }
            com.tencent.mm.protobuf.g gVar = this.f239702f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f239700d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f239701e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239702f;
            return (gVar2 == null || !zArr[3]) ? iA : iA + gl5.a.b(3, gVar2);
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
            this.f239700d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239701e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239702f = aVar3.d(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
