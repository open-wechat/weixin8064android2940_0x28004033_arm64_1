package wq4;

/* loaded from: classes12.dex */
public class yj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415280d;

    /* renamed from: e, reason: collision with root package name */
    public int f415281e;

    /* renamed from: f, reason: collision with root package name */
    public int f415282f;

    /* renamed from: g, reason: collision with root package name */
    public int f415283g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yj6)) {
            return false;
        }
        yj6 yj6Var = (yj6) fVar;
        return oy0.f.a(Integer.valueOf(this.f415280d), Integer.valueOf(yj6Var.f415280d)) && oy0.f.a(Integer.valueOf(this.f415281e), Integer.valueOf(yj6Var.f415281e)) && oy0.f.a(Integer.valueOf(this.f415282f), Integer.valueOf(yj6Var.f415282f)) && oy0.f.a(Integer.valueOf(this.f415283g), Integer.valueOf(yj6Var.f415283g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415280d);
            aVar.e(2, this.f415281e);
            aVar.e(3, this.f415282f);
            aVar.e(4, this.f415283g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f415280d) + 0 + gl5.a.e(2, this.f415281e) + gl5.a.e(3, this.f415282f) + gl5.a.e(4, this.f415283g);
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
        yj6 yj6Var = (yj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yj6Var.f415280d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yj6Var.f415281e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            yj6Var.f415282f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        yj6Var.f415283g = aVar3.g(iIntValue);
        return 0;
    }
}
