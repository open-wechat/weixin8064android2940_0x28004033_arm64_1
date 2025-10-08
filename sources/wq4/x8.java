package wq4;

/* loaded from: classes2.dex */
public class x8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414082d;

    /* renamed from: e, reason: collision with root package name */
    public long f414083e;

    /* renamed from: f, reason: collision with root package name */
    public int f414084f;

    /* renamed from: g, reason: collision with root package name */
    public int f414085g;

    /* renamed from: h, reason: collision with root package name */
    public int f414086h;

    /* renamed from: i, reason: collision with root package name */
    public long f414087i;

    /* renamed from: m, reason: collision with root package name */
    public int f414088m;

    /* renamed from: n, reason: collision with root package name */
    public String f414089n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) fVar;
        return oy0.f.a(this.f414082d, x8Var.f414082d) && oy0.f.a(Long.valueOf(this.f414083e), Long.valueOf(x8Var.f414083e)) && oy0.f.a(Integer.valueOf(this.f414084f), Integer.valueOf(x8Var.f414084f)) && oy0.f.a(Integer.valueOf(this.f414085g), Integer.valueOf(x8Var.f414085g)) && oy0.f.a(Integer.valueOf(this.f414086h), Integer.valueOf(x8Var.f414086h)) && oy0.f.a(Long.valueOf(this.f414087i), Long.valueOf(x8Var.f414087i)) && oy0.f.a(Integer.valueOf(this.f414088m), Integer.valueOf(x8Var.f414088m)) && oy0.f.a(this.f414089n, x8Var.f414089n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414082d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f414083e);
            aVar.e(3, this.f414084f);
            aVar.e(4, this.f414085g);
            aVar.e(5, this.f414086h);
            aVar.h(6, this.f414087i);
            aVar.e(7, this.f414088m);
            String str2 = this.f414089n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f414082d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f414083e) + gl5.a.e(3, this.f414084f) + gl5.a.e(4, this.f414085g) + gl5.a.e(5, this.f414086h) + gl5.a.h(6, this.f414087i) + gl5.a.e(7, this.f414088m);
            String str4 = this.f414089n;
            return str4 != null ? iJ + gl5.a.j(8, str4) : iJ;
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
        x8 x8Var = (x8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x8Var.f414082d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x8Var.f414083e = aVar3.i(iIntValue);
                return 0;
            case 3:
                x8Var.f414084f = aVar3.g(iIntValue);
                return 0;
            case 4:
                x8Var.f414085g = aVar3.g(iIntValue);
                return 0;
            case 5:
                x8Var.f414086h = aVar3.g(iIntValue);
                return 0;
            case 6:
                x8Var.f414087i = aVar3.i(iIntValue);
                return 0;
            case 7:
                x8Var.f414088m = aVar3.g(iIntValue);
                return 0;
            case 8:
                x8Var.f414089n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
