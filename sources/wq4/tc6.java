package wq4;

/* loaded from: classes11.dex */
public class tc6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410672d;

    /* renamed from: e, reason: collision with root package name */
    public int f410673e;

    /* renamed from: f, reason: collision with root package name */
    public int f410674f;

    /* renamed from: g, reason: collision with root package name */
    public int f410675g;

    /* renamed from: h, reason: collision with root package name */
    public String f410676h;

    /* renamed from: i, reason: collision with root package name */
    public String f410677i;

    /* renamed from: m, reason: collision with root package name */
    public int f410678m;

    /* renamed from: n, reason: collision with root package name */
    public int f410679n;

    /* renamed from: o, reason: collision with root package name */
    public int f410680o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tc6)) {
            return false;
        }
        tc6 tc6Var = (tc6) fVar;
        return oy0.f.a(Integer.valueOf(this.f410672d), Integer.valueOf(tc6Var.f410672d)) && oy0.f.a(Integer.valueOf(this.f410673e), Integer.valueOf(tc6Var.f410673e)) && oy0.f.a(Integer.valueOf(this.f410674f), Integer.valueOf(tc6Var.f410674f)) && oy0.f.a(Integer.valueOf(this.f410675g), Integer.valueOf(tc6Var.f410675g)) && oy0.f.a(this.f410676h, tc6Var.f410676h) && oy0.f.a(this.f410677i, tc6Var.f410677i) && oy0.f.a(Integer.valueOf(this.f410678m), Integer.valueOf(tc6Var.f410678m)) && oy0.f.a(Integer.valueOf(this.f410679n), Integer.valueOf(tc6Var.f410679n)) && oy0.f.a(Integer.valueOf(this.f410680o), Integer.valueOf(tc6Var.f410680o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410672d);
            aVar.e(2, this.f410673e);
            aVar.e(3, this.f410674f);
            aVar.e(4, this.f410675g);
            String str = this.f410676h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f410677i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f410678m);
            aVar.e(8, this.f410679n);
            aVar.e(9, this.f410680o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410672d) + 0 + gl5.a.e(2, this.f410673e) + gl5.a.e(3, this.f410674f) + gl5.a.e(4, this.f410675g);
            String str3 = this.f410676h;
            if (str3 != null) {
                iE += gl5.a.j(5, str3);
            }
            String str4 = this.f410677i;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            return iE + gl5.a.e(7, this.f410678m) + gl5.a.e(8, this.f410679n) + gl5.a.e(9, this.f410680o);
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
        tc6 tc6Var = (tc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tc6Var.f410672d = aVar3.g(iIntValue);
                return 0;
            case 2:
                tc6Var.f410673e = aVar3.g(iIntValue);
                return 0;
            case 3:
                tc6Var.f410674f = aVar3.g(iIntValue);
                return 0;
            case 4:
                tc6Var.f410675g = aVar3.g(iIntValue);
                return 0;
            case 5:
                tc6Var.f410676h = aVar3.k(iIntValue);
                return 0;
            case 6:
                tc6Var.f410677i = aVar3.k(iIntValue);
                return 0;
            case 7:
                tc6Var.f410678m = aVar3.g(iIntValue);
                return 0;
            case 8:
                tc6Var.f410679n = aVar3.g(iIntValue);
                return 0;
            case 9:
                tc6Var.f410680o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
