package wq4;

/* loaded from: classes7.dex */
public class xi6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f414367d;

    /* renamed from: e */
    public int f414368e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xi6)) {
            return false;
        }
        xi6 xi6Var = (xi6) fVar;
        return oy0.f.a(Integer.valueOf(this.f414367d), Integer.valueOf(xi6Var.f414367d)) && oy0.f.a(Integer.valueOf(this.f414368e), Integer.valueOf(xi6Var.f414368e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414367d);
            aVar.e(2, this.f414368e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f414367d) + 0 + gl5.a.e(2, this.f414368e);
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
        xi6 xi6Var = (xi6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xi6Var.f414367d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        xi6Var.f414368e = aVar3.g(iIntValue);
        return 0;
    }
}
