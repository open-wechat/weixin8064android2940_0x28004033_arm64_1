package wq4;

/* loaded from: classes4.dex */
public class ix5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f401958d;

    /* renamed from: e, reason: collision with root package name */
    public float f401959e;

    /* renamed from: f, reason: collision with root package name */
    public float f401960f;

    /* renamed from: g, reason: collision with root package name */
    public float f401961g;

    /* renamed from: h, reason: collision with root package name */
    public int f401962h;

    /* renamed from: i, reason: collision with root package name */
    public long f401963i;

    /* renamed from: m, reason: collision with root package name */
    public long f401964m;

    /* renamed from: n, reason: collision with root package name */
    public float f401965n;

    /* renamed from: o, reason: collision with root package name */
    public int f401966o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ix5)) {
            return false;
        }
        ix5 ix5Var = (ix5) fVar;
        return oy0.f.a(Float.valueOf(this.f401958d), Float.valueOf(ix5Var.f401958d)) && oy0.f.a(Float.valueOf(this.f401959e), Float.valueOf(ix5Var.f401959e)) && oy0.f.a(Float.valueOf(this.f401960f), Float.valueOf(ix5Var.f401960f)) && oy0.f.a(Float.valueOf(this.f401961g), Float.valueOf(ix5Var.f401961g)) && oy0.f.a(Integer.valueOf(this.f401962h), Integer.valueOf(ix5Var.f401962h)) && oy0.f.a(Long.valueOf(this.f401963i), Long.valueOf(ix5Var.f401963i)) && oy0.f.a(Long.valueOf(this.f401964m), Long.valueOf(ix5Var.f401964m)) && oy0.f.a(Float.valueOf(this.f401965n), Float.valueOf(ix5Var.f401965n)) && oy0.f.a(Integer.valueOf(this.f401966o), Integer.valueOf(ix5Var.f401966o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f401958d);
            aVar.d(2, this.f401959e);
            aVar.d(3, this.f401960f);
            aVar.d(4, this.f401961g);
            aVar.e(5, this.f401962h);
            aVar.h(6, this.f401963i);
            aVar.h(7, this.f401964m);
            aVar.d(8, this.f401965n);
            aVar.e(9, this.f401966o);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f401958d) + 0 + gl5.a.d(2, this.f401959e) + gl5.a.d(3, this.f401960f) + gl5.a.d(4, this.f401961g) + gl5.a.e(5, this.f401962h) + gl5.a.h(6, this.f401963i) + gl5.a.h(7, this.f401964m) + gl5.a.d(8, this.f401965n) + gl5.a.e(9, this.f401966o);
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
        ix5 ix5Var = (ix5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ix5Var.f401958d = aVar3.f(iIntValue);
                return 0;
            case 2:
                ix5Var.f401959e = aVar3.f(iIntValue);
                return 0;
            case 3:
                ix5Var.f401960f = aVar3.f(iIntValue);
                return 0;
            case 4:
                ix5Var.f401961g = aVar3.f(iIntValue);
                return 0;
            case 5:
                ix5Var.f401962h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ix5Var.f401963i = aVar3.i(iIntValue);
                return 0;
            case 7:
                ix5Var.f401964m = aVar3.i(iIntValue);
                return 0;
            case 8:
                ix5Var.f401965n = aVar3.f(iIntValue);
                return 0;
            case 9:
                ix5Var.f401966o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
