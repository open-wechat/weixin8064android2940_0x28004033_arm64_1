package wq4;

/* loaded from: classes8.dex */
public class yt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415530d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415531e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yt6)) {
            return false;
        }
        yt6 yt6Var = (yt6) fVar;
        return oy0.f.a(this.f415530d, yt6Var.f415530d) && oy0.f.a(this.f415531e, yt6Var.f415531e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f415530d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f415531e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f415530d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f415531e;
            return gVar4 != null ? iB + gl5.a.b(2, gVar4) : iB;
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
        yt6 yt6Var = (yt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yt6Var.f415530d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        yt6Var.f415531e = aVar3.d(iIntValue);
        return 0;
    }
}
