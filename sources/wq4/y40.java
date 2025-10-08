package wq4;

/* loaded from: classes8.dex */
public class y40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f414886d;

    /* renamed from: e, reason: collision with root package name */
    public long f414887e;

    /* renamed from: f, reason: collision with root package name */
    public int f414888f;

    /* renamed from: g, reason: collision with root package name */
    public int f414889g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y40)) {
            return false;
        }
        y40 y40Var = (y40) fVar;
        return oy0.f.a(Long.valueOf(this.f414886d), Long.valueOf(y40Var.f414886d)) && oy0.f.a(Long.valueOf(this.f414887e), Long.valueOf(y40Var.f414887e)) && oy0.f.a(Integer.valueOf(this.f414888f), Integer.valueOf(y40Var.f414888f)) && oy0.f.a(Integer.valueOf(this.f414889g), Integer.valueOf(y40Var.f414889g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f414886d);
            aVar.h(2, this.f414887e);
            aVar.e(3, this.f414888f);
            aVar.e(4, this.f414889g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f414886d) + 0 + gl5.a.h(2, this.f414887e) + gl5.a.e(3, this.f414888f) + gl5.a.e(4, this.f414889g);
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
        y40 y40Var = (y40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y40Var.f414886d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            y40Var.f414887e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y40Var.f414888f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        y40Var.f414889g = aVar3.g(iIntValue);
        return 0;
    }
}
