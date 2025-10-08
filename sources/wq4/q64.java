package wq4;

/* loaded from: classes4.dex */
public class q64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408056d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f408057e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f408058f;

    /* renamed from: g, reason: collision with root package name */
    public int f408059g;

    /* renamed from: h, reason: collision with root package name */
    public int f408060h;

    /* renamed from: i, reason: collision with root package name */
    public int f408061i;

    /* renamed from: m, reason: collision with root package name */
    public int f408062m;

    /* renamed from: n, reason: collision with root package name */
    public String f408063n;

    /* renamed from: o, reason: collision with root package name */
    public int f408064o;

    /* renamed from: p, reason: collision with root package name */
    public String f408065p;

    /* renamed from: q, reason: collision with root package name */
    public int f408066q;

    /* renamed from: r, reason: collision with root package name */
    public int f408067r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q64)) {
            return false;
        }
        q64 q64Var = (q64) fVar;
        return oy0.f.a(Integer.valueOf(this.f408056d), Integer.valueOf(q64Var.f408056d)) && oy0.f.a(Integer.valueOf(this.f408057e), Integer.valueOf(q64Var.f408057e)) && oy0.f.a(this.f408058f, q64Var.f408058f) && oy0.f.a(Integer.valueOf(this.f408059g), Integer.valueOf(q64Var.f408059g)) && oy0.f.a(Integer.valueOf(this.f408060h), Integer.valueOf(q64Var.f408060h)) && oy0.f.a(Integer.valueOf(this.f408061i), Integer.valueOf(q64Var.f408061i)) && oy0.f.a(Integer.valueOf(this.f408062m), Integer.valueOf(q64Var.f408062m)) && oy0.f.a(this.f408063n, q64Var.f408063n) && oy0.f.a(Integer.valueOf(this.f408064o), Integer.valueOf(q64Var.f408064o)) && oy0.f.a(this.f408065p, q64Var.f408065p) && oy0.f.a(Integer.valueOf(this.f408066q), Integer.valueOf(q64Var.f408066q)) && oy0.f.a(Integer.valueOf(this.f408067r), Integer.valueOf(q64Var.f408067r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408056d);
            aVar.e(2, this.f408057e);
            String str = this.f408058f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f408059g);
            aVar.e(5, this.f408060h);
            aVar.e(6, this.f408061i);
            aVar.e(7, this.f408062m);
            String str2 = this.f408063n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.e(9, this.f408064o);
            String str3 = this.f408065p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.e(11, this.f408066q);
            aVar.e(12, this.f408067r);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408056d) + 0 + gl5.a.e(2, this.f408057e);
            String str4 = this.f408058f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            int iE2 = iE + gl5.a.e(4, this.f408059g) + gl5.a.e(5, this.f408060h) + gl5.a.e(6, this.f408061i) + gl5.a.e(7, this.f408062m);
            String str5 = this.f408063n;
            if (str5 != null) {
                iE2 += gl5.a.j(8, str5);
            }
            int iE3 = iE2 + gl5.a.e(9, this.f408064o);
            String str6 = this.f408065p;
            if (str6 != null) {
                iE3 += gl5.a.j(10, str6);
            }
            return iE3 + gl5.a.e(11, this.f408066q) + gl5.a.e(12, this.f408067r);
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
        q64 q64Var = (q64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q64Var.f408056d = aVar3.g(iIntValue);
                return 0;
            case 2:
                q64Var.f408057e = aVar3.g(iIntValue);
                return 0;
            case 3:
                q64Var.f408058f = aVar3.k(iIntValue);
                return 0;
            case 4:
                q64Var.f408059g = aVar3.g(iIntValue);
                return 0;
            case 5:
                q64Var.f408060h = aVar3.g(iIntValue);
                return 0;
            case 6:
                q64Var.f408061i = aVar3.g(iIntValue);
                return 0;
            case 7:
                q64Var.f408062m = aVar3.g(iIntValue);
                return 0;
            case 8:
                q64Var.f408063n = aVar3.k(iIntValue);
                return 0;
            case 9:
                q64Var.f408064o = aVar3.g(iIntValue);
                return 0;
            case 10:
                q64Var.f408065p = aVar3.k(iIntValue);
                return 0;
            case 11:
                q64Var.f408066q = aVar3.g(iIntValue);
                return 0;
            case 12:
                q64Var.f408067r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
