package wq4;

/* loaded from: classes2.dex */
public class c64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f396195d;

    /* renamed from: e */
    public String f396196e;

    /* renamed from: f */
    public String f396197f;

    /* renamed from: g */
    public String f396198g;

    /* renamed from: h */
    public int f396199h;

    /* renamed from: i */
    public String f396200i;

    /* renamed from: m */
    public String f396201m;

    /* renamed from: n */
    public String f396202n;

    /* renamed from: o */
    public int f396203o;

    /* renamed from: p */
    public boolean f396204p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c64)) {
            return false;
        }
        c64 c64Var = (c64) fVar;
        return oy0.f.a(Long.valueOf(this.f396195d), Long.valueOf(c64Var.f396195d)) && oy0.f.a(this.f396196e, c64Var.f396196e) && oy0.f.a(this.f396197f, c64Var.f396197f) && oy0.f.a(this.f396198g, c64Var.f396198g) && oy0.f.a(Integer.valueOf(this.f396199h), Integer.valueOf(c64Var.f396199h)) && oy0.f.a(this.f396200i, c64Var.f396200i) && oy0.f.a(this.f396201m, c64Var.f396201m) && oy0.f.a(this.f396202n, c64Var.f396202n) && oy0.f.a(Integer.valueOf(this.f396203o), Integer.valueOf(c64Var.f396203o)) && oy0.f.a(Boolean.valueOf(this.f396204p), Boolean.valueOf(c64Var.f396204p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f396195d);
            String str = this.f396196e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396197f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396198g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f396199h);
            String str4 = this.f396200i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f396201m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f396202n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(9, this.f396203o);
            aVar.a(10, this.f396204p);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f396195d) + 0;
            String str7 = this.f396196e;
            if (str7 != null) {
                iH += gl5.a.j(2, str7);
            }
            String str8 = this.f396197f;
            if (str8 != null) {
                iH += gl5.a.j(3, str8);
            }
            String str9 = this.f396198g;
            if (str9 != null) {
                iH += gl5.a.j(4, str9);
            }
            int iE = iH + gl5.a.e(5, this.f396199h);
            String str10 = this.f396200i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f396201m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f396202n;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            return iE + gl5.a.e(9, this.f396203o) + gl5.a.a(10, this.f396204p);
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
        c64 c64Var = (c64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c64Var.f396195d = aVar3.i(iIntValue);
                return 0;
            case 2:
                c64Var.f396196e = aVar3.k(iIntValue);
                return 0;
            case 3:
                c64Var.f396197f = aVar3.k(iIntValue);
                return 0;
            case 4:
                c64Var.f396198g = aVar3.k(iIntValue);
                return 0;
            case 5:
                c64Var.f396199h = aVar3.g(iIntValue);
                return 0;
            case 6:
                c64Var.f396200i = aVar3.k(iIntValue);
                return 0;
            case 7:
                c64Var.f396201m = aVar3.k(iIntValue);
                return 0;
            case 8:
                c64Var.f396202n = aVar3.k(iIntValue);
                return 0;
            case 9:
                c64Var.f396203o = aVar3.g(iIntValue);
                return 0;
            case 10:
                c64Var.f396204p = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
