package wq4;

/* loaded from: classes8.dex */
public class hi0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400805d;

    /* renamed from: e, reason: collision with root package name */
    public int f400806e;

    /* renamed from: f, reason: collision with root package name */
    public int f400807f;

    /* renamed from: g, reason: collision with root package name */
    public String f400808g;

    /* renamed from: h, reason: collision with root package name */
    public int f400809h;

    /* renamed from: i, reason: collision with root package name */
    public String f400810i;

    /* renamed from: m, reason: collision with root package name */
    public int f400811m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hi0)) {
            return false;
        }
        hi0 hi0Var = (hi0) fVar;
        return oy0.f.a(Integer.valueOf(this.f400805d), Integer.valueOf(hi0Var.f400805d)) && oy0.f.a(Integer.valueOf(this.f400806e), Integer.valueOf(hi0Var.f400806e)) && oy0.f.a(Integer.valueOf(this.f400807f), Integer.valueOf(hi0Var.f400807f)) && oy0.f.a(this.f400808g, hi0Var.f400808g) && oy0.f.a(Integer.valueOf(this.f400809h), Integer.valueOf(hi0Var.f400809h)) && oy0.f.a(this.f400810i, hi0Var.f400810i) && oy0.f.a(Integer.valueOf(this.f400811m), Integer.valueOf(hi0Var.f400811m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400805d);
            aVar.e(2, this.f400806e);
            aVar.e(3, this.f400807f);
            String str = this.f400808g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f400809h);
            String str2 = this.f400810i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f400811m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400805d) + 0 + gl5.a.e(2, this.f400806e) + gl5.a.e(3, this.f400807f);
            String str3 = this.f400808g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iE2 = iE + gl5.a.e(5, this.f400809h);
            String str4 = this.f400810i;
            if (str4 != null) {
                iE2 += gl5.a.j(6, str4);
            }
            return iE2 + gl5.a.e(7, this.f400811m);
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
        hi0 hi0Var = (hi0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hi0Var.f400805d = aVar3.g(iIntValue);
                return 0;
            case 2:
                hi0Var.f400806e = aVar3.g(iIntValue);
                return 0;
            case 3:
                hi0Var.f400807f = aVar3.g(iIntValue);
                return 0;
            case 4:
                hi0Var.f400808g = aVar3.k(iIntValue);
                return 0;
            case 5:
                hi0Var.f400809h = aVar3.g(iIntValue);
                return 0;
            case 6:
                hi0Var.f400810i = aVar3.k(iIntValue);
                return 0;
            case 7:
                hi0Var.f400811m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
