package wq4;

/* loaded from: classes4.dex */
public class z66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415775d;

    /* renamed from: e, reason: collision with root package name */
    public int f415776e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z66)) {
            return false;
        }
        z66 z66Var = (z66) fVar;
        return oy0.f.a(this.f415775d, z66Var.f415775d) && oy0.f.a(Integer.valueOf(this.f415776e), Integer.valueOf(z66Var.f415776e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415775d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415776e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415775d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f415776e);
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
        z66 z66Var = (z66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z66Var.f415775d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        z66Var.f415776e = aVar3.g(iIntValue);
        return 0;
    }
}
