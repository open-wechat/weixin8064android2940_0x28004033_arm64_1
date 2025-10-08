package wq4;

/* loaded from: classes2.dex */
public class bz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396010d;

    /* renamed from: e, reason: collision with root package name */
    public int f396011e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bz6)) {
            return false;
        }
        bz6 bz6Var = (bz6) fVar;
        return oy0.f.a(this.f396010d, bz6Var.f396010d) && oy0.f.a(Integer.valueOf(this.f396011e), Integer.valueOf(bz6Var.f396011e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396010d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f396011e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396010d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f396011e);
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
        bz6 bz6Var = (bz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bz6Var.f396010d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        bz6Var.f396011e = aVar3.g(iIntValue);
        return 0;
    }
}
