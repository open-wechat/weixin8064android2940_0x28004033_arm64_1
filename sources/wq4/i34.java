package wq4;

/* loaded from: classes8.dex */
public class i34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401311d;

    /* renamed from: e, reason: collision with root package name */
    public long f401312e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i34)) {
            return false;
        }
        i34 i34Var = (i34) fVar;
        return oy0.f.a(this.f401311d, i34Var.f401311d) && oy0.f.a(Long.valueOf(this.f401312e), Long.valueOf(i34Var.f401312e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401311d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f401312e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401311d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f401312e);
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
        i34 i34Var = (i34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i34Var.f401311d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        i34Var.f401312e = aVar3.i(iIntValue);
        return 0;
    }
}
