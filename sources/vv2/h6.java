package vv2;

/* loaded from: classes9.dex */
public class h6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386469d;

    /* renamed from: e, reason: collision with root package name */
    public String f386470e;

    /* renamed from: f, reason: collision with root package name */
    public String f386471f;

    /* renamed from: g, reason: collision with root package name */
    public String f386472g;

    /* renamed from: h, reason: collision with root package name */
    public String f386473h;

    /* renamed from: i, reason: collision with root package name */
    public int f386474i;

    /* renamed from: m, reason: collision with root package name */
    public String f386475m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h6)) {
            return false;
        }
        h6 h6Var = (h6) fVar;
        return oy0.f.a(this.f386469d, h6Var.f386469d) && oy0.f.a(this.f386470e, h6Var.f386470e) && oy0.f.a(this.f386471f, h6Var.f386471f) && oy0.f.a(this.f386472g, h6Var.f386472g) && oy0.f.a(this.f386473h, h6Var.f386473h) && oy0.f.a(Integer.valueOf(this.f386474i), Integer.valueOf(h6Var.f386474i)) && oy0.f.a(this.f386475m, h6Var.f386475m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386469d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386470e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386471f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386472g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386473h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f386474i);
            String str6 = this.f386475m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f386469d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f386470e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f386471f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f386472g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f386473h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iE = iJ + gl5.a.e(6, this.f386474i);
            String str12 = this.f386475m;
            return str12 != null ? iE + gl5.a.j(7, str12) : iE;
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
        h6 h6Var = (h6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                h6Var.f386469d = aVar3.k(iIntValue);
                return 0;
            case 2:
                h6Var.f386470e = aVar3.k(iIntValue);
                return 0;
            case 3:
                h6Var.f386471f = aVar3.k(iIntValue);
                return 0;
            case 4:
                h6Var.f386472g = aVar3.k(iIntValue);
                return 0;
            case 5:
                h6Var.f386473h = aVar3.k(iIntValue);
                return 0;
            case 6:
                h6Var.f386474i = aVar3.g(iIntValue);
                return 0;
            case 7:
                h6Var.f386475m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
