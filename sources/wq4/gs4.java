package wq4;

/* loaded from: classes8.dex */
public class gs4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400249d;

    /* renamed from: e, reason: collision with root package name */
    public String f400250e;

    /* renamed from: f, reason: collision with root package name */
    public String f400251f;

    /* renamed from: g, reason: collision with root package name */
    public String f400252g;

    /* renamed from: h, reason: collision with root package name */
    public String f400253h;

    /* renamed from: i, reason: collision with root package name */
    public String f400254i;

    /* renamed from: m, reason: collision with root package name */
    public int f400255m;

    /* renamed from: n, reason: collision with root package name */
    public int f400256n;

    /* renamed from: o, reason: collision with root package name */
    public int f400257o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gs4)) {
            return false;
        }
        gs4 gs4Var = (gs4) fVar;
        return oy0.f.a(this.f400249d, gs4Var.f400249d) && oy0.f.a(this.f400250e, gs4Var.f400250e) && oy0.f.a(this.f400251f, gs4Var.f400251f) && oy0.f.a(this.f400252g, gs4Var.f400252g) && oy0.f.a(this.f400253h, gs4Var.f400253h) && oy0.f.a(this.f400254i, gs4Var.f400254i) && oy0.f.a(Integer.valueOf(this.f400255m), Integer.valueOf(gs4Var.f400255m)) && oy0.f.a(Integer.valueOf(this.f400256n), Integer.valueOf(gs4Var.f400256n)) && oy0.f.a(Integer.valueOf(this.f400257o), Integer.valueOf(gs4Var.f400257o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400249d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400250e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400251f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f400252g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f400253h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f400254i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f400255m);
            aVar.e(8, this.f400256n);
            aVar.e(9, this.f400257o);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f400249d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f400250e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f400251f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f400252g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f400253h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f400254i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            return iJ + gl5.a.e(7, this.f400255m) + gl5.a.e(8, this.f400256n) + gl5.a.e(9, this.f400257o);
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
        gs4 gs4Var = (gs4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gs4Var.f400249d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gs4Var.f400250e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gs4Var.f400251f = aVar3.k(iIntValue);
                return 0;
            case 4:
                gs4Var.f400252g = aVar3.k(iIntValue);
                return 0;
            case 5:
                gs4Var.f400253h = aVar3.k(iIntValue);
                return 0;
            case 6:
                gs4Var.f400254i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gs4Var.f400255m = aVar3.g(iIntValue);
                return 0;
            case 8:
                gs4Var.f400256n = aVar3.g(iIntValue);
                return 0;
            case 9:
                gs4Var.f400257o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
