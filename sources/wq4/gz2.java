package wq4;

/* loaded from: classes9.dex */
public class gz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400409d;

    /* renamed from: e, reason: collision with root package name */
    public String f400410e;

    /* renamed from: f, reason: collision with root package name */
    public String f400411f;

    /* renamed from: g, reason: collision with root package name */
    public int f400412g;

    /* renamed from: h, reason: collision with root package name */
    public int f400413h;

    /* renamed from: i, reason: collision with root package name */
    public String f400414i;

    /* renamed from: m, reason: collision with root package name */
    public String f400415m;

    /* renamed from: n, reason: collision with root package name */
    public long f400416n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f400417o;

    /* renamed from: p, reason: collision with root package name */
    public int f400418p;

    /* renamed from: q, reason: collision with root package name */
    public int f400419q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gz2)) {
            return false;
        }
        gz2 gz2Var = (gz2) fVar;
        return oy0.f.a(this.f400409d, gz2Var.f400409d) && oy0.f.a(this.f400410e, gz2Var.f400410e) && oy0.f.a(this.f400411f, gz2Var.f400411f) && oy0.f.a(Integer.valueOf(this.f400412g), Integer.valueOf(gz2Var.f400412g)) && oy0.f.a(Integer.valueOf(this.f400413h), Integer.valueOf(gz2Var.f400413h)) && oy0.f.a(this.f400414i, gz2Var.f400414i) && oy0.f.a(this.f400415m, gz2Var.f400415m) && oy0.f.a(Long.valueOf(this.f400416n), Long.valueOf(gz2Var.f400416n)) && oy0.f.a(Boolean.valueOf(this.f400417o), Boolean.valueOf(gz2Var.f400417o)) && oy0.f.a(Integer.valueOf(this.f400418p), Integer.valueOf(gz2Var.f400418p)) && oy0.f.a(Integer.valueOf(this.f400419q), Integer.valueOf(gz2Var.f400419q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400409d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400410e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400411f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f400412g);
            aVar.e(5, this.f400413h);
            String str4 = this.f400414i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f400415m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.h(8, this.f400416n);
            aVar.a(9, this.f400417o);
            aVar.e(10, this.f400418p);
            aVar.e(11, this.f400419q);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f400409d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f400410e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f400411f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f400412g) + gl5.a.e(5, this.f400413h);
            String str9 = this.f400414i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f400415m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            return iE + gl5.a.h(8, this.f400416n) + gl5.a.a(9, this.f400417o) + gl5.a.e(10, this.f400418p) + gl5.a.e(11, this.f400419q);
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
        gz2 gz2Var = (gz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gz2Var.f400409d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gz2Var.f400410e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gz2Var.f400411f = aVar3.k(iIntValue);
                return 0;
            case 4:
                gz2Var.f400412g = aVar3.g(iIntValue);
                return 0;
            case 5:
                gz2Var.f400413h = aVar3.g(iIntValue);
                return 0;
            case 6:
                gz2Var.f400414i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gz2Var.f400415m = aVar3.k(iIntValue);
                return 0;
            case 8:
                gz2Var.f400416n = aVar3.i(iIntValue);
                return 0;
            case 9:
                gz2Var.f400417o = aVar3.c(iIntValue);
                return 0;
            case 10:
                gz2Var.f400418p = aVar3.g(iIntValue);
                return 0;
            case 11:
                gz2Var.f400419q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
