package wq4;

/* loaded from: classes7.dex */
public class f6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398810d;

    /* renamed from: e, reason: collision with root package name */
    public int f398811e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) fVar;
        return oy0.f.a(Integer.valueOf(this.f398810d), Integer.valueOf(f6Var.f398810d)) && oy0.f.a(Integer.valueOf(this.f398811e), Integer.valueOf(f6Var.f398811e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398810d);
            aVar.e(2, this.f398811e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f398810d) + 0 + gl5.a.e(2, this.f398811e);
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
        f6 f6Var = (f6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f6Var.f398810d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        f6Var.f398811e = aVar3.g(iIntValue);
        return 0;
    }
}
