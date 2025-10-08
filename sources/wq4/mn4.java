package wq4;

/* loaded from: classes7.dex */
public class mn4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405048d;

    /* renamed from: e, reason: collision with root package name */
    public String f405049e;

    /* renamed from: f, reason: collision with root package name */
    public int f405050f;

    /* renamed from: g, reason: collision with root package name */
    public int f405051g;

    /* renamed from: h, reason: collision with root package name */
    public String f405052h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mn4)) {
            return false;
        }
        mn4 mn4Var = (mn4) fVar;
        return oy0.f.a(Integer.valueOf(this.f405048d), Integer.valueOf(mn4Var.f405048d)) && oy0.f.a(this.f405049e, mn4Var.f405049e) && oy0.f.a(Integer.valueOf(this.f405050f), Integer.valueOf(mn4Var.f405050f)) && oy0.f.a(Integer.valueOf(this.f405051g), Integer.valueOf(mn4Var.f405051g)) && oy0.f.a(this.f405052h, mn4Var.f405052h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405048d);
            String str = this.f405049e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f405050f);
            aVar.e(5, this.f405051g);
            String str2 = this.f405052h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405048d) + 0;
            String str3 = this.f405049e;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            int iE2 = iE + gl5.a.e(4, this.f405050f) + gl5.a.e(5, this.f405051g);
            String str4 = this.f405052h;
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
        mn4 mn4Var = (mn4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mn4Var.f405048d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mn4Var.f405049e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            mn4Var.f405050f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            mn4Var.f405051g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        mn4Var.f405052h = aVar3.k(iIntValue);
        return 0;
    }
}
