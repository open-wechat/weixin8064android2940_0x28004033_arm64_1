package wq4;

/* loaded from: classes7.dex */
public class b06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395210d;

    /* renamed from: e, reason: collision with root package name */
    public int f395211e;

    /* renamed from: f, reason: collision with root package name */
    public double f395212f;

    /* renamed from: g, reason: collision with root package name */
    public double f395213g;

    /* renamed from: h, reason: collision with root package name */
    public int f395214h;

    /* renamed from: i, reason: collision with root package name */
    public int f395215i;

    /* renamed from: m, reason: collision with root package name */
    public String f395216m;

    /* renamed from: n, reason: collision with root package name */
    public String f395217n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b06)) {
            return false;
        }
        b06 b06Var = (b06) fVar;
        return oy0.f.a(Integer.valueOf(this.f395210d), Integer.valueOf(b06Var.f395210d)) && oy0.f.a(Integer.valueOf(this.f395211e), Integer.valueOf(b06Var.f395211e)) && oy0.f.a(Double.valueOf(this.f395212f), Double.valueOf(b06Var.f395212f)) && oy0.f.a(Double.valueOf(this.f395213g), Double.valueOf(b06Var.f395213g)) && oy0.f.a(Integer.valueOf(this.f395214h), Integer.valueOf(b06Var.f395214h)) && oy0.f.a(Integer.valueOf(this.f395215i), Integer.valueOf(b06Var.f395215i)) && oy0.f.a(this.f395216m, b06Var.f395216m) && oy0.f.a(this.f395217n, b06Var.f395217n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395210d);
            aVar.e(2, this.f395211e);
            aVar.c(3, this.f395212f);
            aVar.c(4, this.f395213g);
            aVar.e(5, this.f395214h);
            aVar.e(6, this.f395215i);
            String str = this.f395216m;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f395217n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395210d) + 0 + gl5.a.e(2, this.f395211e) + gl5.a.c(3, this.f395212f) + gl5.a.c(4, this.f395213g) + gl5.a.e(5, this.f395214h) + gl5.a.e(6, this.f395215i);
            String str3 = this.f395216m;
            if (str3 != null) {
                iE += gl5.a.j(7, str3);
            }
            String str4 = this.f395217n;
            return str4 != null ? iE + gl5.a.j(8, str4) : iE;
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
        b06 b06Var = (b06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b06Var.f395210d = aVar3.g(iIntValue);
                return 0;
            case 2:
                b06Var.f395211e = aVar3.g(iIntValue);
                return 0;
            case 3:
                b06Var.f395212f = aVar3.e(iIntValue);
                return 0;
            case 4:
                b06Var.f395213g = aVar3.e(iIntValue);
                return 0;
            case 5:
                b06Var.f395214h = aVar3.g(iIntValue);
                return 0;
            case 6:
                b06Var.f395215i = aVar3.g(iIntValue);
                return 0;
            case 7:
                b06Var.f395216m = aVar3.k(iIntValue);
                return 0;
            case 8:
                b06Var.f395217n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
