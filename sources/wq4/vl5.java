package wq4;

/* loaded from: classes8.dex */
public class vl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412619d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412620e;

    /* renamed from: f, reason: collision with root package name */
    public long f412621f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vl5)) {
            return false;
        }
        vl5 vl5Var = (vl5) fVar;
        return oy0.f.a(this.f412619d, vl5Var.f412619d) && oy0.f.a(this.f412620e, vl5Var.f412620e) && oy0.f.a(Long.valueOf(this.f412621f), Long.valueOf(vl5Var.f412621f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f412619d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f412620e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            aVar.h(3, this.f412621f);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f412619d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f412620e;
            if (gVar4 != null) {
                iB += gl5.a.b(2, gVar4);
            }
            return iB + gl5.a.h(3, this.f412621f);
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
        vl5 vl5Var = (vl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vl5Var.f412619d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vl5Var.f412620e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        vl5Var.f412621f = aVar3.i(iIntValue);
        return 0;
    }
}
