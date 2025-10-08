package wq4;

/* loaded from: classes8.dex */
public class i16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f401253d;

    /* renamed from: e */
    public boolean f401254e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i16)) {
            return false;
        }
        i16 i16Var = (i16) fVar;
        return oy0.f.a(Integer.valueOf(this.f401253d), Integer.valueOf(i16Var.f401253d)) && oy0.f.a(Boolean.valueOf(this.f401254e), Boolean.valueOf(i16Var.f401254e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401253d);
            aVar.a(2, this.f401254e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f401253d) + 0 + gl5.a.a(2, this.f401254e);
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
        i16 i16Var = (i16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i16Var.f401253d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        i16Var.f401254e = aVar3.c(iIntValue);
        return 0;
    }
}
