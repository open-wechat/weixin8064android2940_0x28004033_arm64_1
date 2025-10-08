package wq4;

/* loaded from: classes9.dex */
public class n85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405500d;

    /* renamed from: e, reason: collision with root package name */
    public int f405501e;

    /* renamed from: f, reason: collision with root package name */
    public String f405502f;

    /* renamed from: g, reason: collision with root package name */
    public int f405503g;

    /* renamed from: h, reason: collision with root package name */
    public int f405504h;

    /* renamed from: i, reason: collision with root package name */
    public int f405505i;

    /* renamed from: m, reason: collision with root package name */
    public String f405506m;

    /* renamed from: n, reason: collision with root package name */
    public String f405507n;

    /* renamed from: o, reason: collision with root package name */
    public int f405508o;

    /* renamed from: p, reason: collision with root package name */
    public int f405509p;

    /* renamed from: q, reason: collision with root package name */
    public String f405510q;

    /* renamed from: r, reason: collision with root package name */
    public long f405511r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n85)) {
            return false;
        }
        n85 n85Var = (n85) fVar;
        return oy0.f.a(Integer.valueOf(this.f405500d), Integer.valueOf(n85Var.f405500d)) && oy0.f.a(Integer.valueOf(this.f405501e), Integer.valueOf(n85Var.f405501e)) && oy0.f.a(this.f405502f, n85Var.f405502f) && oy0.f.a(Integer.valueOf(this.f405503g), Integer.valueOf(n85Var.f405503g)) && oy0.f.a(Integer.valueOf(this.f405504h), Integer.valueOf(n85Var.f405504h)) && oy0.f.a(Integer.valueOf(this.f405505i), Integer.valueOf(n85Var.f405505i)) && oy0.f.a(this.f405506m, n85Var.f405506m) && oy0.f.a(this.f405507n, n85Var.f405507n) && oy0.f.a(Integer.valueOf(this.f405508o), Integer.valueOf(n85Var.f405508o)) && oy0.f.a(Integer.valueOf(this.f405509p), Integer.valueOf(n85Var.f405509p)) && oy0.f.a(this.f405510q, n85Var.f405510q) && oy0.f.a(Long.valueOf(this.f405511r), Long.valueOf(n85Var.f405511r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405500d);
            aVar.e(2, this.f405501e);
            String str = this.f405502f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f405503g);
            aVar.e(5, this.f405504h);
            aVar.e(6, this.f405505i);
            String str2 = this.f405506m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f405507n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f405508o);
            aVar.e(10, this.f405509p);
            String str4 = this.f405510q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            aVar.h(12, this.f405511r);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405500d) + 0 + gl5.a.e(2, this.f405501e);
            String str5 = this.f405502f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            int iE2 = iE + gl5.a.e(4, this.f405503g) + gl5.a.e(5, this.f405504h) + gl5.a.e(6, this.f405505i);
            String str6 = this.f405506m;
            if (str6 != null) {
                iE2 += gl5.a.j(7, str6);
            }
            String str7 = this.f405507n;
            if (str7 != null) {
                iE2 += gl5.a.j(8, str7);
            }
            int iE3 = iE2 + gl5.a.e(9, this.f405508o) + gl5.a.e(10, this.f405509p);
            String str8 = this.f405510q;
            if (str8 != null) {
                iE3 += gl5.a.j(11, str8);
            }
            return iE3 + gl5.a.h(12, this.f405511r);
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
        n85 n85Var = (n85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n85Var.f405500d = aVar3.g(iIntValue);
                return 0;
            case 2:
                n85Var.f405501e = aVar3.g(iIntValue);
                return 0;
            case 3:
                n85Var.f405502f = aVar3.k(iIntValue);
                return 0;
            case 4:
                n85Var.f405503g = aVar3.g(iIntValue);
                return 0;
            case 5:
                n85Var.f405504h = aVar3.g(iIntValue);
                return 0;
            case 6:
                n85Var.f405505i = aVar3.g(iIntValue);
                return 0;
            case 7:
                n85Var.f405506m = aVar3.k(iIntValue);
                return 0;
            case 8:
                n85Var.f405507n = aVar3.k(iIntValue);
                return 0;
            case 9:
                n85Var.f405508o = aVar3.g(iIntValue);
                return 0;
            case 10:
                n85Var.f405509p = aVar3.g(iIntValue);
                return 0;
            case 11:
                n85Var.f405510q = aVar3.k(iIntValue);
                return 0;
            case 12:
                n85Var.f405511r = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
