package wq4;

/* loaded from: classes4.dex */
public class dk3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397398d;

    /* renamed from: e, reason: collision with root package name */
    public String f397399e;

    /* renamed from: f, reason: collision with root package name */
    public String f397400f;

    /* renamed from: g, reason: collision with root package name */
    public String f397401g;

    /* renamed from: h, reason: collision with root package name */
    public int f397402h;

    /* renamed from: i, reason: collision with root package name */
    public String f397403i;

    /* renamed from: m, reason: collision with root package name */
    public String f397404m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dk3)) {
            return false;
        }
        dk3 dk3Var = (dk3) fVar;
        return oy0.f.a(this.f397398d, dk3Var.f397398d) && oy0.f.a(this.f397399e, dk3Var.f397399e) && oy0.f.a(this.f397400f, dk3Var.f397400f) && oy0.f.a(this.f397401g, dk3Var.f397401g) && oy0.f.a(Integer.valueOf(this.f397402h), Integer.valueOf(dk3Var.f397402h)) && oy0.f.a(this.f397403i, dk3Var.f397403i) && oy0.f.a(this.f397404m, dk3Var.f397404m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397398d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397399e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397400f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f397401g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f397402h);
            String str5 = this.f397403i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f397404m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f397398d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f397399e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f397400f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f397401g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            int iE = iJ + gl5.a.e(5, this.f397402h);
            String str11 = this.f397403i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f397404m;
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
        dk3 dk3Var = (dk3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dk3Var.f397398d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dk3Var.f397399e = aVar3.k(iIntValue);
                return 0;
            case 3:
                dk3Var.f397400f = aVar3.k(iIntValue);
                return 0;
            case 4:
                dk3Var.f397401g = aVar3.k(iIntValue);
                return 0;
            case 5:
                dk3Var.f397402h = aVar3.g(iIntValue);
                return 0;
            case 6:
                dk3Var.f397403i = aVar3.k(iIntValue);
                return 0;
            case 7:
                dk3Var.f397404m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
