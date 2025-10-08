package wq4;

/* loaded from: classes14.dex */
public class w1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f413047d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f413048e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f413049f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f413050g = false;

    /* renamed from: h, reason: collision with root package name */
    public String f413051h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f413052i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f413053m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f413054n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f413055o = -1;

    /* renamed from: p, reason: collision with root package name */
    public String f413056p = "";

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) fVar;
        return oy0.f.a(Boolean.valueOf(this.f413047d), Boolean.valueOf(w1Var.f413047d)) && oy0.f.a(Boolean.valueOf(this.f413048e), Boolean.valueOf(w1Var.f413048e)) && oy0.f.a(Boolean.valueOf(this.f413049f), Boolean.valueOf(w1Var.f413049f)) && oy0.f.a(Boolean.valueOf(this.f413050g), Boolean.valueOf(w1Var.f413050g)) && oy0.f.a(this.f413051h, w1Var.f413051h) && oy0.f.a(this.f413052i, w1Var.f413052i) && oy0.f.a(this.f413053m, w1Var.f413053m) && oy0.f.a(this.f413054n, w1Var.f413054n) && oy0.f.a(Integer.valueOf(this.f413055o), Integer.valueOf(w1Var.f413055o)) && oy0.f.a(this.f413056p, w1Var.f413056p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f413047d);
            aVar.a(2, this.f413048e);
            aVar.a(3, this.f413049f);
            aVar.a(4, this.f413050g);
            String str = this.f413051h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f413052i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f413053m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f413054n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f413055o);
            String str5 = this.f413056p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f413047d) + 0 + gl5.a.a(2, this.f413048e) + gl5.a.a(3, this.f413049f) + gl5.a.a(4, this.f413050g);
            String str6 = this.f413051h;
            if (str6 != null) {
                iA += gl5.a.j(5, str6);
            }
            String str7 = this.f413052i;
            if (str7 != null) {
                iA += gl5.a.j(6, str7);
            }
            String str8 = this.f413053m;
            if (str8 != null) {
                iA += gl5.a.j(7, str8);
            }
            String str9 = this.f413054n;
            if (str9 != null) {
                iA += gl5.a.j(8, str9);
            }
            int iE = iA + gl5.a.e(9, this.f413055o);
            String str10 = this.f413056p;
            return str10 != null ? iE + gl5.a.j(10, str10) : iE;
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
        w1 w1Var = (w1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w1Var.f413047d = aVar3.c(iIntValue);
                return 0;
            case 2:
                w1Var.f413048e = aVar3.c(iIntValue);
                return 0;
            case 3:
                w1Var.f413049f = aVar3.c(iIntValue);
                return 0;
            case 4:
                w1Var.f413050g = aVar3.c(iIntValue);
                return 0;
            case 5:
                w1Var.f413051h = aVar3.k(iIntValue);
                return 0;
            case 6:
                w1Var.f413052i = aVar3.k(iIntValue);
                return 0;
            case 7:
                w1Var.f413053m = aVar3.k(iIntValue);
                return 0;
            case 8:
                w1Var.f413054n = aVar3.k(iIntValue);
                return 0;
            case 9:
                w1Var.f413055o = aVar3.g(iIntValue);
                return 0;
            case 10:
                w1Var.f413056p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
