package ks1;

/* loaded from: classes2.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f293934d;

    /* renamed from: e, reason: collision with root package name */
    public String f293935e;

    /* renamed from: f, reason: collision with root package name */
    public String f293936f;

    /* renamed from: g, reason: collision with root package name */
    public String f293937g;

    /* renamed from: h, reason: collision with root package name */
    public String f293938h;

    /* renamed from: i, reason: collision with root package name */
    public String f293939i;

    /* renamed from: m, reason: collision with root package name */
    public int f293940m;

    /* renamed from: n, reason: collision with root package name */
    public String f293941n;

    /* renamed from: o, reason: collision with root package name */
    public String f293942o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(Integer.valueOf(this.f293934d), Integer.valueOf(oVar.f293934d)) && oy0.f.a(this.f293935e, oVar.f293935e) && oy0.f.a(this.f293936f, oVar.f293936f) && oy0.f.a(this.f293937g, oVar.f293937g) && oy0.f.a(this.f293938h, oVar.f293938h) && oy0.f.a(this.f293939i, oVar.f293939i) && oy0.f.a(Integer.valueOf(this.f293940m), Integer.valueOf(oVar.f293940m)) && oy0.f.a(this.f293941n, oVar.f293941n) && oy0.f.a(this.f293942o, oVar.f293942o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f293934d);
            String str = this.f293935e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f293936f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f293937g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f293938h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f293939i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f293940m);
            String str6 = this.f293941n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f293942o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f293934d) + 0;
            String str8 = this.f293935e;
            if (str8 != null) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f293936f;
            if (str9 != null) {
                iE += gl5.a.j(3, str9);
            }
            String str10 = this.f293937g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f293938h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f293939i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            int iE2 = iE + gl5.a.e(7, this.f293940m);
            String str13 = this.f293941n;
            if (str13 != null) {
                iE2 += gl5.a.j(8, str13);
            }
            String str14 = this.f293942o;
            return str14 != null ? iE2 + gl5.a.j(9, str14) : iE2;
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
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oVar.f293934d = aVar3.g(iIntValue);
                return 0;
            case 2:
                oVar.f293935e = aVar3.k(iIntValue);
                return 0;
            case 3:
                oVar.f293936f = aVar3.k(iIntValue);
                return 0;
            case 4:
                oVar.f293937g = aVar3.k(iIntValue);
                return 0;
            case 5:
                oVar.f293938h = aVar3.k(iIntValue);
                return 0;
            case 6:
                oVar.f293939i = aVar3.k(iIntValue);
                return 0;
            case 7:
                oVar.f293940m = aVar3.g(iIntValue);
                return 0;
            case 8:
                oVar.f293941n = aVar3.k(iIntValue);
                return 0;
            case 9:
                oVar.f293942o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
