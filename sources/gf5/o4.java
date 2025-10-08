package gf5;

/* loaded from: classes8.dex */
public class o4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242902d;

    /* renamed from: e, reason: collision with root package name */
    public String f242903e;

    /* renamed from: f, reason: collision with root package name */
    public String f242904f;

    /* renamed from: g, reason: collision with root package name */
    public String f242905g;

    /* renamed from: h, reason: collision with root package name */
    public String f242906h;

    /* renamed from: i, reason: collision with root package name */
    public String f242907i;

    /* renamed from: m, reason: collision with root package name */
    public String f242908m;

    /* renamed from: n, reason: collision with root package name */
    public int f242909n;

    /* renamed from: o, reason: collision with root package name */
    public int f242910o;

    /* renamed from: p, reason: collision with root package name */
    public int f242911p;

    /* renamed from: q, reason: collision with root package name */
    public int f242912q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f242913r = new boolean[12];

    static {
        new o4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o4 parseFrom(byte[] bArr) {
        return (o4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) fVar;
        return oy0.f.a(this.f242902d, o4Var.f242902d) && oy0.f.a(this.f242903e, o4Var.f242903e) && oy0.f.a(this.f242904f, o4Var.f242904f) && oy0.f.a(this.f242905g, o4Var.f242905g) && oy0.f.a(this.f242906h, o4Var.f242906h) && oy0.f.a(this.f242907i, o4Var.f242907i) && oy0.f.a(this.f242908m, o4Var.f242908m) && oy0.f.a(Integer.valueOf(this.f242909n), Integer.valueOf(o4Var.f242909n)) && oy0.f.a(Integer.valueOf(this.f242910o), Integer.valueOf(o4Var.f242910o)) && oy0.f.a(Integer.valueOf(this.f242911p), Integer.valueOf(o4Var.f242911p)) && oy0.f.a(Integer.valueOf(this.f242912q), Integer.valueOf(o4Var.f242912q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f242913r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242902d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242903e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f242904f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f242905g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f242906h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f242907i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f242908m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            if (zArr[8]) {
                aVar.e(8, this.f242909n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f242910o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f242911p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f242912q);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f242902d;
            if (str8 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str8);
            }
            String str9 = this.f242903e;
            if (str9 != null && zArr[2]) {
                iE += gl5.a.j(2, str9);
            }
            String str10 = this.f242904f;
            if (str10 != null && zArr[3]) {
                iE += gl5.a.j(3, str10);
            }
            String str11 = this.f242905g;
            if (str11 != null && zArr[4]) {
                iE += gl5.a.j(4, str11);
            }
            String str12 = this.f242906h;
            if (str12 != null && zArr[5]) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f242907i;
            if (str13 != null && zArr[6]) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f242908m;
            if (str14 != null && zArr[7]) {
                iE += gl5.a.j(7, str14);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f242909n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f242910o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f242911p);
            }
            return zArr[11] ? iE + gl5.a.e(11, this.f242912q) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f242902d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242903e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242904f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242905g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242906h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242907i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242908m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242909n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242910o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242911p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242912q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
