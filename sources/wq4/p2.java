package wq4;

/* loaded from: classes4.dex */
public class p2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f406985d;

    /* renamed from: e, reason: collision with root package name */
    public float f406986e;

    /* renamed from: f, reason: collision with root package name */
    public float f406987f;

    /* renamed from: g, reason: collision with root package name */
    public float f406988g;

    /* renamed from: h, reason: collision with root package name */
    public float f406989h;

    /* renamed from: i, reason: collision with root package name */
    public float f406990i;

    /* renamed from: m, reason: collision with root package name */
    public float f406991m;

    /* renamed from: n, reason: collision with root package name */
    public float f406992n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p2)) {
            return false;
        }
        p2 p2Var = (p2) fVar;
        return oy0.f.a(Float.valueOf(this.f406985d), Float.valueOf(p2Var.f406985d)) && oy0.f.a(Float.valueOf(this.f406986e), Float.valueOf(p2Var.f406986e)) && oy0.f.a(Float.valueOf(this.f406987f), Float.valueOf(p2Var.f406987f)) && oy0.f.a(Float.valueOf(this.f406988g), Float.valueOf(p2Var.f406988g)) && oy0.f.a(Float.valueOf(this.f406989h), Float.valueOf(p2Var.f406989h)) && oy0.f.a(Float.valueOf(this.f406990i), Float.valueOf(p2Var.f406990i)) && oy0.f.a(Float.valueOf(this.f406991m), Float.valueOf(p2Var.f406991m)) && oy0.f.a(Float.valueOf(this.f406992n), Float.valueOf(p2Var.f406992n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f406985d);
            aVar.d(2, this.f406986e);
            aVar.d(3, this.f406987f);
            aVar.d(4, this.f406988g);
            aVar.d(5, this.f406989h);
            aVar.d(6, this.f406990i);
            aVar.d(7, this.f406991m);
            aVar.d(8, this.f406992n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f406985d) + 0 + gl5.a.d(2, this.f406986e) + gl5.a.d(3, this.f406987f) + gl5.a.d(4, this.f406988g) + gl5.a.d(5, this.f406989h) + gl5.a.d(6, this.f406990i) + gl5.a.d(7, this.f406991m) + gl5.a.d(8, this.f406992n);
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
        p2 p2Var = (p2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p2Var.f406985d = aVar3.f(iIntValue);
                return 0;
            case 2:
                p2Var.f406986e = aVar3.f(iIntValue);
                return 0;
            case 3:
                p2Var.f406987f = aVar3.f(iIntValue);
                return 0;
            case 4:
                p2Var.f406988g = aVar3.f(iIntValue);
                return 0;
            case 5:
                p2Var.f406989h = aVar3.f(iIntValue);
                return 0;
            case 6:
                p2Var.f406990i = aVar3.f(iIntValue);
                return 0;
            case 7:
                p2Var.f406991m = aVar3.f(iIntValue);
                return 0;
            case 8:
                p2Var.f406992n = aVar3.f(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
