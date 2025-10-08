package wq4;

/* loaded from: classes3.dex */
public class tz3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411171d;

    /* renamed from: e, reason: collision with root package name */
    public String f411172e;

    /* renamed from: f, reason: collision with root package name */
    public int f411173f;

    /* renamed from: g, reason: collision with root package name */
    public int f411174g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f411175h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f411176i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f411177m;

    /* renamed from: n, reason: collision with root package name */
    public String f411178n;

    /* renamed from: o, reason: collision with root package name */
    public long f411179o;

    /* renamed from: p, reason: collision with root package name */
    public long f411180p;

    /* renamed from: q, reason: collision with root package name */
    public long f411181q;

    /* renamed from: r, reason: collision with root package name */
    public String f411182r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tz3)) {
            return false;
        }
        tz3 tz3Var = (tz3) fVar;
        return oy0.f.a(Integer.valueOf(this.f411171d), Integer.valueOf(tz3Var.f411171d)) && oy0.f.a(this.f411172e, tz3Var.f411172e) && oy0.f.a(Integer.valueOf(this.f411173f), Integer.valueOf(tz3Var.f411173f)) && oy0.f.a(Integer.valueOf(this.f411174g), Integer.valueOf(tz3Var.f411174g)) && oy0.f.a(this.f411175h, tz3Var.f411175h) && oy0.f.a(this.f411176i, tz3Var.f411176i) && oy0.f.a(this.f411177m, tz3Var.f411177m) && oy0.f.a(this.f411178n, tz3Var.f411178n) && oy0.f.a(Long.valueOf(this.f411179o), Long.valueOf(tz3Var.f411179o)) && oy0.f.a(Long.valueOf(this.f411180p), Long.valueOf(tz3Var.f411180p)) && oy0.f.a(Long.valueOf(this.f411181q), Long.valueOf(tz3Var.f411181q)) && oy0.f.a(this.f411182r, tz3Var.f411182r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411171d);
            String str = this.f411172e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f411173f);
            aVar.e(4, this.f411174g);
            com.tencent.mm.protobuf.g gVar = this.f411175h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f411176i;
            if (gVar2 != null) {
                aVar.b(6, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f411177m;
            if (gVar3 != null) {
                aVar.b(7, gVar3);
            }
            String str2 = this.f411178n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.h(9, this.f411179o);
            aVar.h(10, this.f411180p);
            aVar.h(11, this.f411181q);
            String str3 = this.f411182r;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411171d) + 0;
            String str4 = this.f411172e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            int iE2 = iE + gl5.a.e(3, this.f411173f) + gl5.a.e(4, this.f411174g);
            com.tencent.mm.protobuf.g gVar4 = this.f411175h;
            if (gVar4 != null) {
                iE2 += gl5.a.b(5, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f411176i;
            if (gVar5 != null) {
                iE2 += gl5.a.b(6, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f411177m;
            if (gVar6 != null) {
                iE2 += gl5.a.b(7, gVar6);
            }
            String str5 = this.f411178n;
            if (str5 != null) {
                iE2 += gl5.a.j(8, str5);
            }
            int iH = iE2 + gl5.a.h(9, this.f411179o) + gl5.a.h(10, this.f411180p) + gl5.a.h(11, this.f411181q);
            String str6 = this.f411182r;
            return str6 != null ? iH + gl5.a.j(12, str6) : iH;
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
        tz3 tz3Var = (tz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tz3Var.f411171d = aVar3.g(iIntValue);
                return 0;
            case 2:
                tz3Var.f411172e = aVar3.k(iIntValue);
                return 0;
            case 3:
                tz3Var.f411173f = aVar3.g(iIntValue);
                return 0;
            case 4:
                tz3Var.f411174g = aVar3.g(iIntValue);
                return 0;
            case 5:
                tz3Var.f411175h = aVar3.d(iIntValue);
                return 0;
            case 6:
                tz3Var.f411176i = aVar3.d(iIntValue);
                return 0;
            case 7:
                tz3Var.f411177m = aVar3.d(iIntValue);
                return 0;
            case 8:
                tz3Var.f411178n = aVar3.k(iIntValue);
                return 0;
            case 9:
                tz3Var.f411179o = aVar3.i(iIntValue);
                return 0;
            case 10:
                tz3Var.f411180p = aVar3.i(iIntValue);
                return 0;
            case 11:
                tz3Var.f411181q = aVar3.i(iIntValue);
                return 0;
            case 12:
                tz3Var.f411182r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
