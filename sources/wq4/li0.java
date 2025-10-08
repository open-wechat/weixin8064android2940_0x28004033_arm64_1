package wq4;

/* loaded from: classes8.dex */
public class li0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404079d;

    /* renamed from: e, reason: collision with root package name */
    public int f404080e;

    /* renamed from: f, reason: collision with root package name */
    public int f404081f;

    /* renamed from: g, reason: collision with root package name */
    public String f404082g;

    /* renamed from: h, reason: collision with root package name */
    public int f404083h;

    /* renamed from: i, reason: collision with root package name */
    public String f404084i;

    /* renamed from: m, reason: collision with root package name */
    public long f404085m;

    /* renamed from: n, reason: collision with root package name */
    public String f404086n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof li0)) {
            return false;
        }
        li0 li0Var = (li0) fVar;
        return oy0.f.a(Integer.valueOf(this.f404079d), Integer.valueOf(li0Var.f404079d)) && oy0.f.a(Integer.valueOf(this.f404080e), Integer.valueOf(li0Var.f404080e)) && oy0.f.a(Integer.valueOf(this.f404081f), Integer.valueOf(li0Var.f404081f)) && oy0.f.a(this.f404082g, li0Var.f404082g) && oy0.f.a(Integer.valueOf(this.f404083h), Integer.valueOf(li0Var.f404083h)) && oy0.f.a(this.f404084i, li0Var.f404084i) && oy0.f.a(Long.valueOf(this.f404085m), Long.valueOf(li0Var.f404085m)) && oy0.f.a(this.f404086n, li0Var.f404086n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404079d);
            aVar.e(2, this.f404080e);
            aVar.e(3, this.f404081f);
            String str = this.f404082g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f404083h);
            String str2 = this.f404084i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.h(7, this.f404085m);
            String str3 = this.f404086n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404079d) + 0 + gl5.a.e(2, this.f404080e) + gl5.a.e(3, this.f404081f);
            String str4 = this.f404082g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            int iE2 = iE + gl5.a.e(5, this.f404083h);
            String str5 = this.f404084i;
            if (str5 != null) {
                iE2 += gl5.a.j(6, str5);
            }
            int iH = iE2 + gl5.a.h(7, this.f404085m);
            String str6 = this.f404086n;
            return str6 != null ? iH + gl5.a.j(8, str6) : iH;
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
        li0 li0Var = (li0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                li0Var.f404079d = aVar3.g(iIntValue);
                return 0;
            case 2:
                li0Var.f404080e = aVar3.g(iIntValue);
                return 0;
            case 3:
                li0Var.f404081f = aVar3.g(iIntValue);
                return 0;
            case 4:
                li0Var.f404082g = aVar3.k(iIntValue);
                return 0;
            case 5:
                li0Var.f404083h = aVar3.g(iIntValue);
                return 0;
            case 6:
                li0Var.f404084i = aVar3.k(iIntValue);
                return 0;
            case 7:
                li0Var.f404085m = aVar3.i(iIntValue);
                return 0;
            case 8:
                li0Var.f404086n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
