package wq4;

/* loaded from: classes12.dex */
public class o8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f406359d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f406360e;

    /* renamed from: f, reason: collision with root package name */
    public int f406361f;

    /* renamed from: g, reason: collision with root package name */
    public int f406362g;

    /* renamed from: h, reason: collision with root package name */
    public int f406363h;

    /* renamed from: i, reason: collision with root package name */
    public int f406364i;

    /* renamed from: m, reason: collision with root package name */
    public int f406365m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f406366n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f406367o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f406368p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o8)) {
            return false;
        }
        o8 o8Var = (o8) fVar;
        return oy0.f.a(Boolean.valueOf(this.f406359d), Boolean.valueOf(o8Var.f406359d)) && oy0.f.a(Boolean.valueOf(this.f406360e), Boolean.valueOf(o8Var.f406360e)) && oy0.f.a(Integer.valueOf(this.f406361f), Integer.valueOf(o8Var.f406361f)) && oy0.f.a(Integer.valueOf(this.f406362g), Integer.valueOf(o8Var.f406362g)) && oy0.f.a(Integer.valueOf(this.f406363h), Integer.valueOf(o8Var.f406363h)) && oy0.f.a(Integer.valueOf(this.f406364i), Integer.valueOf(o8Var.f406364i)) && oy0.f.a(Integer.valueOf(this.f406365m), Integer.valueOf(o8Var.f406365m)) && oy0.f.a(Boolean.valueOf(this.f406366n), Boolean.valueOf(o8Var.f406366n)) && oy0.f.a(Boolean.valueOf(this.f406367o), Boolean.valueOf(o8Var.f406367o)) && oy0.f.a(Boolean.valueOf(this.f406368p), Boolean.valueOf(o8Var.f406368p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f406359d);
            aVar.a(2, this.f406360e);
            aVar.e(3, this.f406361f);
            aVar.e(4, this.f406362g);
            aVar.e(5, this.f406363h);
            aVar.e(6, this.f406364i);
            aVar.e(7, this.f406365m);
            aVar.a(8, this.f406366n);
            aVar.a(9, this.f406367o);
            aVar.a(10, this.f406368p);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f406359d) + 0 + gl5.a.a(2, this.f406360e) + gl5.a.e(3, this.f406361f) + gl5.a.e(4, this.f406362g) + gl5.a.e(5, this.f406363h) + gl5.a.e(6, this.f406364i) + gl5.a.e(7, this.f406365m) + gl5.a.a(8, this.f406366n) + gl5.a.a(9, this.f406367o) + gl5.a.a(10, this.f406368p);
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
        o8 o8Var = (o8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                o8Var.f406359d = aVar3.c(iIntValue);
                return 0;
            case 2:
                o8Var.f406360e = aVar3.c(iIntValue);
                return 0;
            case 3:
                o8Var.f406361f = aVar3.g(iIntValue);
                return 0;
            case 4:
                o8Var.f406362g = aVar3.g(iIntValue);
                return 0;
            case 5:
                o8Var.f406363h = aVar3.g(iIntValue);
                return 0;
            case 6:
                o8Var.f406364i = aVar3.g(iIntValue);
                return 0;
            case 7:
                o8Var.f406365m = aVar3.g(iIntValue);
                return 0;
            case 8:
                o8Var.f406366n = aVar3.c(iIntValue);
                return 0;
            case 9:
                o8Var.f406367o = aVar3.c(iIntValue);
                return 0;
            case 10:
                o8Var.f406368p = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
