package wq4;

/* loaded from: classes10.dex */
public class we6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413315d;

    /* renamed from: e, reason: collision with root package name */
    public String f413316e;

    /* renamed from: f, reason: collision with root package name */
    public String f413317f;

    /* renamed from: g, reason: collision with root package name */
    public String f413318g;

    /* renamed from: h, reason: collision with root package name */
    public String f413319h;

    /* renamed from: i, reason: collision with root package name */
    public String f413320i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof we6)) {
            return false;
        }
        we6 we6Var = (we6) fVar;
        return oy0.f.a(Integer.valueOf(this.f413315d), Integer.valueOf(we6Var.f413315d)) && oy0.f.a(this.f413316e, we6Var.f413316e) && oy0.f.a(this.f413317f, we6Var.f413317f) && oy0.f.a(this.f413318g, we6Var.f413318g) && oy0.f.a(this.f413319h, we6Var.f413319h) && oy0.f.a(this.f413320i, we6Var.f413320i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413315d);
            String str = this.f413316e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413317f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413318g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413319h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f413320i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413315d) + 0;
            String str6 = this.f413316e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f413317f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f413318g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f413319h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f413320i;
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
        we6 we6Var = (we6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                we6Var.f413315d = aVar3.g(iIntValue);
                return 0;
            case 2:
                we6Var.f413316e = aVar3.k(iIntValue);
                return 0;
            case 3:
                we6Var.f413317f = aVar3.k(iIntValue);
                return 0;
            case 4:
                we6Var.f413318g = aVar3.k(iIntValue);
                return 0;
            case 5:
                we6Var.f413319h = aVar3.k(iIntValue);
                return 0;
            case 6:
                we6Var.f413320i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
