package wq4;

/* loaded from: classes4.dex */
public class ec5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398103d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398104e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ec5)) {
            return false;
        }
        ec5 ec5Var = (ec5) fVar;
        return oy0.f.a(Integer.valueOf(this.f398103d), Integer.valueOf(ec5Var.f398103d)) && oy0.f.a(this.f398104e, ec5Var.f398104e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398103d);
            com.tencent.mm.protobuf.g gVar = this.f398104e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398103d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f398104e;
            return gVar2 != null ? iE + gl5.a.b(2, gVar2) : iE;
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
        ec5 ec5Var = (ec5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ec5Var.f398103d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ec5Var.f398104e = aVar3.d(iIntValue);
        return 0;
    }
}
