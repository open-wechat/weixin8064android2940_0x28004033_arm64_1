package wq4;

/* loaded from: classes2.dex */
public class w54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413173d;

    /* renamed from: e, reason: collision with root package name */
    public String f413174e;

    /* renamed from: f, reason: collision with root package name */
    public String f413175f;

    /* renamed from: g, reason: collision with root package name */
    public String f413176g;

    /* renamed from: h, reason: collision with root package name */
    public String f413177h;

    /* renamed from: i, reason: collision with root package name */
    public String f413178i;

    /* renamed from: m, reason: collision with root package name */
    public String f413179m;

    /* renamed from: n, reason: collision with root package name */
    public long f413180n;

    /* renamed from: o, reason: collision with root package name */
    public String f413181o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w54)) {
            return false;
        }
        w54 w54Var = (w54) fVar;
        return oy0.f.a(Integer.valueOf(this.f413173d), Integer.valueOf(w54Var.f413173d)) && oy0.f.a(this.f413174e, w54Var.f413174e) && oy0.f.a(this.f413175f, w54Var.f413175f) && oy0.f.a(this.f413176g, w54Var.f413176g) && oy0.f.a(this.f413177h, w54Var.f413177h) && oy0.f.a(this.f413178i, w54Var.f413178i) && oy0.f.a(this.f413179m, w54Var.f413179m) && oy0.f.a(Long.valueOf(this.f413180n), Long.valueOf(w54Var.f413180n)) && oy0.f.a(this.f413181o, w54Var.f413181o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413173d);
            String str = this.f413174e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413175f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413176g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413177h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f413178i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f413179m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.h(8, this.f413180n);
            String str7 = this.f413181o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413173d) + 0;
            String str8 = this.f413174e;
            if (str8 != null) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f413175f;
            if (str9 != null) {
                iE += gl5.a.j(3, str9);
            }
            String str10 = this.f413176g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f413177h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f413178i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f413179m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            int iH = iE + gl5.a.h(8, this.f413180n);
            String str14 = this.f413181o;
            return str14 != null ? iH + gl5.a.j(9, str14) : iH;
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
        w54 w54Var = (w54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w54Var.f413173d = aVar3.g(iIntValue);
                return 0;
            case 2:
                w54Var.f413174e = aVar3.k(iIntValue);
                return 0;
            case 3:
                w54Var.f413175f = aVar3.k(iIntValue);
                return 0;
            case 4:
                w54Var.f413176g = aVar3.k(iIntValue);
                return 0;
            case 5:
                w54Var.f413177h = aVar3.k(iIntValue);
                return 0;
            case 6:
                w54Var.f413178i = aVar3.k(iIntValue);
                return 0;
            case 7:
                w54Var.f413179m = aVar3.k(iIntValue);
                return 0;
            case 8:
                w54Var.f413180n = aVar3.i(iIntValue);
                return 0;
            case 9:
                w54Var.f413181o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
