package wq4;

/* loaded from: classes3.dex */
public class n42 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405371d;

    /* renamed from: e, reason: collision with root package name */
    public long f405372e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n42)) {
            return false;
        }
        n42 n42Var = (n42) fVar;
        return oy0.f.a(Integer.valueOf(this.f405371d), Integer.valueOf(n42Var.f405371d)) && oy0.f.a(Long.valueOf(this.f405372e), Long.valueOf(n42Var.f405372e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405371d);
            aVar.h(2, this.f405372e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f405371d) + 0 + gl5.a.h(2, this.f405372e);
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
        n42 n42Var = (n42) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n42Var.f405371d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        n42Var.f405372e = aVar3.i(iIntValue);
        return 0;
    }
}
