package wq4;

/* loaded from: classes7.dex */
public class ln4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404273d;

    /* renamed from: e, reason: collision with root package name */
    public String f404274e;

    /* renamed from: f, reason: collision with root package name */
    public int f404275f;

    /* renamed from: g, reason: collision with root package name */
    public int f404276g;

    /* renamed from: h, reason: collision with root package name */
    public String f404277h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ln4)) {
            return false;
        }
        ln4 ln4Var = (ln4) fVar;
        return oy0.f.a(Integer.valueOf(this.f404273d), Integer.valueOf(ln4Var.f404273d)) && oy0.f.a(this.f404274e, ln4Var.f404274e) && oy0.f.a(Integer.valueOf(this.f404275f), Integer.valueOf(ln4Var.f404275f)) && oy0.f.a(Integer.valueOf(this.f404276g), Integer.valueOf(ln4Var.f404276g)) && oy0.f.a(this.f404277h, ln4Var.f404277h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404273d);
            String str = this.f404274e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f404275f);
            aVar.e(5, this.f404276g);
            String str2 = this.f404277h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404273d) + 0;
            String str3 = this.f404274e;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            int iE2 = iE + gl5.a.e(4, this.f404275f) + gl5.a.e(5, this.f404276g);
            String str4 = this.f404277h;
            return str4 != null ? iE2 + gl5.a.j(6, str4) : iE2;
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
        ln4 ln4Var = (ln4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ln4Var.f404273d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ln4Var.f404274e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ln4Var.f404275f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            ln4Var.f404276g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        ln4Var.f404277h = aVar3.k(iIntValue);
        return 0;
    }
}
