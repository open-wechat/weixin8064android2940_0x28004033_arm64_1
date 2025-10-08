package xg3;

/* loaded from: classes4.dex */
public class w0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f423530d;

    /* renamed from: e, reason: collision with root package name */
    public String f423531e;

    /* renamed from: f, reason: collision with root package name */
    public int f423532f;

    /* renamed from: g, reason: collision with root package name */
    public String f423533g;

    /* renamed from: h, reason: collision with root package name */
    public String f423534h;

    /* renamed from: i, reason: collision with root package name */
    public String f423535i;

    /* renamed from: m, reason: collision with root package name */
    public String f423536m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) fVar;
        return oy0.f.a(this.f423530d, w0Var.f423530d) && oy0.f.a(this.f423531e, w0Var.f423531e) && oy0.f.a(Integer.valueOf(this.f423532f), Integer.valueOf(w0Var.f423532f)) && oy0.f.a(this.f423533g, w0Var.f423533g) && oy0.f.a(this.f423534h, w0Var.f423534h) && oy0.f.a(this.f423535i, w0Var.f423535i) && oy0.f.a(this.f423536m, w0Var.f423536m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f423530d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f423531e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f423532f);
            String str3 = this.f423533g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f423534h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f423535i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f423536m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f423530d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f423531e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f423532f);
            String str9 = this.f423533g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f423534h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f423535i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f423536m;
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
        w0 w0Var = (w0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w0Var.f423530d = aVar3.k(iIntValue);
                return 0;
            case 2:
                w0Var.f423531e = aVar3.k(iIntValue);
                return 0;
            case 3:
                w0Var.f423532f = aVar3.g(iIntValue);
                return 0;
            case 4:
                w0Var.f423533g = aVar3.k(iIntValue);
                return 0;
            case 5:
                w0Var.f423534h = aVar3.k(iIntValue);
                return 0;
            case 6:
                w0Var.f423535i = aVar3.k(iIntValue);
                return 0;
            case 7:
                w0Var.f423536m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
