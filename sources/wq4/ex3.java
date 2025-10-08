package wq4;

/* loaded from: classes4.dex */
public class ex3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398576d;

    /* renamed from: e, reason: collision with root package name */
    public String f398577e;

    /* renamed from: f, reason: collision with root package name */
    public String f398578f;

    /* renamed from: g, reason: collision with root package name */
    public String f398579g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f398580h;

    /* renamed from: i, reason: collision with root package name */
    public float f398581i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f398582m;

    /* renamed from: n, reason: collision with root package name */
    public String f398583n;

    /* renamed from: o, reason: collision with root package name */
    public String f398584o;

    /* renamed from: p, reason: collision with root package name */
    public String f398585p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ex3)) {
            return false;
        }
        ex3 ex3Var = (ex3) fVar;
        return oy0.f.a(this.f398576d, ex3Var.f398576d) && oy0.f.a(this.f398577e, ex3Var.f398577e) && oy0.f.a(this.f398578f, ex3Var.f398578f) && oy0.f.a(this.f398579g, ex3Var.f398579g) && oy0.f.a(Boolean.valueOf(this.f398580h), Boolean.valueOf(ex3Var.f398580h)) && oy0.f.a(Float.valueOf(this.f398581i), Float.valueOf(ex3Var.f398581i)) && oy0.f.a(Boolean.valueOf(this.f398582m), Boolean.valueOf(ex3Var.f398582m)) && oy0.f.a(this.f398583n, ex3Var.f398583n) && oy0.f.a(this.f398584o, ex3Var.f398584o) && oy0.f.a(this.f398585p, ex3Var.f398585p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398576d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398577e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398578f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398579g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.a(5, this.f398580h);
            aVar.d(6, this.f398581i);
            aVar.a(7, this.f398582m);
            String str5 = this.f398583n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f398584o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f398585p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f398576d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f398577e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f398578f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f398579g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            int iA = iJ + gl5.a.a(5, this.f398580h) + gl5.a.d(6, this.f398581i) + gl5.a.a(7, this.f398582m);
            String str12 = this.f398583n;
            if (str12 != null) {
                iA += gl5.a.j(8, str12);
            }
            String str13 = this.f398584o;
            if (str13 != null) {
                iA += gl5.a.j(9, str13);
            }
            String str14 = this.f398585p;
            return str14 != null ? iA + gl5.a.j(10, str14) : iA;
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
        ex3 ex3Var = (ex3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ex3Var.f398576d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ex3Var.f398577e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ex3Var.f398578f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ex3Var.f398579g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ex3Var.f398580h = aVar3.c(iIntValue);
                return 0;
            case 6:
                ex3Var.f398581i = aVar3.f(iIntValue);
                return 0;
            case 7:
                ex3Var.f398582m = aVar3.c(iIntValue);
                return 0;
            case 8:
                ex3Var.f398583n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ex3Var.f398584o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ex3Var.f398585p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
