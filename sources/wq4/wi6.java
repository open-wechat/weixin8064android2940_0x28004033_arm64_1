package wq4;

/* loaded from: classes2.dex */
public class wi6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413461d;

    /* renamed from: e, reason: collision with root package name */
    public int f413462e;

    /* renamed from: f, reason: collision with root package name */
    public long f413463f;

    /* renamed from: g, reason: collision with root package name */
    public int f413464g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wi6)) {
            return false;
        }
        wi6 wi6Var = (wi6) fVar;
        return oy0.f.a(Integer.valueOf(this.f413461d), Integer.valueOf(wi6Var.f413461d)) && oy0.f.a(Integer.valueOf(this.f413462e), Integer.valueOf(wi6Var.f413462e)) && oy0.f.a(Long.valueOf(this.f413463f), Long.valueOf(wi6Var.f413463f)) && oy0.f.a(Integer.valueOf(this.f413464g), Integer.valueOf(wi6Var.f413464g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413461d);
            aVar.e(2, this.f413462e);
            aVar.h(3, this.f413463f);
            aVar.e(4, this.f413464g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f413461d) + 0 + gl5.a.e(2, this.f413462e) + gl5.a.h(3, this.f413463f) + gl5.a.e(4, this.f413464g);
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
        wi6 wi6Var = (wi6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wi6Var.f413461d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wi6Var.f413462e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wi6Var.f413463f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        wi6Var.f413464g = aVar3.g(iIntValue);
        return 0;
    }
}
