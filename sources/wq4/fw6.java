package wq4;

/* loaded from: classes10.dex */
public class fw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399455d;

    /* renamed from: e, reason: collision with root package name */
    public String f399456e;

    /* renamed from: f, reason: collision with root package name */
    public String f399457f;

    /* renamed from: g, reason: collision with root package name */
    public String f399458g;

    /* renamed from: h, reason: collision with root package name */
    public int f399459h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399460i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f399461m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f399462n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f399463o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fw6)) {
            return false;
        }
        fw6 fw6Var = (fw6) fVar;
        return oy0.f.a(Integer.valueOf(this.f399455d), Integer.valueOf(fw6Var.f399455d)) && oy0.f.a(this.f399456e, fw6Var.f399456e) && oy0.f.a(this.f399457f, fw6Var.f399457f) && oy0.f.a(this.f399458g, fw6Var.f399458g) && oy0.f.a(Integer.valueOf(this.f399459h), Integer.valueOf(fw6Var.f399459h)) && oy0.f.a(this.f399460i, fw6Var.f399460i) && oy0.f.a(Boolean.valueOf(this.f399461m), Boolean.valueOf(fw6Var.f399461m)) && oy0.f.a(Boolean.valueOf(this.f399462n), Boolean.valueOf(fw6Var.f399462n)) && oy0.f.a(Boolean.valueOf(this.f399463o), Boolean.valueOf(fw6Var.f399463o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399455d);
            String str = this.f399456e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399457f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399458g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f399459h);
            com.tencent.mm.protobuf.g gVar = this.f399460i;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.a(7, this.f399461m);
            aVar.a(8, this.f399462n);
            aVar.a(9, this.f399463o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399455d) + 0;
            String str4 = this.f399456e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f399457f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f399458g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            int iE2 = iE + gl5.a.e(5, this.f399459h);
            com.tencent.mm.protobuf.g gVar2 = this.f399460i;
            if (gVar2 != null) {
                iE2 += gl5.a.b(6, gVar2);
            }
            return iE2 + gl5.a.a(7, this.f399461m) + gl5.a.a(8, this.f399462n) + gl5.a.a(9, this.f399463o);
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
        fw6 fw6Var = (fw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fw6Var.f399455d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fw6Var.f399456e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fw6Var.f399457f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fw6Var.f399458g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fw6Var.f399459h = aVar3.g(iIntValue);
                return 0;
            case 6:
                fw6Var.f399460i = aVar3.d(iIntValue);
                return 0;
            case 7:
                fw6Var.f399461m = aVar3.c(iIntValue);
                return 0;
            case 8:
                fw6Var.f399462n = aVar3.c(iIntValue);
                return 0;
            case 9:
                fw6Var.f399463o = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
