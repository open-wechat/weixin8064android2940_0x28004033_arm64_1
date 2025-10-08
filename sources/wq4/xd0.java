package wq4;

/* loaded from: classes4.dex */
public class xd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414218d;

    /* renamed from: e, reason: collision with root package name */
    public String f414219e;

    /* renamed from: f, reason: collision with root package name */
    public String f414220f;

    /* renamed from: g, reason: collision with root package name */
    public String f414221g;

    /* renamed from: h, reason: collision with root package name */
    public String f414222h;

    /* renamed from: i, reason: collision with root package name */
    public String f414223i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xd0)) {
            return false;
        }
        xd0 xd0Var = (xd0) fVar;
        return oy0.f.a(Integer.valueOf(this.f414218d), Integer.valueOf(xd0Var.f414218d)) && oy0.f.a(this.f414219e, xd0Var.f414219e) && oy0.f.a(this.f414220f, xd0Var.f414220f) && oy0.f.a(this.f414221g, xd0Var.f414221g) && oy0.f.a(this.f414222h, xd0Var.f414222h) && oy0.f.a(this.f414223i, xd0Var.f414223i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414218d);
            String str = this.f414219e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414220f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414221g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414222h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f414223i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414218d) + 0;
            String str6 = this.f414219e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f414220f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f414221g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f414222h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f414223i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        xd0 xd0Var = (xd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xd0Var.f414218d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xd0Var.f414219e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xd0Var.f414220f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xd0Var.f414221g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xd0Var.f414222h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xd0Var.f414223i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
