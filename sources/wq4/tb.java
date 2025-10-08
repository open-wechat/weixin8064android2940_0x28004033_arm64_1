package wq4;

/* loaded from: classes7.dex */
public class tb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410629d;

    /* renamed from: e, reason: collision with root package name */
    public String f410630e;

    /* renamed from: f, reason: collision with root package name */
    public String f410631f;

    /* renamed from: g, reason: collision with root package name */
    public int f410632g;

    /* renamed from: h, reason: collision with root package name */
    public long f410633h;

    /* renamed from: i, reason: collision with root package name */
    public int f410634i;

    /* renamed from: m, reason: collision with root package name */
    public int f410635m;

    /* renamed from: n, reason: collision with root package name */
    public long f410636n;

    /* renamed from: o, reason: collision with root package name */
    public long f410637o;

    /* renamed from: p, reason: collision with root package name */
    public long f410638p;

    /* renamed from: q, reason: collision with root package name */
    public String f410639q;

    /* renamed from: r, reason: collision with root package name */
    public long f410640r;

    /* renamed from: s, reason: collision with root package name */
    public double f410641s;

    /* renamed from: t, reason: collision with root package name */
    public int f410642t;

    /* renamed from: u, reason: collision with root package name */
    public String f410643u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tb)) {
            return false;
        }
        tb tbVar = (tb) fVar;
        return oy0.f.a(this.f410629d, tbVar.f410629d) && oy0.f.a(this.f410630e, tbVar.f410630e) && oy0.f.a(this.f410631f, tbVar.f410631f) && oy0.f.a(Integer.valueOf(this.f410632g), Integer.valueOf(tbVar.f410632g)) && oy0.f.a(Long.valueOf(this.f410633h), Long.valueOf(tbVar.f410633h)) && oy0.f.a(Integer.valueOf(this.f410634i), Integer.valueOf(tbVar.f410634i)) && oy0.f.a(Integer.valueOf(this.f410635m), Integer.valueOf(tbVar.f410635m)) && oy0.f.a(Long.valueOf(this.f410636n), Long.valueOf(tbVar.f410636n)) && oy0.f.a(Long.valueOf(this.f410637o), Long.valueOf(tbVar.f410637o)) && oy0.f.a(Long.valueOf(this.f410638p), Long.valueOf(tbVar.f410638p)) && oy0.f.a(this.f410639q, tbVar.f410639q) && oy0.f.a(Long.valueOf(this.f410640r), Long.valueOf(tbVar.f410640r)) && oy0.f.a(Double.valueOf(this.f410641s), Double.valueOf(tbVar.f410641s)) && oy0.f.a(Integer.valueOf(this.f410642t), Integer.valueOf(tbVar.f410642t)) && oy0.f.a(this.f410643u, tbVar.f410643u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410629d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410630e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410631f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f410632g);
            aVar.h(5, this.f410633h);
            aVar.e(6, this.f410634i);
            aVar.e(7, this.f410635m);
            aVar.h(8, this.f410636n);
            aVar.h(9, this.f410637o);
            aVar.h(10, this.f410638p);
            String str4 = this.f410639q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            aVar.h(12, this.f410640r);
            aVar.c(13, this.f410641s);
            aVar.e(14, this.f410642t);
            String str5 = this.f410643u;
            if (str5 != null) {
                aVar.j(15, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f410629d;
            int iJ = str6 != null ? gl5.a.j(1, str6) + 0 : 0;
            String str7 = this.f410630e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f410631f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f410632g) + gl5.a.h(5, this.f410633h) + gl5.a.e(6, this.f410634i) + gl5.a.e(7, this.f410635m) + gl5.a.h(8, this.f410636n) + gl5.a.h(9, this.f410637o) + gl5.a.h(10, this.f410638p);
            String str9 = this.f410639q;
            if (str9 != null) {
                iE += gl5.a.j(11, str9);
            }
            int iH = iE + gl5.a.h(12, this.f410640r) + gl5.a.c(13, this.f410641s) + gl5.a.e(14, this.f410642t);
            String str10 = this.f410643u;
            return str10 != null ? iH + gl5.a.j(15, str10) : iH;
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
        tb tbVar = (tb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tbVar.f410629d = aVar3.k(iIntValue);
                return 0;
            case 2:
                tbVar.f410630e = aVar3.k(iIntValue);
                return 0;
            case 3:
                tbVar.f410631f = aVar3.k(iIntValue);
                return 0;
            case 4:
                tbVar.f410632g = aVar3.g(iIntValue);
                return 0;
            case 5:
                tbVar.f410633h = aVar3.i(iIntValue);
                return 0;
            case 6:
                tbVar.f410634i = aVar3.g(iIntValue);
                return 0;
            case 7:
                tbVar.f410635m = aVar3.g(iIntValue);
                return 0;
            case 8:
                tbVar.f410636n = aVar3.i(iIntValue);
                return 0;
            case 9:
                tbVar.f410637o = aVar3.i(iIntValue);
                return 0;
            case 10:
                tbVar.f410638p = aVar3.i(iIntValue);
                return 0;
            case 11:
                tbVar.f410639q = aVar3.k(iIntValue);
                return 0;
            case 12:
                tbVar.f410640r = aVar3.i(iIntValue);
                return 0;
            case 13:
                tbVar.f410641s = aVar3.e(iIntValue);
                return 0;
            case 14:
                tbVar.f410642t = aVar3.g(iIntValue);
                return 0;
            case 15:
                tbVar.f410643u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
