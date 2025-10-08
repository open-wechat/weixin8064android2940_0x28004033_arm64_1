package wq4;

/* loaded from: classes10.dex */
public class ja5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402204d;

    /* renamed from: e, reason: collision with root package name */
    public String f402205e;

    /* renamed from: f, reason: collision with root package name */
    public long f402206f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f402207g;

    /* renamed from: h, reason: collision with root package name */
    public long f402208h;

    /* renamed from: i, reason: collision with root package name */
    public long f402209i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f402210m;

    /* renamed from: n, reason: collision with root package name */
    public long f402211n;

    /* renamed from: o, reason: collision with root package name */
    public long f402212o;

    /* renamed from: p, reason: collision with root package name */
    public String f402213p;

    /* renamed from: q, reason: collision with root package name */
    public String f402214q;

    /* renamed from: r, reason: collision with root package name */
    public String f402215r;

    /* renamed from: s, reason: collision with root package name */
    public String f402216s;

    /* renamed from: t, reason: collision with root package name */
    public String f402217t;

    /* renamed from: u, reason: collision with root package name */
    public String f402218u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ja5)) {
            return false;
        }
        ja5 ja5Var = (ja5) fVar;
        return oy0.f.a(Integer.valueOf(this.f402204d), Integer.valueOf(ja5Var.f402204d)) && oy0.f.a(this.f402205e, ja5Var.f402205e) && oy0.f.a(Long.valueOf(this.f402206f), Long.valueOf(ja5Var.f402206f)) && oy0.f.a(Boolean.valueOf(this.f402207g), Boolean.valueOf(ja5Var.f402207g)) && oy0.f.a(Long.valueOf(this.f402208h), Long.valueOf(ja5Var.f402208h)) && oy0.f.a(Long.valueOf(this.f402209i), Long.valueOf(ja5Var.f402209i)) && oy0.f.a(Boolean.valueOf(this.f402210m), Boolean.valueOf(ja5Var.f402210m)) && oy0.f.a(Long.valueOf(this.f402211n), Long.valueOf(ja5Var.f402211n)) && oy0.f.a(Long.valueOf(this.f402212o), Long.valueOf(ja5Var.f402212o)) && oy0.f.a(this.f402213p, ja5Var.f402213p) && oy0.f.a(this.f402214q, ja5Var.f402214q) && oy0.f.a(this.f402215r, ja5Var.f402215r) && oy0.f.a(this.f402216s, ja5Var.f402216s) && oy0.f.a(this.f402217t, ja5Var.f402217t) && oy0.f.a(this.f402218u, ja5Var.f402218u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402204d);
            String str = this.f402205e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f402206f);
            aVar.a(4, this.f402207g);
            aVar.h(5, this.f402208h);
            aVar.h(6, this.f402209i);
            aVar.a(7, this.f402210m);
            aVar.h(8, this.f402211n);
            aVar.h(9, this.f402212o);
            String str2 = this.f402213p;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            String str3 = this.f402214q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f402215r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f402216s;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f402217t;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            String str7 = this.f402218u;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402204d) + 0;
            String str8 = this.f402205e;
            if (str8 != null) {
                iE += gl5.a.j(2, str8);
            }
            int iH = iE + gl5.a.h(3, this.f402206f) + gl5.a.a(4, this.f402207g) + gl5.a.h(5, this.f402208h) + gl5.a.h(6, this.f402209i) + gl5.a.a(7, this.f402210m) + gl5.a.h(8, this.f402211n) + gl5.a.h(9, this.f402212o);
            String str9 = this.f402213p;
            if (str9 != null) {
                iH += gl5.a.j(10, str9);
            }
            String str10 = this.f402214q;
            if (str10 != null) {
                iH += gl5.a.j(11, str10);
            }
            String str11 = this.f402215r;
            if (str11 != null) {
                iH += gl5.a.j(12, str11);
            }
            String str12 = this.f402216s;
            if (str12 != null) {
                iH += gl5.a.j(13, str12);
            }
            String str13 = this.f402217t;
            if (str13 != null) {
                iH += gl5.a.j(14, str13);
            }
            String str14 = this.f402218u;
            return str14 != null ? iH + gl5.a.j(15, str14) : iH;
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
        ja5 ja5Var = (ja5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ja5Var.f402204d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ja5Var.f402205e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ja5Var.f402206f = aVar3.i(iIntValue);
                return 0;
            case 4:
                ja5Var.f402207g = aVar3.c(iIntValue);
                return 0;
            case 5:
                ja5Var.f402208h = aVar3.i(iIntValue);
                return 0;
            case 6:
                ja5Var.f402209i = aVar3.i(iIntValue);
                return 0;
            case 7:
                ja5Var.f402210m = aVar3.c(iIntValue);
                return 0;
            case 8:
                ja5Var.f402211n = aVar3.i(iIntValue);
                return 0;
            case 9:
                ja5Var.f402212o = aVar3.i(iIntValue);
                return 0;
            case 10:
                ja5Var.f402213p = aVar3.k(iIntValue);
                return 0;
            case 11:
                ja5Var.f402214q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ja5Var.f402215r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ja5Var.f402216s = aVar3.k(iIntValue);
                return 0;
            case 14:
                ja5Var.f402217t = aVar3.k(iIntValue);
                return 0;
            case 15:
                ja5Var.f402218u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
