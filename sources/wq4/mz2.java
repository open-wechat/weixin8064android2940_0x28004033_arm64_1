package wq4;

/* loaded from: classes7.dex */
public class mz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f405265d;

    /* renamed from: e */
    public String f405266e;

    /* renamed from: f */
    public String f405267f;

    /* renamed from: g */
    public int f405268g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f405269h;

    /* renamed from: i */
    public String f405270i;

    /* renamed from: m */
    public String f405271m;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f405272n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mz2)) {
            return false;
        }
        mz2 mz2Var = (mz2) fVar;
        return oy0.f.a(this.f405265d, mz2Var.f405265d) && oy0.f.a(this.f405266e, mz2Var.f405266e) && oy0.f.a(this.f405267f, mz2Var.f405267f) && oy0.f.a(Integer.valueOf(this.f405268g), Integer.valueOf(mz2Var.f405268g)) && oy0.f.a(this.f405269h, mz2Var.f405269h) && oy0.f.a(this.f405270i, mz2Var.f405270i) && oy0.f.a(this.f405271m, mz2Var.f405271m) && oy0.f.a(this.f405272n, mz2Var.f405272n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405265d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405266e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405267f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f405268g);
            com.tencent.mm.protobuf.g gVar = this.f405269h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            String str4 = this.f405270i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f405271m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f405272n;
            if (gVar2 != null) {
                aVar.b(9, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f405265d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f405266e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f405267f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f405268g);
            com.tencent.mm.protobuf.g gVar3 = this.f405269h;
            if (gVar3 != null) {
                iE += gl5.a.b(5, gVar3);
            }
            String str9 = this.f405270i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f405271m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f405272n;
            return gVar4 != null ? iE + gl5.a.b(9, gVar4) : iE;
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
        mz2 mz2Var = (mz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mz2Var.f405265d = aVar3.k(iIntValue);
                return 0;
            case 2:
                mz2Var.f405266e = aVar3.k(iIntValue);
                return 0;
            case 3:
                mz2Var.f405267f = aVar3.k(iIntValue);
                return 0;
            case 4:
                mz2Var.f405268g = aVar3.g(iIntValue);
                return 0;
            case 5:
                mz2Var.f405269h = aVar3.d(iIntValue);
                return 0;
            case 6:
                mz2Var.f405270i = aVar3.k(iIntValue);
                return 0;
            case 7:
                mz2Var.f405271m = aVar3.k(iIntValue);
                return 0;
            case 8:
            default:
                return -1;
            case 9:
                mz2Var.f405272n = aVar3.d(iIntValue);
                return 0;
        }
    }
}
