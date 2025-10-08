package wq4;

/* loaded from: classes7.dex */
public class jg3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402354d;

    /* renamed from: e, reason: collision with root package name */
    public String f402355e;

    /* renamed from: f, reason: collision with root package name */
    public int f402356f;

    /* renamed from: g, reason: collision with root package name */
    public int f402357g;

    /* renamed from: h, reason: collision with root package name */
    public String f402358h;

    /* renamed from: i, reason: collision with root package name */
    public String f402359i;

    /* renamed from: m, reason: collision with root package name */
    public String f402360m;

    /* renamed from: n, reason: collision with root package name */
    public String f402361n;

    /* renamed from: o, reason: collision with root package name */
    public int f402362o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jg3)) {
            return false;
        }
        jg3 jg3Var = (jg3) fVar;
        return oy0.f.a(Integer.valueOf(this.f402354d), Integer.valueOf(jg3Var.f402354d)) && oy0.f.a(this.f402355e, jg3Var.f402355e) && oy0.f.a(Integer.valueOf(this.f402356f), Integer.valueOf(jg3Var.f402356f)) && oy0.f.a(Integer.valueOf(this.f402357g), Integer.valueOf(jg3Var.f402357g)) && oy0.f.a(this.f402358h, jg3Var.f402358h) && oy0.f.a(this.f402359i, jg3Var.f402359i) && oy0.f.a(this.f402360m, jg3Var.f402360m) && oy0.f.a(this.f402361n, jg3Var.f402361n) && oy0.f.a(Integer.valueOf(this.f402362o), Integer.valueOf(jg3Var.f402362o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402354d);
            String str = this.f402355e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f402356f);
            aVar.e(4, this.f402357g);
            String str2 = this.f402358h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f402359i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f402360m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f402361n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f402362o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402354d) + 0;
            String str6 = this.f402355e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            int iE2 = iE + gl5.a.e(3, this.f402356f) + gl5.a.e(4, this.f402357g);
            String str7 = this.f402358h;
            if (str7 != null) {
                iE2 += gl5.a.j(5, str7);
            }
            String str8 = this.f402359i;
            if (str8 != null) {
                iE2 += gl5.a.j(6, str8);
            }
            String str9 = this.f402360m;
            if (str9 != null) {
                iE2 += gl5.a.j(7, str9);
            }
            String str10 = this.f402361n;
            if (str10 != null) {
                iE2 += gl5.a.j(8, str10);
            }
            return iE2 + gl5.a.e(9, this.f402362o);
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
        jg3 jg3Var = (jg3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jg3Var.f402354d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jg3Var.f402355e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jg3Var.f402356f = aVar3.g(iIntValue);
                return 0;
            case 4:
                jg3Var.f402357g = aVar3.g(iIntValue);
                return 0;
            case 5:
                jg3Var.f402358h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jg3Var.f402359i = aVar3.k(iIntValue);
                return 0;
            case 7:
                jg3Var.f402360m = aVar3.k(iIntValue);
                return 0;
            case 8:
                jg3Var.f402361n = aVar3.k(iIntValue);
                return 0;
            case 9:
                jg3Var.f402362o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
