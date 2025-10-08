package wq4;

/* loaded from: classes4.dex */
public class zv5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416416d;

    /* renamed from: e, reason: collision with root package name */
    public String f416417e;

    /* renamed from: f, reason: collision with root package name */
    public String f416418f;

    /* renamed from: g, reason: collision with root package name */
    public String f416419g;

    /* renamed from: h, reason: collision with root package name */
    public String f416420h;

    /* renamed from: i, reason: collision with root package name */
    public String f416421i;

    /* renamed from: m, reason: collision with root package name */
    public int f416422m;

    /* renamed from: n, reason: collision with root package name */
    public String f416423n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zv5)) {
            return false;
        }
        zv5 zv5Var = (zv5) fVar;
        return oy0.f.a(this.f416416d, zv5Var.f416416d) && oy0.f.a(this.f416417e, zv5Var.f416417e) && oy0.f.a(this.f416418f, zv5Var.f416418f) && oy0.f.a(this.f416419g, zv5Var.f416419g) && oy0.f.a(this.f416420h, zv5Var.f416420h) && oy0.f.a(this.f416421i, zv5Var.f416421i) && oy0.f.a(Integer.valueOf(this.f416422m), Integer.valueOf(zv5Var.f416422m)) && oy0.f.a(this.f416423n, zv5Var.f416423n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416416d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416417e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f416418f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f416419g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f416420h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f416421i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f416422m);
            String str7 = this.f416423n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f416416d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f416417e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f416418f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f416419g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f416420h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f416421i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            int iE = iJ + gl5.a.e(7, this.f416422m);
            String str14 = this.f416423n;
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
        zv5 zv5Var = (zv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zv5Var.f416416d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zv5Var.f416417e = aVar3.k(iIntValue);
                return 0;
            case 3:
                zv5Var.f416418f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zv5Var.f416419g = aVar3.k(iIntValue);
                return 0;
            case 5:
                zv5Var.f416420h = aVar3.k(iIntValue);
                return 0;
            case 6:
                zv5Var.f416421i = aVar3.k(iIntValue);
                return 0;
            case 7:
                zv5Var.f416422m = aVar3.g(iIntValue);
                return 0;
            case 8:
                zv5Var.f416423n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
