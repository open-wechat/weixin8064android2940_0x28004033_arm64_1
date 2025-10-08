package wq4;

/* loaded from: classes11.dex */
public class ym6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415343d;

    /* renamed from: e, reason: collision with root package name */
    public int f415344e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f415345f;

    /* renamed from: g, reason: collision with root package name */
    public long f415346g;

    /* renamed from: h, reason: collision with root package name */
    public long f415347h;

    /* renamed from: i, reason: collision with root package name */
    public long f415348i;

    /* renamed from: m, reason: collision with root package name */
    public int f415349m;

    /* renamed from: n, reason: collision with root package name */
    public long f415350n;

    /* renamed from: o, reason: collision with root package name */
    public String f415351o;

    /* renamed from: p, reason: collision with root package name */
    public int f415352p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ym6)) {
            return false;
        }
        ym6 ym6Var = (ym6) fVar;
        return oy0.f.a(this.f415343d, ym6Var.f415343d) && oy0.f.a(Integer.valueOf(this.f415344e), Integer.valueOf(ym6Var.f415344e)) && oy0.f.a(Boolean.valueOf(this.f415345f), Boolean.valueOf(ym6Var.f415345f)) && oy0.f.a(Long.valueOf(this.f415346g), Long.valueOf(ym6Var.f415346g)) && oy0.f.a(Long.valueOf(this.f415347h), Long.valueOf(ym6Var.f415347h)) && oy0.f.a(Long.valueOf(this.f415348i), Long.valueOf(ym6Var.f415348i)) && oy0.f.a(Integer.valueOf(this.f415349m), Integer.valueOf(ym6Var.f415349m)) && oy0.f.a(Long.valueOf(this.f415350n), Long.valueOf(ym6Var.f415350n)) && oy0.f.a(this.f415351o, ym6Var.f415351o) && oy0.f.a(Integer.valueOf(this.f415352p), Integer.valueOf(ym6Var.f415352p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415343d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415344e);
            aVar.a(3, this.f415345f);
            aVar.h(4, this.f415346g);
            aVar.h(5, this.f415347h);
            aVar.h(6, this.f415348i);
            aVar.e(7, this.f415349m);
            aVar.h(8, this.f415350n);
            String str2 = this.f415351o;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            aVar.e(10, this.f415352p);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f415343d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f415344e) + gl5.a.a(3, this.f415345f) + gl5.a.h(4, this.f415346g) + gl5.a.h(5, this.f415347h) + gl5.a.h(6, this.f415348i) + gl5.a.e(7, this.f415349m) + gl5.a.h(8, this.f415350n);
            String str4 = this.f415351o;
            if (str4 != null) {
                iJ += gl5.a.j(9, str4);
            }
            return iJ + gl5.a.e(10, this.f415352p);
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
        ym6 ym6Var = (ym6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ym6Var.f415343d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ym6Var.f415344e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ym6Var.f415345f = aVar3.c(iIntValue);
                return 0;
            case 4:
                ym6Var.f415346g = aVar3.i(iIntValue);
                return 0;
            case 5:
                ym6Var.f415347h = aVar3.i(iIntValue);
                return 0;
            case 6:
                ym6Var.f415348i = aVar3.i(iIntValue);
                return 0;
            case 7:
                ym6Var.f415349m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ym6Var.f415350n = aVar3.i(iIntValue);
                return 0;
            case 9:
                ym6Var.f415351o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ym6Var.f415352p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
