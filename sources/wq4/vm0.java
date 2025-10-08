package wq4;

/* loaded from: classes2.dex */
public class vm0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f412631d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f412632e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f412633f = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vm0)) {
            return false;
        }
        vm0 vm0Var = (vm0) fVar;
        return oy0.f.a(Long.valueOf(this.f412631d), Long.valueOf(vm0Var.f412631d)) && oy0.f.a(Long.valueOf(this.f412632e), Long.valueOf(vm0Var.f412632e)) && oy0.f.a(Integer.valueOf(this.f412633f), Integer.valueOf(vm0Var.f412633f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412631d);
            aVar.h(2, this.f412632e);
            aVar.e(3, this.f412633f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f412631d) + 0 + gl5.a.h(2, this.f412632e) + gl5.a.e(3, this.f412633f);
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
        vm0 vm0Var = (vm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vm0Var.f412631d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vm0Var.f412632e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        vm0Var.f412633f = aVar3.g(iIntValue);
        return 0;
    }
}
