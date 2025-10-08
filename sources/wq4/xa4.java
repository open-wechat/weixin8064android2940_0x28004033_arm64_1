package wq4;

/* loaded from: classes3.dex */
public class xa4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414160d;

    /* renamed from: e, reason: collision with root package name */
    public int f414161e;

    /* renamed from: f, reason: collision with root package name */
    public int f414162f;

    /* renamed from: g, reason: collision with root package name */
    public int f414163g;

    /* renamed from: h, reason: collision with root package name */
    public int f414164h;

    /* renamed from: i, reason: collision with root package name */
    public int f414165i;

    /* renamed from: m, reason: collision with root package name */
    public int f414166m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xa4)) {
            return false;
        }
        xa4 xa4Var = (xa4) fVar;
        return oy0.f.a(Integer.valueOf(this.f414160d), Integer.valueOf(xa4Var.f414160d)) && oy0.f.a(Integer.valueOf(this.f414161e), Integer.valueOf(xa4Var.f414161e)) && oy0.f.a(Integer.valueOf(this.f414162f), Integer.valueOf(xa4Var.f414162f)) && oy0.f.a(Integer.valueOf(this.f414163g), Integer.valueOf(xa4Var.f414163g)) && oy0.f.a(Integer.valueOf(this.f414164h), Integer.valueOf(xa4Var.f414164h)) && oy0.f.a(Integer.valueOf(this.f414165i), Integer.valueOf(xa4Var.f414165i)) && oy0.f.a(Integer.valueOf(this.f414166m), Integer.valueOf(xa4Var.f414166m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414160d);
            aVar.e(2, this.f414161e);
            aVar.e(3, this.f414162f);
            aVar.e(4, this.f414163g);
            aVar.e(5, this.f414164h);
            aVar.e(6, this.f414165i);
            aVar.e(7, this.f414166m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f414160d) + 0 + gl5.a.e(2, this.f414161e) + gl5.a.e(3, this.f414162f) + gl5.a.e(4, this.f414163g) + gl5.a.e(5, this.f414164h) + gl5.a.e(6, this.f414165i) + gl5.a.e(7, this.f414166m);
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
        xa4 xa4Var = (xa4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xa4Var.f414160d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xa4Var.f414161e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xa4Var.f414162f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xa4Var.f414163g = aVar3.g(iIntValue);
                return 0;
            case 5:
                xa4Var.f414164h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xa4Var.f414165i = aVar3.g(iIntValue);
                return 0;
            case 7:
                xa4Var.f414166m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
