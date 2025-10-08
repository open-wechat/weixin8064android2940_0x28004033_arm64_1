package wq4;

/* loaded from: classes7.dex */
public class fd5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398990d;

    /* renamed from: e, reason: collision with root package name */
    public long f398991e;

    /* renamed from: f, reason: collision with root package name */
    public int f398992f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f398993g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f398994h;

    /* renamed from: i, reason: collision with root package name */
    public int f398995i;

    /* renamed from: m, reason: collision with root package name */
    public int f398996m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f398997n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fd5)) {
            return false;
        }
        fd5 fd5Var = (fd5) fVar;
        return oy0.f.a(this.f398990d, fd5Var.f398990d) && oy0.f.a(Long.valueOf(this.f398991e), Long.valueOf(fd5Var.f398991e)) && oy0.f.a(Integer.valueOf(this.f398992f), Integer.valueOf(fd5Var.f398992f)) && oy0.f.a(Boolean.valueOf(this.f398993g), Boolean.valueOf(fd5Var.f398993g)) && oy0.f.a(Boolean.valueOf(this.f398994h), Boolean.valueOf(fd5Var.f398994h)) && oy0.f.a(Integer.valueOf(this.f398995i), Integer.valueOf(fd5Var.f398995i)) && oy0.f.a(Integer.valueOf(this.f398996m), Integer.valueOf(fd5Var.f398996m)) && oy0.f.a(Boolean.valueOf(this.f398997n), Boolean.valueOf(fd5Var.f398997n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398990d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f398991e);
            aVar.e(3, this.f398992f);
            aVar.a(4, this.f398993g);
            aVar.a(5, this.f398994h);
            aVar.e(6, this.f398995i);
            aVar.e(7, this.f398996m);
            aVar.a(8, this.f398997n);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f398990d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f398991e) + gl5.a.e(3, this.f398992f) + gl5.a.a(4, this.f398993g) + gl5.a.a(5, this.f398994h) + gl5.a.e(6, this.f398995i) + gl5.a.e(7, this.f398996m) + gl5.a.a(8, this.f398997n);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        fd5 fd5Var = (fd5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fd5Var.f398990d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fd5Var.f398991e = aVar3.i(iIntValue);
                return 0;
            case 3:
                fd5Var.f398992f = aVar3.g(iIntValue);
                return 0;
            case 4:
                fd5Var.f398993g = aVar3.c(iIntValue);
                return 0;
            case 5:
                fd5Var.f398994h = aVar3.c(iIntValue);
                return 0;
            case 6:
                fd5Var.f398995i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fd5Var.f398996m = aVar3.g(iIntValue);
                return 0;
            case 8:
                fd5Var.f398997n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
