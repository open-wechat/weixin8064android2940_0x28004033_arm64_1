package wq4;

/* loaded from: classes8.dex */
public class ca4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396279d;

    /* renamed from: e, reason: collision with root package name */
    public String f396280e;

    /* renamed from: f, reason: collision with root package name */
    public String f396281f;

    /* renamed from: g, reason: collision with root package name */
    public String f396282g;

    /* renamed from: h, reason: collision with root package name */
    public String f396283h;

    /* renamed from: i, reason: collision with root package name */
    public String f396284i;

    /* renamed from: m, reason: collision with root package name */
    public int f396285m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ca4)) {
            return false;
        }
        ca4 ca4Var = (ca4) fVar;
        return oy0.f.a(Integer.valueOf(this.f396279d), Integer.valueOf(ca4Var.f396279d)) && oy0.f.a(this.f396280e, ca4Var.f396280e) && oy0.f.a(this.f396281f, ca4Var.f396281f) && oy0.f.a(this.f396282g, ca4Var.f396282g) && oy0.f.a(this.f396283h, ca4Var.f396283h) && oy0.f.a(this.f396284i, ca4Var.f396284i) && oy0.f.a(Integer.valueOf(this.f396285m), Integer.valueOf(ca4Var.f396285m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396279d);
            String str = this.f396280e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396281f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396282g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f396283h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f396284i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f396285m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396279d) + 0;
            String str6 = this.f396280e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f396281f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f396282g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f396283h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f396284i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            return iE + gl5.a.e(7, this.f396285m);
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
        ca4 ca4Var = (ca4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ca4Var.f396279d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ca4Var.f396280e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ca4Var.f396281f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ca4Var.f396282g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ca4Var.f396283h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ca4Var.f396284i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ca4Var.f396285m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
