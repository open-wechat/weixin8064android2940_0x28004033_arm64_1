package wq4;

/* loaded from: classes2.dex */
public class w30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f413113d;

    /* renamed from: e */
    public int f413114e;

    /* renamed from: f */
    public String f413115f;

    /* renamed from: g */
    public String f413116g;

    /* renamed from: h */
    public String f413117h;

    /* renamed from: i */
    public String f413118i;

    /* renamed from: m */
    public int f413119m;

    /* renamed from: n */
    public String f413120n;

    /* renamed from: o */
    public String f413121o;

    /* renamed from: p */
    public int f413122p;

    /* renamed from: q */
    public int f413123q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w30)) {
            return false;
        }
        w30 w30Var = (w30) fVar;
        return oy0.f.a(this.f413113d, w30Var.f413113d) && oy0.f.a(Integer.valueOf(this.f413114e), Integer.valueOf(w30Var.f413114e)) && oy0.f.a(this.f413115f, w30Var.f413115f) && oy0.f.a(this.f413116g, w30Var.f413116g) && oy0.f.a(this.f413117h, w30Var.f413117h) && oy0.f.a(this.f413118i, w30Var.f413118i) && oy0.f.a(Integer.valueOf(this.f413119m), Integer.valueOf(w30Var.f413119m)) && oy0.f.a(this.f413120n, w30Var.f413120n) && oy0.f.a(this.f413121o, w30Var.f413121o) && oy0.f.a(Integer.valueOf(this.f413122p), Integer.valueOf(w30Var.f413122p)) && oy0.f.a(Integer.valueOf(this.f413123q), Integer.valueOf(w30Var.f413123q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413113d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413114e);
            String str2 = this.f413115f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413116g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413117h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f413118i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f413119m);
            String str6 = this.f413120n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f413121o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.e(10, this.f413122p);
            aVar.e(11, this.f413123q);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f413113d;
            int iJ = (str8 != null ? 0 + gl5.a.j(1, str8) : 0) + gl5.a.e(2, this.f413114e);
            String str9 = this.f413115f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f413116g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f413117h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f413118i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            int iE = iJ + gl5.a.e(7, this.f413119m);
            String str13 = this.f413120n;
            if (str13 != null) {
                iE += gl5.a.j(8, str13);
            }
            String str14 = this.f413121o;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            return iE + gl5.a.e(10, this.f413122p) + gl5.a.e(11, this.f413123q);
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
        w30 w30Var = (w30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w30Var.f413113d = aVar3.k(iIntValue);
                return 0;
            case 2:
                w30Var.f413114e = aVar3.g(iIntValue);
                return 0;
            case 3:
                w30Var.f413115f = aVar3.k(iIntValue);
                return 0;
            case 4:
                w30Var.f413116g = aVar3.k(iIntValue);
                return 0;
            case 5:
                w30Var.f413117h = aVar3.k(iIntValue);
                return 0;
            case 6:
                w30Var.f413118i = aVar3.k(iIntValue);
                return 0;
            case 7:
                w30Var.f413119m = aVar3.g(iIntValue);
                return 0;
            case 8:
                w30Var.f413120n = aVar3.k(iIntValue);
                return 0;
            case 9:
                w30Var.f413121o = aVar3.k(iIntValue);
                return 0;
            case 10:
                w30Var.f413122p = aVar3.g(iIntValue);
                return 0;
            case 11:
                w30Var.f413123q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
