package wq4;

/* loaded from: classes8.dex */
public class p1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406952d;

    /* renamed from: e, reason: collision with root package name */
    public int f406953e;

    /* renamed from: f, reason: collision with root package name */
    public int f406954f;

    /* renamed from: g, reason: collision with root package name */
    public int f406955g;

    /* renamed from: h, reason: collision with root package name */
    public int f406956h;

    /* renamed from: i, reason: collision with root package name */
    public int f406957i;

    /* renamed from: m, reason: collision with root package name */
    public int f406958m;

    /* renamed from: n, reason: collision with root package name */
    public int f406959n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) fVar;
        return oy0.f.a(Integer.valueOf(this.f406952d), Integer.valueOf(p1Var.f406952d)) && oy0.f.a(Integer.valueOf(this.f406953e), Integer.valueOf(p1Var.f406953e)) && oy0.f.a(Integer.valueOf(this.f406954f), Integer.valueOf(p1Var.f406954f)) && oy0.f.a(Integer.valueOf(this.f406955g), Integer.valueOf(p1Var.f406955g)) && oy0.f.a(Integer.valueOf(this.f406956h), Integer.valueOf(p1Var.f406956h)) && oy0.f.a(Integer.valueOf(this.f406957i), Integer.valueOf(p1Var.f406957i)) && oy0.f.a(Integer.valueOf(this.f406958m), Integer.valueOf(p1Var.f406958m)) && oy0.f.a(Integer.valueOf(this.f406959n), Integer.valueOf(p1Var.f406959n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406952d);
            aVar.e(2, this.f406953e);
            aVar.e(3, this.f406954f);
            aVar.e(4, this.f406955g);
            aVar.e(5, this.f406956h);
            aVar.e(6, this.f406957i);
            aVar.e(7, this.f406958m);
            aVar.e(8, this.f406959n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f406952d) + 0 + gl5.a.e(2, this.f406953e) + gl5.a.e(3, this.f406954f) + gl5.a.e(4, this.f406955g) + gl5.a.e(5, this.f406956h) + gl5.a.e(6, this.f406957i) + gl5.a.e(7, this.f406958m) + gl5.a.e(8, this.f406959n);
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
        p1 p1Var = (p1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p1Var.f406952d = aVar3.g(iIntValue);
                return 0;
            case 2:
                p1Var.f406953e = aVar3.g(iIntValue);
                return 0;
            case 3:
                p1Var.f406954f = aVar3.g(iIntValue);
                return 0;
            case 4:
                p1Var.f406955g = aVar3.g(iIntValue);
                return 0;
            case 5:
                p1Var.f406956h = aVar3.g(iIntValue);
                return 0;
            case 6:
                p1Var.f406957i = aVar3.g(iIntValue);
                return 0;
            case 7:
                p1Var.f406958m = aVar3.g(iIntValue);
                return 0;
            case 8:
                p1Var.f406959n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
