package wq4;

/* loaded from: classes9.dex */
public class p5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407086d;

    /* renamed from: e, reason: collision with root package name */
    public int f407087e;

    /* renamed from: f, reason: collision with root package name */
    public int f407088f;

    /* renamed from: g, reason: collision with root package name */
    public int f407089g;

    /* renamed from: h, reason: collision with root package name */
    public long f407090h;

    /* renamed from: i, reason: collision with root package name */
    public String f407091i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f407092m;

    /* renamed from: n, reason: collision with root package name */
    public String f407093n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p5)) {
            return false;
        }
        p5 p5Var = (p5) fVar;
        return oy0.f.a(this.f407086d, p5Var.f407086d) && oy0.f.a(Integer.valueOf(this.f407087e), Integer.valueOf(p5Var.f407087e)) && oy0.f.a(Integer.valueOf(this.f407088f), Integer.valueOf(p5Var.f407088f)) && oy0.f.a(Integer.valueOf(this.f407089g), Integer.valueOf(p5Var.f407089g)) && oy0.f.a(Long.valueOf(this.f407090h), Long.valueOf(p5Var.f407090h)) && oy0.f.a(this.f407091i, p5Var.f407091i) && oy0.f.a(Boolean.valueOf(this.f407092m), Boolean.valueOf(p5Var.f407092m)) && oy0.f.a(this.f407093n, p5Var.f407093n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407086d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f407087e);
            aVar.e(3, this.f407088f);
            aVar.e(4, this.f407089g);
            aVar.h(5, this.f407090h);
            String str2 = this.f407091i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.a(7, this.f407092m);
            String str3 = this.f407093n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f407086d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f407087e) + gl5.a.e(3, this.f407088f) + gl5.a.e(4, this.f407089g) + gl5.a.h(5, this.f407090h);
            String str5 = this.f407091i;
            if (str5 != null) {
                iJ += gl5.a.j(6, str5);
            }
            int iA = iJ + gl5.a.a(7, this.f407092m);
            String str6 = this.f407093n;
            return str6 != null ? iA + gl5.a.j(8, str6) : iA;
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
        p5 p5Var = (p5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p5Var.f407086d = aVar3.k(iIntValue);
                return 0;
            case 2:
                p5Var.f407087e = aVar3.g(iIntValue);
                return 0;
            case 3:
                p5Var.f407088f = aVar3.g(iIntValue);
                return 0;
            case 4:
                p5Var.f407089g = aVar3.g(iIntValue);
                return 0;
            case 5:
                p5Var.f407090h = aVar3.i(iIntValue);
                return 0;
            case 6:
                p5Var.f407091i = aVar3.k(iIntValue);
                return 0;
            case 7:
                p5Var.f407092m = aVar3.c(iIntValue);
                return 0;
            case 8:
                p5Var.f407093n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
