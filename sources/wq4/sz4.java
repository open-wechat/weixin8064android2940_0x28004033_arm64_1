package wq4;

/* loaded from: classes7.dex */
public class sz4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410322d;

    /* renamed from: e, reason: collision with root package name */
    public String f410323e;

    /* renamed from: f, reason: collision with root package name */
    public int f410324f;

    /* renamed from: g, reason: collision with root package name */
    public int f410325g;

    /* renamed from: h, reason: collision with root package name */
    public int f410326h;

    /* renamed from: i, reason: collision with root package name */
    public int f410327i;

    /* renamed from: m, reason: collision with root package name */
    public int f410328m;

    /* renamed from: n, reason: collision with root package name */
    public String f410329n = "";

    /* renamed from: o, reason: collision with root package name */
    public boolean f410330o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f410331p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f410332q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f410333r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f410334s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f410335t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f410336u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sz4)) {
            return false;
        }
        sz4 sz4Var = (sz4) fVar;
        return oy0.f.a(Integer.valueOf(this.f410322d), Integer.valueOf(sz4Var.f410322d)) && oy0.f.a(this.f410323e, sz4Var.f410323e) && oy0.f.a(Integer.valueOf(this.f410324f), Integer.valueOf(sz4Var.f410324f)) && oy0.f.a(Integer.valueOf(this.f410325g), Integer.valueOf(sz4Var.f410325g)) && oy0.f.a(Integer.valueOf(this.f410326h), Integer.valueOf(sz4Var.f410326h)) && oy0.f.a(Integer.valueOf(this.f410327i), Integer.valueOf(sz4Var.f410327i)) && oy0.f.a(Integer.valueOf(this.f410328m), Integer.valueOf(sz4Var.f410328m)) && oy0.f.a(this.f410329n, sz4Var.f410329n) && oy0.f.a(Boolean.valueOf(this.f410330o), Boolean.valueOf(sz4Var.f410330o)) && oy0.f.a(Boolean.valueOf(this.f410331p), Boolean.valueOf(sz4Var.f410331p)) && oy0.f.a(Boolean.valueOf(this.f410332q), Boolean.valueOf(sz4Var.f410332q)) && oy0.f.a(Boolean.valueOf(this.f410333r), Boolean.valueOf(sz4Var.f410333r)) && oy0.f.a(Boolean.valueOf(this.f410334s), Boolean.valueOf(sz4Var.f410334s)) && oy0.f.a(Boolean.valueOf(this.f410335t), Boolean.valueOf(sz4Var.f410335t)) && oy0.f.a(Boolean.valueOf(this.f410336u), Boolean.valueOf(sz4Var.f410336u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410322d);
            String str = this.f410323e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f410324f);
            aVar.e(4, this.f410325g);
            aVar.e(5, this.f410326h);
            aVar.e(6, this.f410327i);
            aVar.e(7, this.f410328m);
            String str2 = this.f410329n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.a(9, this.f410330o);
            aVar.a(10, this.f410331p);
            aVar.a(11, this.f410332q);
            aVar.a(12, this.f410333r);
            aVar.a(13, this.f410334s);
            aVar.a(14, this.f410335t);
            aVar.a(15, this.f410336u);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410322d) + 0;
            String str3 = this.f410323e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iE2 = iE + gl5.a.e(3, this.f410324f) + gl5.a.e(4, this.f410325g) + gl5.a.e(5, this.f410326h) + gl5.a.e(6, this.f410327i) + gl5.a.e(7, this.f410328m);
            String str4 = this.f410329n;
            if (str4 != null) {
                iE2 += gl5.a.j(8, str4);
            }
            return iE2 + gl5.a.a(9, this.f410330o) + gl5.a.a(10, this.f410331p) + gl5.a.a(11, this.f410332q) + gl5.a.a(12, this.f410333r) + gl5.a.a(13, this.f410334s) + gl5.a.a(14, this.f410335t) + gl5.a.a(15, this.f410336u);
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
        sz4 sz4Var = (sz4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sz4Var.f410322d = aVar3.g(iIntValue);
                return 0;
            case 2:
                sz4Var.f410323e = aVar3.k(iIntValue);
                return 0;
            case 3:
                sz4Var.f410324f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sz4Var.f410325g = aVar3.g(iIntValue);
                return 0;
            case 5:
                sz4Var.f410326h = aVar3.g(iIntValue);
                return 0;
            case 6:
                sz4Var.f410327i = aVar3.g(iIntValue);
                return 0;
            case 7:
                sz4Var.f410328m = aVar3.g(iIntValue);
                return 0;
            case 8:
                sz4Var.f410329n = aVar3.k(iIntValue);
                return 0;
            case 9:
                sz4Var.f410330o = aVar3.c(iIntValue);
                return 0;
            case 10:
                sz4Var.f410331p = aVar3.c(iIntValue);
                return 0;
            case 11:
                sz4Var.f410332q = aVar3.c(iIntValue);
                return 0;
            case 12:
                sz4Var.f410333r = aVar3.c(iIntValue);
                return 0;
            case 13:
                sz4Var.f410334s = aVar3.c(iIntValue);
                return 0;
            case 14:
                sz4Var.f410335t = aVar3.c(iIntValue);
                return 0;
            case 15:
                sz4Var.f410336u = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
