package wq4;

/* loaded from: classes4.dex */
public class t26 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410417d;

    /* renamed from: e, reason: collision with root package name */
    public int f410418e;

    /* renamed from: f, reason: collision with root package name */
    public String f410419f;

    /* renamed from: g, reason: collision with root package name */
    public String f410420g;

    /* renamed from: h, reason: collision with root package name */
    public String f410421h;

    /* renamed from: i, reason: collision with root package name */
    public String f410422i;

    /* renamed from: m, reason: collision with root package name */
    public String f410423m;

    /* renamed from: n, reason: collision with root package name */
    public String f410424n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t26)) {
            return false;
        }
        t26 t26Var = (t26) fVar;
        return oy0.f.a(this.f410417d, t26Var.f410417d) && oy0.f.a(Integer.valueOf(this.f410418e), Integer.valueOf(t26Var.f410418e)) && oy0.f.a(this.f410419f, t26Var.f410419f) && oy0.f.a(this.f410420g, t26Var.f410420g) && oy0.f.a(this.f410421h, t26Var.f410421h) && oy0.f.a(this.f410422i, t26Var.f410422i) && oy0.f.a(this.f410423m, t26Var.f410423m) && oy0.f.a(this.f410424n, t26Var.f410424n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410417d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f410418e);
            String str2 = this.f410419f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410420g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410421h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f410422i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f410423m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f410424n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f410417d;
            int iJ = (str8 != null ? 0 + gl5.a.j(1, str8) : 0) + gl5.a.e(2, this.f410418e);
            String str9 = this.f410419f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f410420g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f410421h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f410422i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            String str13 = this.f410423m;
            if (str13 != null) {
                iJ += gl5.a.j(7, str13);
            }
            String str14 = this.f410424n;
            return str14 != null ? iJ + gl5.a.j(8, str14) : iJ;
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
        t26 t26Var = (t26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t26Var.f410417d = aVar3.k(iIntValue);
                return 0;
            case 2:
                t26Var.f410418e = aVar3.g(iIntValue);
                return 0;
            case 3:
                t26Var.f410419f = aVar3.k(iIntValue);
                return 0;
            case 4:
                t26Var.f410420g = aVar3.k(iIntValue);
                return 0;
            case 5:
                t26Var.f410421h = aVar3.k(iIntValue);
                return 0;
            case 6:
                t26Var.f410422i = aVar3.k(iIntValue);
                return 0;
            case 7:
                t26Var.f410423m = aVar3.k(iIntValue);
                return 0;
            case 8:
                t26Var.f410424n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
