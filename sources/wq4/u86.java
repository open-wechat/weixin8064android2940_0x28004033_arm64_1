package wq4;

/* loaded from: classes8.dex */
public class u86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411413d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f411414e;

    /* renamed from: f, reason: collision with root package name */
    public int f411415f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u86)) {
            return false;
        }
        u86 u86Var = (u86) fVar;
        return oy0.f.a(Integer.valueOf(this.f411413d), Integer.valueOf(u86Var.f411413d)) && oy0.f.a(Boolean.valueOf(this.f411414e), Boolean.valueOf(u86Var.f411414e)) && oy0.f.a(Integer.valueOf(this.f411415f), Integer.valueOf(u86Var.f411415f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411413d);
            aVar.a(2, this.f411414e);
            aVar.e(3, this.f411415f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f411413d) + 0 + gl5.a.a(2, this.f411414e) + gl5.a.e(3, this.f411415f);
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
        u86 u86Var = (u86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u86Var.f411413d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            u86Var.f411414e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        u86Var.f411415f = aVar3.g(iIntValue);
        return 0;
    }
}
