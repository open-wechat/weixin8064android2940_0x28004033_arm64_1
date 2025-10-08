package wq4;

/* loaded from: classes4.dex */
public class p06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406941d;

    /* renamed from: e, reason: collision with root package name */
    public int f406942e;

    /* renamed from: f, reason: collision with root package name */
    public int f406943f;

    /* renamed from: g, reason: collision with root package name */
    public long f406944g;

    /* renamed from: h, reason: collision with root package name */
    public int f406945h;

    /* renamed from: i, reason: collision with root package name */
    public int f406946i;

    /* renamed from: m, reason: collision with root package name */
    public String f406947m;

    /* renamed from: n, reason: collision with root package name */
    public String f406948n;

    /* renamed from: o, reason: collision with root package name */
    public String f406949o;

    /* renamed from: p, reason: collision with root package name */
    public String f406950p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p06)) {
            return false;
        }
        p06 p06Var = (p06) fVar;
        return oy0.f.a(Integer.valueOf(this.f406941d), Integer.valueOf(p06Var.f406941d)) && oy0.f.a(Integer.valueOf(this.f406942e), Integer.valueOf(p06Var.f406942e)) && oy0.f.a(Integer.valueOf(this.f406943f), Integer.valueOf(p06Var.f406943f)) && oy0.f.a(Long.valueOf(this.f406944g), Long.valueOf(p06Var.f406944g)) && oy0.f.a(Integer.valueOf(this.f406945h), Integer.valueOf(p06Var.f406945h)) && oy0.f.a(Integer.valueOf(this.f406946i), Integer.valueOf(p06Var.f406946i)) && oy0.f.a(this.f406947m, p06Var.f406947m) && oy0.f.a(this.f406948n, p06Var.f406948n) && oy0.f.a(this.f406949o, p06Var.f406949o) && oy0.f.a(this.f406950p, p06Var.f406950p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406941d);
            aVar.e(2, this.f406942e);
            aVar.e(3, this.f406943f);
            aVar.h(4, this.f406944g);
            aVar.e(5, this.f406945h);
            aVar.e(6, this.f406946i);
            String str = this.f406947m;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f406948n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f406949o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f406950p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406941d) + 0 + gl5.a.e(2, this.f406942e) + gl5.a.e(3, this.f406943f) + gl5.a.h(4, this.f406944g) + gl5.a.e(5, this.f406945h) + gl5.a.e(6, this.f406946i);
            String str5 = this.f406947m;
            if (str5 != null) {
                iE += gl5.a.j(7, str5);
            }
            String str6 = this.f406948n;
            if (str6 != null) {
                iE += gl5.a.j(8, str6);
            }
            String str7 = this.f406949o;
            if (str7 != null) {
                iE += gl5.a.j(9, str7);
            }
            String str8 = this.f406950p;
            return str8 != null ? iE + gl5.a.j(10, str8) : iE;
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
        p06 p06Var = (p06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p06Var.f406941d = aVar3.g(iIntValue);
                return 0;
            case 2:
                p06Var.f406942e = aVar3.g(iIntValue);
                return 0;
            case 3:
                p06Var.f406943f = aVar3.g(iIntValue);
                return 0;
            case 4:
                p06Var.f406944g = aVar3.i(iIntValue);
                return 0;
            case 5:
                p06Var.f406945h = aVar3.g(iIntValue);
                return 0;
            case 6:
                p06Var.f406946i = aVar3.g(iIntValue);
                return 0;
            case 7:
                p06Var.f406947m = aVar3.k(iIntValue);
                return 0;
            case 8:
                p06Var.f406948n = aVar3.k(iIntValue);
                return 0;
            case 9:
                p06Var.f406949o = aVar3.k(iIntValue);
                return 0;
            case 10:
                p06Var.f406950p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
