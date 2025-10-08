package wq4;

/* loaded from: classes4.dex */
public class hw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401115d;

    /* renamed from: e, reason: collision with root package name */
    public long f401116e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hw6)) {
            return false;
        }
        hw6 hw6Var = (hw6) fVar;
        return oy0.f.a(this.f401115d, hw6Var.f401115d) && oy0.f.a(Long.valueOf(this.f401116e), Long.valueOf(hw6Var.f401116e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401115d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f401116e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401115d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f401116e);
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
        hw6 hw6Var = (hw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hw6Var.f401115d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        hw6Var.f401116e = aVar3.i(iIntValue);
        return 0;
    }
}
