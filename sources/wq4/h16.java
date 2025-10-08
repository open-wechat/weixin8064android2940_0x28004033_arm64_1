package wq4;

/* loaded from: classes10.dex */
public class h16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f400457d;

    /* renamed from: e, reason: collision with root package name */
    public int f400458e;

    /* renamed from: f, reason: collision with root package name */
    public int f400459f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h16)) {
            return false;
        }
        h16 h16Var = (h16) fVar;
        return oy0.f.a(Boolean.valueOf(this.f400457d), Boolean.valueOf(h16Var.f400457d)) && oy0.f.a(Integer.valueOf(this.f400458e), Integer.valueOf(h16Var.f400458e)) && oy0.f.a(Integer.valueOf(this.f400459f), Integer.valueOf(h16Var.f400459f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f400457d);
            aVar.e(2, this.f400458e);
            aVar.e(3, this.f400459f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f400457d) + 0 + gl5.a.e(2, this.f400458e) + gl5.a.e(3, this.f400459f);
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
        h16 h16Var = (h16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h16Var.f400457d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h16Var.f400458e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        h16Var.f400459f = aVar3.g(iIntValue);
        return 0;
    }
}
