package wq4;

/* loaded from: classes8.dex */
public class am3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394900d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394901e;

    /* renamed from: f, reason: collision with root package name */
    public int f394902f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof am3)) {
            return false;
        }
        am3 am3Var = (am3) fVar;
        return oy0.f.a(this.f394900d, am3Var.f394900d) && oy0.f.a(this.f394901e, am3Var.f394901e) && oy0.f.a(Integer.valueOf(this.f394902f), Integer.valueOf(am3Var.f394902f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f394900d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f394901e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            aVar.e(3, this.f394902f);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f394900d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f394901e;
            if (gVar4 != null) {
                iB += gl5.a.b(2, gVar4);
            }
            return iB + gl5.a.e(3, this.f394902f);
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
        am3 am3Var = (am3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            am3Var.f394900d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            am3Var.f394901e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        am3Var.f394902f = aVar3.g(iIntValue);
        return 0;
    }
}
