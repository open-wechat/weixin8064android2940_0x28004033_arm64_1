package gf5;

/* loaded from: classes4.dex */
public class d00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f239137d;

    /* renamed from: e */
    public long f239138e;

    /* renamed from: f */
    public String f239139f;

    /* renamed from: g */
    public boolean f239140g;

    /* renamed from: h */
    public long f239141h;

    /* renamed from: i */
    public String f239142i;

    /* renamed from: m */
    public String f239143m;

    /* renamed from: n */
    public boolean f239144n;

    /* renamed from: o */
    public String f239145o;

    /* renamed from: p */
    public String f239146p;

    /* renamed from: q */
    public final boolean[] f239147q = new boolean[14];

    static {
        new d00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public d00 parseFrom(byte[] bArr) {
        return (d00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d00)) {
            return false;
        }
        d00 d00Var = (d00) fVar;
        return oy0.f.a(this.f239137d, d00Var.f239137d) && oy0.f.a(Long.valueOf(this.f239138e), Long.valueOf(d00Var.f239138e)) && oy0.f.a(this.f239139f, d00Var.f239139f) && oy0.f.a(Boolean.valueOf(this.f239140g), Boolean.valueOf(d00Var.f239140g)) && oy0.f.a(Long.valueOf(this.f239141h), Long.valueOf(d00Var.f239141h)) && oy0.f.a(this.f239142i, d00Var.f239142i) && oy0.f.a(this.f239143m, d00Var.f239143m) && oy0.f.a(Boolean.valueOf(this.f239144n), Boolean.valueOf(d00Var.f239144n)) && oy0.f.a(this.f239145o, d00Var.f239145o) && oy0.f.a(this.f239146p, d00Var.f239146p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239147q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239137d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f239138e);
            }
            String str2 = this.f239139f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.a(4, this.f239140g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f239141h);
            }
            String str3 = this.f239142i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f239143m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            if (zArr[11]) {
                aVar.a(11, this.f239144n);
            }
            String str5 = this.f239145o;
            if (str5 != null && zArr[12]) {
                aVar.j(12, str5);
            }
            String str6 = this.f239146p;
            if (str6 != null && zArr[13]) {
                aVar.j(13, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f239137d;
            if (str7 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str7);
            }
            if (zArr[2]) {
                iJ += gl5.a.h(2, this.f239138e);
            }
            String str8 = this.f239139f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            if (zArr[4]) {
                iJ += gl5.a.a(4, this.f239140g);
            }
            if (zArr[5]) {
                iJ += gl5.a.h(5, this.f239141h);
            }
            String str9 = this.f239142i;
            if (str9 != null && zArr[6]) {
                iJ += gl5.a.j(6, str9);
            }
            String str10 = this.f239143m;
            if (str10 != null && zArr[7]) {
                iJ += gl5.a.j(7, str10);
            }
            if (zArr[11]) {
                iJ += gl5.a.a(11, this.f239144n);
            }
            String str11 = this.f239145o;
            if (str11 != null && zArr[12]) {
                iJ += gl5.a.j(12, str11);
            }
            String str12 = this.f239146p;
            return (str12 == null || !zArr[13]) ? iJ : iJ + gl5.a.j(13, str12);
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
                this.f239137d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239138e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239139f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239140g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239141h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239142i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239143m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
            case 9:
            case 10:
            default:
                return -1;
            case 11:
                this.f239144n = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239145o = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239146p = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
        }
    }
}
