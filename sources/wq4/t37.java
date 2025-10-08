package wq4;

/* loaded from: classes8.dex */
public class t37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f410442d;

    /* renamed from: e */
    public String f410443e;

    /* renamed from: f */
    public String f410444f;

    /* renamed from: g */
    public String f410445g;

    /* renamed from: h */
    public String f410446h;

    /* renamed from: i */
    public String f410447i;

    /* renamed from: m */
    public int f410448m;

    /* renamed from: n */
    public String f410449n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t37)) {
            return false;
        }
        t37 t37Var = (t37) fVar;
        return oy0.f.a(this.f410442d, t37Var.f410442d) && oy0.f.a(this.f410443e, t37Var.f410443e) && oy0.f.a(this.f410444f, t37Var.f410444f) && oy0.f.a(this.f410445g, t37Var.f410445g) && oy0.f.a(this.f410446h, t37Var.f410446h) && oy0.f.a(this.f410447i, t37Var.f410447i) && oy0.f.a(Integer.valueOf(this.f410448m), Integer.valueOf(t37Var.f410448m)) && oy0.f.a(this.f410449n, t37Var.f410449n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410442d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410443e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410444f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f410445g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f410446h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f410447i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f410448m);
            String str7 = this.f410449n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f410442d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f410443e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f410444f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f410445g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f410446h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f410447i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            int iE = iJ + gl5.a.e(7, this.f410448m);
            String str14 = this.f410449n;
            return str14 != null ? iE + gl5.a.j(8, str14) : iE;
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
        t37 t37Var = (t37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t37Var.f410442d = aVar3.k(iIntValue);
                return 0;
            case 2:
                t37Var.f410443e = aVar3.k(iIntValue);
                return 0;
            case 3:
                t37Var.f410444f = aVar3.k(iIntValue);
                return 0;
            case 4:
                t37Var.f410445g = aVar3.k(iIntValue);
                return 0;
            case 5:
                t37Var.f410446h = aVar3.k(iIntValue);
                return 0;
            case 6:
                t37Var.f410447i = aVar3.k(iIntValue);
                return 0;
            case 7:
                t37Var.f410448m = aVar3.g(iIntValue);
                return 0;
            case 8:
                t37Var.f410449n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
