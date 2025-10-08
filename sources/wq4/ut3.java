package wq4;

/* loaded from: classes3.dex */
public class ut3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411942d;

    /* renamed from: e, reason: collision with root package name */
    public String f411943e;

    /* renamed from: f, reason: collision with root package name */
    public int f411944f;

    /* renamed from: g, reason: collision with root package name */
    public int f411945g;

    /* renamed from: h, reason: collision with root package name */
    public int f411946h;

    /* renamed from: i, reason: collision with root package name */
    public int f411947i;

    /* renamed from: m, reason: collision with root package name */
    public int f411948m;

    /* renamed from: n, reason: collision with root package name */
    public int f411949n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ut3)) {
            return false;
        }
        ut3 ut3Var = (ut3) fVar;
        return oy0.f.a(Integer.valueOf(this.f411942d), Integer.valueOf(ut3Var.f411942d)) && oy0.f.a(this.f411943e, ut3Var.f411943e) && oy0.f.a(Integer.valueOf(this.f411944f), Integer.valueOf(ut3Var.f411944f)) && oy0.f.a(Integer.valueOf(this.f411945g), Integer.valueOf(ut3Var.f411945g)) && oy0.f.a(Integer.valueOf(this.f411946h), Integer.valueOf(ut3Var.f411946h)) && oy0.f.a(Integer.valueOf(this.f411947i), Integer.valueOf(ut3Var.f411947i)) && oy0.f.a(Integer.valueOf(this.f411948m), Integer.valueOf(ut3Var.f411948m)) && oy0.f.a(Integer.valueOf(this.f411949n), Integer.valueOf(ut3Var.f411949n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411942d);
            String str = this.f411943e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f411944f);
            aVar.e(4, this.f411945g);
            aVar.e(5, this.f411946h);
            aVar.e(6, this.f411947i);
            aVar.e(7, this.f411948m);
            aVar.e(8, this.f411949n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411942d) + 0;
            String str2 = this.f411943e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f411944f) + gl5.a.e(4, this.f411945g) + gl5.a.e(5, this.f411946h) + gl5.a.e(6, this.f411947i) + gl5.a.e(7, this.f411948m) + gl5.a.e(8, this.f411949n);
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
        ut3 ut3Var = (ut3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ut3Var.f411942d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ut3Var.f411943e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ut3Var.f411944f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ut3Var.f411945g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ut3Var.f411946h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ut3Var.f411947i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ut3Var.f411948m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ut3Var.f411949n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
