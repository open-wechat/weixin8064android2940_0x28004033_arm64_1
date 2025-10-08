package wq4;

/* loaded from: classes13.dex */
public class es4 extends com.tencent.mm.protobuf.f {

    /* renamed from: o, reason: collision with root package name */
    public String f398483o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f398484p;

    /* renamed from: d, reason: collision with root package name */
    public String f398475d = "";

    /* renamed from: e, reason: collision with root package name */
    public boolean f398476e = false;

    /* renamed from: f, reason: collision with root package name */
    public long f398477f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f398478g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f398479h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f398480i = -1;

    /* renamed from: m, reason: collision with root package name */
    public String f398481m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f398482n = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f398485q = "";

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof es4)) {
            return false;
        }
        es4 es4Var = (es4) fVar;
        return oy0.f.a(this.f398475d, es4Var.f398475d) && oy0.f.a(Boolean.valueOf(this.f398476e), Boolean.valueOf(es4Var.f398476e)) && oy0.f.a(Long.valueOf(this.f398477f), Long.valueOf(es4Var.f398477f)) && oy0.f.a(Long.valueOf(this.f398478g), Long.valueOf(es4Var.f398478g)) && oy0.f.a(Long.valueOf(this.f398479h), Long.valueOf(es4Var.f398479h)) && oy0.f.a(Integer.valueOf(this.f398480i), Integer.valueOf(es4Var.f398480i)) && oy0.f.a(this.f398481m, es4Var.f398481m) && oy0.f.a(Integer.valueOf(this.f398482n), Integer.valueOf(es4Var.f398482n)) && oy0.f.a(this.f398483o, es4Var.f398483o) && oy0.f.a(Boolean.valueOf(this.f398484p), Boolean.valueOf(es4Var.f398484p)) && oy0.f.a(this.f398485q, es4Var.f398485q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398475d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f398476e);
            aVar.h(3, this.f398477f);
            aVar.h(4, this.f398478g);
            aVar.h(5, this.f398479h);
            aVar.e(6, this.f398480i);
            String str2 = this.f398481m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f398482n);
            String str3 = this.f398483o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.a(10, this.f398484p);
            String str4 = this.f398485q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398475d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.a(2, this.f398476e) + gl5.a.h(3, this.f398477f) + gl5.a.h(4, this.f398478g) + gl5.a.h(5, this.f398479h) + gl5.a.e(6, this.f398480i);
            String str6 = this.f398481m;
            if (str6 != null) {
                iJ += gl5.a.j(7, str6);
            }
            int iE = iJ + gl5.a.e(8, this.f398482n);
            String str7 = this.f398483o;
            if (str7 != null) {
                iE += gl5.a.j(9, str7);
            }
            int iA = iE + gl5.a.a(10, this.f398484p);
            String str8 = this.f398485q;
            return str8 != null ? iA + gl5.a.j(11, str8) : iA;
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
        es4 es4Var = (es4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                es4Var.f398475d = aVar3.k(iIntValue);
                return 0;
            case 2:
                es4Var.f398476e = aVar3.c(iIntValue);
                return 0;
            case 3:
                es4Var.f398477f = aVar3.i(iIntValue);
                return 0;
            case 4:
                es4Var.f398478g = aVar3.i(iIntValue);
                return 0;
            case 5:
                es4Var.f398479h = aVar3.i(iIntValue);
                return 0;
            case 6:
                es4Var.f398480i = aVar3.g(iIntValue);
                return 0;
            case 7:
                es4Var.f398481m = aVar3.k(iIntValue);
                return 0;
            case 8:
                es4Var.f398482n = aVar3.g(iIntValue);
                return 0;
            case 9:
                es4Var.f398483o = aVar3.k(iIntValue);
                return 0;
            case 10:
                es4Var.f398484p = aVar3.c(iIntValue);
                return 0;
            case 11:
                es4Var.f398485q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
