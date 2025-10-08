package wq4;

/* loaded from: classes2.dex */
public class a5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394441d;

    /* renamed from: e, reason: collision with root package name */
    public int f394442e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a5)) {
            return false;
        }
        a5 a5Var = (a5) fVar;
        return oy0.f.a(Integer.valueOf(this.f394441d), Integer.valueOf(a5Var.f394441d)) && oy0.f.a(Integer.valueOf(this.f394442e), Integer.valueOf(a5Var.f394442e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394441d);
            aVar.e(2, this.f394442e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f394441d) + 0 + gl5.a.e(2, this.f394442e);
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
        a5 a5Var = (a5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a5Var.f394441d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        a5Var.f394442e = aVar3.g(iIntValue);
        return 0;
    }
}
