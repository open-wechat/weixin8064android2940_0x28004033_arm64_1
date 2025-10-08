package wq4;

/* loaded from: classes7.dex */
public class hx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401137d;

    /* renamed from: e, reason: collision with root package name */
    public String f401138e;

    /* renamed from: f, reason: collision with root package name */
    public String f401139f;

    /* renamed from: g, reason: collision with root package name */
    public int f401140g;

    /* renamed from: h, reason: collision with root package name */
    public String f401141h;

    /* renamed from: i, reason: collision with root package name */
    public int f401142i;

    /* renamed from: m, reason: collision with root package name */
    public int f401143m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hx6)) {
            return false;
        }
        hx6 hx6Var = (hx6) fVar;
        return oy0.f.a(Integer.valueOf(this.f401137d), Integer.valueOf(hx6Var.f401137d)) && oy0.f.a(this.f401138e, hx6Var.f401138e) && oy0.f.a(this.f401139f, hx6Var.f401139f) && oy0.f.a(Integer.valueOf(this.f401140g), Integer.valueOf(hx6Var.f401140g)) && oy0.f.a(this.f401141h, hx6Var.f401141h) && oy0.f.a(Integer.valueOf(this.f401142i), Integer.valueOf(hx6Var.f401142i)) && oy0.f.a(Integer.valueOf(this.f401143m), Integer.valueOf(hx6Var.f401143m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401137d);
            String str = this.f401138e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401139f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f401140g);
            String str3 = this.f401141h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f401142i);
            aVar.e(7, this.f401143m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401137d) + 0;
            String str4 = this.f401138e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f401139f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            int iE2 = iE + gl5.a.e(4, this.f401140g);
            String str6 = this.f401141h;
            if (str6 != null) {
                iE2 += gl5.a.j(5, str6);
            }
            return iE2 + gl5.a.e(6, this.f401142i) + gl5.a.e(7, this.f401143m);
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
        hx6 hx6Var = (hx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hx6Var.f401137d = aVar3.g(iIntValue);
                return 0;
            case 2:
                hx6Var.f401138e = aVar3.k(iIntValue);
                return 0;
            case 3:
                hx6Var.f401139f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hx6Var.f401140g = aVar3.g(iIntValue);
                return 0;
            case 5:
                hx6Var.f401141h = aVar3.k(iIntValue);
                return 0;
            case 6:
                hx6Var.f401142i = aVar3.g(iIntValue);
                return 0;
            case 7:
                hx6Var.f401143m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
