package vv2;

/* loaded from: classes7.dex */
public class g1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386405d;

    /* renamed from: e */
    public String f386406e;

    /* renamed from: f */
    public String f386407f;

    /* renamed from: g */
    public boolean f386408g;

    /* renamed from: h */
    public boolean f386409h;

    /* renamed from: i */
    public String f386410i;

    /* renamed from: m */
    public String f386411m;

    /* renamed from: n */
    public int f386412n;

    /* renamed from: o */
    public int f386413o;

    /* renamed from: p */
    public String f386414p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) fVar;
        return oy0.f.a(this.f386405d, g1Var.f386405d) && oy0.f.a(this.f386406e, g1Var.f386406e) && oy0.f.a(this.f386407f, g1Var.f386407f) && oy0.f.a(Boolean.valueOf(this.f386408g), Boolean.valueOf(g1Var.f386408g)) && oy0.f.a(Boolean.valueOf(this.f386409h), Boolean.valueOf(g1Var.f386409h)) && oy0.f.a(this.f386410i, g1Var.f386410i) && oy0.f.a(this.f386411m, g1Var.f386411m) && oy0.f.a(Integer.valueOf(this.f386412n), Integer.valueOf(g1Var.f386412n)) && oy0.f.a(Integer.valueOf(this.f386413o), Integer.valueOf(g1Var.f386413o)) && oy0.f.a(this.f386414p, g1Var.f386414p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386405d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386406e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386407f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f386408g);
            aVar.a(5, this.f386409h);
            String str4 = this.f386410i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f386411m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f386412n);
            aVar.e(9, this.f386413o);
            String str6 = this.f386414p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f386405d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f386406e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f386407f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            int iA = iJ + gl5.a.a(4, this.f386408g) + gl5.a.a(5, this.f386409h);
            String str10 = this.f386410i;
            if (str10 != null) {
                iA += gl5.a.j(6, str10);
            }
            String str11 = this.f386411m;
            if (str11 != null) {
                iA += gl5.a.j(7, str11);
            }
            int iE = iA + gl5.a.e(8, this.f386412n) + gl5.a.e(9, this.f386413o);
            String str12 = this.f386414p;
            return str12 != null ? iE + gl5.a.j(10, str12) : iE;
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
        g1 g1Var = (g1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                g1Var.f386405d = aVar3.k(iIntValue);
                return 0;
            case 2:
                g1Var.f386406e = aVar3.k(iIntValue);
                return 0;
            case 3:
                g1Var.f386407f = aVar3.k(iIntValue);
                return 0;
            case 4:
                g1Var.f386408g = aVar3.c(iIntValue);
                return 0;
            case 5:
                g1Var.f386409h = aVar3.c(iIntValue);
                return 0;
            case 6:
                g1Var.f386410i = aVar3.k(iIntValue);
                return 0;
            case 7:
                g1Var.f386411m = aVar3.k(iIntValue);
                return 0;
            case 8:
                g1Var.f386412n = aVar3.g(iIntValue);
                return 0;
            case 9:
                g1Var.f386413o = aVar3.g(iIntValue);
                return 0;
            case 10:
                g1Var.f386414p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
