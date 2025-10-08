package wq4;

/* loaded from: classes12.dex */
public class yq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415419d;

    /* renamed from: e, reason: collision with root package name */
    public int f415420e;

    /* renamed from: f, reason: collision with root package name */
    public int f415421f;

    /* renamed from: g, reason: collision with root package name */
    public String f415422g;

    /* renamed from: h, reason: collision with root package name */
    public String f415423h;

    /* renamed from: i, reason: collision with root package name */
    public String f415424i;

    /* renamed from: m, reason: collision with root package name */
    public String f415425m;

    /* renamed from: n, reason: collision with root package name */
    public String f415426n;

    /* renamed from: o, reason: collision with root package name */
    public int f415427o;

    /* renamed from: p, reason: collision with root package name */
    public int f415428p;

    /* renamed from: q, reason: collision with root package name */
    public int f415429q;

    /* renamed from: r, reason: collision with root package name */
    public int f415430r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yq3)) {
            return false;
        }
        yq3 yq3Var = (yq3) fVar;
        return oy0.f.a(Integer.valueOf(this.f415419d), Integer.valueOf(yq3Var.f415419d)) && oy0.f.a(Integer.valueOf(this.f415420e), Integer.valueOf(yq3Var.f415420e)) && oy0.f.a(Integer.valueOf(this.f415421f), Integer.valueOf(yq3Var.f415421f)) && oy0.f.a(this.f415422g, yq3Var.f415422g) && oy0.f.a(this.f415423h, yq3Var.f415423h) && oy0.f.a(this.f415424i, yq3Var.f415424i) && oy0.f.a(this.f415425m, yq3Var.f415425m) && oy0.f.a(this.f415426n, yq3Var.f415426n) && oy0.f.a(Integer.valueOf(this.f415427o), Integer.valueOf(yq3Var.f415427o)) && oy0.f.a(Integer.valueOf(this.f415428p), Integer.valueOf(yq3Var.f415428p)) && oy0.f.a(Integer.valueOf(this.f415429q), Integer.valueOf(yq3Var.f415429q)) && oy0.f.a(Integer.valueOf(this.f415430r), Integer.valueOf(yq3Var.f415430r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415419d);
            aVar.e(2, this.f415420e);
            aVar.e(3, this.f415421f);
            String str = this.f415422g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f415423h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f415424i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f415425m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f415426n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f415427o);
            aVar.e(10, this.f415428p);
            aVar.e(11, this.f415429q);
            aVar.e(12, this.f415430r);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415419d) + 0 + gl5.a.e(2, this.f415420e) + gl5.a.e(3, this.f415421f);
            String str6 = this.f415422g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f415423h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f415424i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            String str9 = this.f415425m;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            String str10 = this.f415426n;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            return iE + gl5.a.e(9, this.f415427o) + gl5.a.e(10, this.f415428p) + gl5.a.e(11, this.f415429q) + gl5.a.e(12, this.f415430r);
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
        yq3 yq3Var = (yq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yq3Var.f415419d = aVar3.g(iIntValue);
                return 0;
            case 2:
                yq3Var.f415420e = aVar3.g(iIntValue);
                return 0;
            case 3:
                yq3Var.f415421f = aVar3.g(iIntValue);
                return 0;
            case 4:
                yq3Var.f415422g = aVar3.k(iIntValue);
                return 0;
            case 5:
                yq3Var.f415423h = aVar3.k(iIntValue);
                return 0;
            case 6:
                yq3Var.f415424i = aVar3.k(iIntValue);
                return 0;
            case 7:
                yq3Var.f415425m = aVar3.k(iIntValue);
                return 0;
            case 8:
                yq3Var.f415426n = aVar3.k(iIntValue);
                return 0;
            case 9:
                yq3Var.f415427o = aVar3.g(iIntValue);
                return 0;
            case 10:
                yq3Var.f415428p = aVar3.g(iIntValue);
                return 0;
            case 11:
                yq3Var.f415429q = aVar3.g(iIntValue);
                return 0;
            case 12:
                yq3Var.f415430r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
