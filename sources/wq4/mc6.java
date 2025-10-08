package wq4;

/* loaded from: classes2.dex */
public class mc6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f404845d;

    /* renamed from: e, reason: collision with root package name */
    public long f404846e;

    /* renamed from: f, reason: collision with root package name */
    public long f404847f;

    /* renamed from: g, reason: collision with root package name */
    public double f404848g;

    /* renamed from: h, reason: collision with root package name */
    public double f404849h;

    /* renamed from: i, reason: collision with root package name */
    public double f404850i;

    /* renamed from: m, reason: collision with root package name */
    public double f404851m;

    /* renamed from: n, reason: collision with root package name */
    public long f404852n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mc6)) {
            return false;
        }
        mc6 mc6Var = (mc6) fVar;
        return oy0.f.a(Long.valueOf(this.f404845d), Long.valueOf(mc6Var.f404845d)) && oy0.f.a(Long.valueOf(this.f404846e), Long.valueOf(mc6Var.f404846e)) && oy0.f.a(Long.valueOf(this.f404847f), Long.valueOf(mc6Var.f404847f)) && oy0.f.a(Double.valueOf(this.f404848g), Double.valueOf(mc6Var.f404848g)) && oy0.f.a(Double.valueOf(this.f404849h), Double.valueOf(mc6Var.f404849h)) && oy0.f.a(Double.valueOf(this.f404850i), Double.valueOf(mc6Var.f404850i)) && oy0.f.a(Double.valueOf(this.f404851m), Double.valueOf(mc6Var.f404851m)) && oy0.f.a(Long.valueOf(this.f404852n), Long.valueOf(mc6Var.f404852n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f404845d);
            aVar.h(2, this.f404846e);
            aVar.h(3, this.f404847f);
            aVar.c(4, this.f404848g);
            aVar.c(5, this.f404849h);
            aVar.c(6, this.f404850i);
            aVar.c(7, this.f404851m);
            aVar.h(8, this.f404852n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f404845d) + 0 + gl5.a.h(2, this.f404846e) + gl5.a.h(3, this.f404847f) + gl5.a.c(4, this.f404848g) + gl5.a.c(5, this.f404849h) + gl5.a.c(6, this.f404850i) + gl5.a.c(7, this.f404851m) + gl5.a.h(8, this.f404852n);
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
        mc6 mc6Var = (mc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mc6Var.f404845d = aVar3.i(iIntValue);
                return 0;
            case 2:
                mc6Var.f404846e = aVar3.i(iIntValue);
                return 0;
            case 3:
                mc6Var.f404847f = aVar3.i(iIntValue);
                return 0;
            case 4:
                mc6Var.f404848g = aVar3.e(iIntValue);
                return 0;
            case 5:
                mc6Var.f404849h = aVar3.e(iIntValue);
                return 0;
            case 6:
                mc6Var.f404850i = aVar3.e(iIntValue);
                return 0;
            case 7:
                mc6Var.f404851m = aVar3.e(iIntValue);
                return 0;
            case 8:
                mc6Var.f404852n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
