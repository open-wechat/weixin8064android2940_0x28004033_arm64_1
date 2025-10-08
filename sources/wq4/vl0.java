package wq4;

/* loaded from: classes7.dex */
public class vl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412605d;

    /* renamed from: e, reason: collision with root package name */
    public int f412606e;

    /* renamed from: f, reason: collision with root package name */
    public int f412607f;

    /* renamed from: g, reason: collision with root package name */
    public String f412608g;

    /* renamed from: h, reason: collision with root package name */
    public String f412609h;

    /* renamed from: i, reason: collision with root package name */
    public String f412610i;

    /* renamed from: m, reason: collision with root package name */
    public int f412611m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vl0)) {
            return false;
        }
        vl0 vl0Var = (vl0) fVar;
        return oy0.f.a(Integer.valueOf(this.f412605d), Integer.valueOf(vl0Var.f412605d)) && oy0.f.a(Integer.valueOf(this.f412606e), Integer.valueOf(vl0Var.f412606e)) && oy0.f.a(Integer.valueOf(this.f412607f), Integer.valueOf(vl0Var.f412607f)) && oy0.f.a(this.f412608g, vl0Var.f412608g) && oy0.f.a(this.f412609h, vl0Var.f412609h) && oy0.f.a(this.f412610i, vl0Var.f412610i) && oy0.f.a(Integer.valueOf(this.f412611m), Integer.valueOf(vl0Var.f412611m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412605d);
            aVar.e(2, this.f412606e);
            aVar.e(3, this.f412607f);
            String str = this.f412608g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f412609h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f412610i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f412611m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412605d) + 0 + gl5.a.e(2, this.f412606e) + gl5.a.e(3, this.f412607f);
            String str4 = this.f412608g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            String str5 = this.f412609h;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f412610i;
            if (str6 != null) {
                iE += gl5.a.j(6, str6);
            }
            return iE + gl5.a.e(7, this.f412611m);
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
        vl0 vl0Var = (vl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vl0Var.f412605d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vl0Var.f412606e = aVar3.g(iIntValue);
                return 0;
            case 3:
                vl0Var.f412607f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vl0Var.f412608g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vl0Var.f412609h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vl0Var.f412610i = aVar3.k(iIntValue);
                return 0;
            case 7:
                vl0Var.f412611m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
