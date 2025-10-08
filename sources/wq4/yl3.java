package wq4;

/* loaded from: classes8.dex */
public class yl3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415313d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415314e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415315f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yl3)) {
            return false;
        }
        yl3 yl3Var = (yl3) fVar;
        return oy0.f.a(this.f415313d, yl3Var.f415313d) && oy0.f.a(this.f415314e, yl3Var.f415314e) && oy0.f.a(this.f415315f, yl3Var.f415315f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f415313d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f415314e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f415315f;
            if (gVar3 != null) {
                aVar.b(3, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar4 = this.f415313d;
            int iB = gVar4 != null ? 0 + gl5.a.b(1, gVar4) : 0;
            com.tencent.mm.protobuf.g gVar5 = this.f415314e;
            if (gVar5 != null) {
                iB += gl5.a.b(2, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f415315f;
            return gVar6 != null ? iB + gl5.a.b(3, gVar6) : iB;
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
        yl3 yl3Var = (yl3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yl3Var.f415313d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yl3Var.f415314e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        yl3Var.f415315f = aVar3.d(iIntValue);
        return 0;
    }
}
