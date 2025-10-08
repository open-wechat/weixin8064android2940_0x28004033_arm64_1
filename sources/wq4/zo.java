package wq4;

/* loaded from: classes7.dex */
public class zo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416260d;

    /* renamed from: e, reason: collision with root package name */
    public int f416261e;

    /* renamed from: f, reason: collision with root package name */
    public String f416262f;

    /* renamed from: g, reason: collision with root package name */
    public int f416263g;

    /* renamed from: h, reason: collision with root package name */
    public int f416264h;

    /* renamed from: i, reason: collision with root package name */
    public int f416265i;

    /* renamed from: m, reason: collision with root package name */
    public int f416266m;

    /* renamed from: n, reason: collision with root package name */
    public int f416267n;

    /* renamed from: o, reason: collision with root package name */
    public String f416268o;

    /* renamed from: p, reason: collision with root package name */
    public int f416269p;

    /* renamed from: q, reason: collision with root package name */
    public int f416270q;

    /* renamed from: r, reason: collision with root package name */
    public int f416271r;

    /* renamed from: s, reason: collision with root package name */
    public int f416272s;

    /* renamed from: t, reason: collision with root package name */
    public int f416273t;

    /* renamed from: u, reason: collision with root package name */
    public int f416274u;

    /* renamed from: v, reason: collision with root package name */
    public int f416275v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zo)) {
            return false;
        }
        zo zoVar = (zo) fVar;
        return oy0.f.a(this.f416260d, zoVar.f416260d) && oy0.f.a(Integer.valueOf(this.f416261e), Integer.valueOf(zoVar.f416261e)) && oy0.f.a(this.f416262f, zoVar.f416262f) && oy0.f.a(Integer.valueOf(this.f416263g), Integer.valueOf(zoVar.f416263g)) && oy0.f.a(Integer.valueOf(this.f416264h), Integer.valueOf(zoVar.f416264h)) && oy0.f.a(Integer.valueOf(this.f416265i), Integer.valueOf(zoVar.f416265i)) && oy0.f.a(Integer.valueOf(this.f416266m), Integer.valueOf(zoVar.f416266m)) && oy0.f.a(Integer.valueOf(this.f416267n), Integer.valueOf(zoVar.f416267n)) && oy0.f.a(this.f416268o, zoVar.f416268o) && oy0.f.a(Integer.valueOf(this.f416269p), Integer.valueOf(zoVar.f416269p)) && oy0.f.a(Integer.valueOf(this.f416270q), Integer.valueOf(zoVar.f416270q)) && oy0.f.a(Integer.valueOf(this.f416271r), Integer.valueOf(zoVar.f416271r)) && oy0.f.a(Integer.valueOf(this.f416272s), Integer.valueOf(zoVar.f416272s)) && oy0.f.a(Integer.valueOf(this.f416273t), Integer.valueOf(zoVar.f416273t)) && oy0.f.a(Integer.valueOf(this.f416274u), Integer.valueOf(zoVar.f416274u)) && oy0.f.a(Integer.valueOf(this.f416275v), Integer.valueOf(zoVar.f416275v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416260d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f416261e);
            String str2 = this.f416262f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f416263g);
            aVar.e(5, this.f416264h);
            aVar.e(6, this.f416265i);
            aVar.e(7, this.f416266m);
            aVar.e(8, this.f416267n);
            String str3 = this.f416268o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f416269p);
            aVar.e(11, this.f416270q);
            aVar.e(12, this.f416271r);
            aVar.e(13, this.f416272s);
            aVar.e(14, this.f416273t);
            aVar.e(15, this.f416274u);
            aVar.e(16, this.f416275v);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f416260d;
            int iJ = (str4 != null ? gl5.a.j(1, str4) + 0 : 0) + gl5.a.e(2, this.f416261e);
            String str5 = this.f416262f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            int iE = iJ + gl5.a.e(4, this.f416263g) + gl5.a.e(5, this.f416264h) + gl5.a.e(6, this.f416265i) + gl5.a.e(7, this.f416266m) + gl5.a.e(8, this.f416267n);
            String str6 = this.f416268o;
            if (str6 != null) {
                iE += gl5.a.j(9, str6);
            }
            return iE + gl5.a.e(10, this.f416269p) + gl5.a.e(11, this.f416270q) + gl5.a.e(12, this.f416271r) + gl5.a.e(13, this.f416272s) + gl5.a.e(14, this.f416273t) + gl5.a.e(15, this.f416274u) + gl5.a.e(16, this.f416275v);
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
        zo zoVar = (zo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zoVar.f416260d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zoVar.f416261e = aVar3.g(iIntValue);
                return 0;
            case 3:
                zoVar.f416262f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zoVar.f416263g = aVar3.g(iIntValue);
                return 0;
            case 5:
                zoVar.f416264h = aVar3.g(iIntValue);
                return 0;
            case 6:
                zoVar.f416265i = aVar3.g(iIntValue);
                return 0;
            case 7:
                zoVar.f416266m = aVar3.g(iIntValue);
                return 0;
            case 8:
                zoVar.f416267n = aVar3.g(iIntValue);
                return 0;
            case 9:
                zoVar.f416268o = aVar3.k(iIntValue);
                return 0;
            case 10:
                zoVar.f416269p = aVar3.g(iIntValue);
                return 0;
            case 11:
                zoVar.f416270q = aVar3.g(iIntValue);
                return 0;
            case 12:
                zoVar.f416271r = aVar3.g(iIntValue);
                return 0;
            case 13:
                zoVar.f416272s = aVar3.g(iIntValue);
                return 0;
            case 14:
                zoVar.f416273t = aVar3.g(iIntValue);
                return 0;
            case 15:
                zoVar.f416274u = aVar3.g(iIntValue);
                return 0;
            case 16:
                zoVar.f416275v = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
