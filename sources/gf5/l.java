package gf5;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final l f241796f = new l();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241797d = com.tencent.mm.protobuf.g.f181695b;

    /* renamed from: e, reason: collision with root package name */
    public int f241798e = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l parseFrom(byte[] bArr) {
        return (l) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(this.f241797d, lVar.f241797d) && oy0.f.a(Integer.valueOf(this.f241798e), Integer.valueOf(lVar.f241798e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f241797d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f241798e);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f241797d;
            return (gVar2 != null ? 0 + gl5.a.b(1, gVar2) : 0) + gl5.a.e(2, this.f241798e);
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
            this.f241797d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f241798e = aVar3.g(iIntValue);
        return 0;
    }
}
