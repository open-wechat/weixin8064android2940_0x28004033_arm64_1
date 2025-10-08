package wq4;

/* loaded from: classes7.dex */
public class lm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404211d;

    /* renamed from: e, reason: collision with root package name */
    public String f404212e;

    /* renamed from: f, reason: collision with root package name */
    public String f404213f;

    /* renamed from: g, reason: collision with root package name */
    public String f404214g;

    /* renamed from: h, reason: collision with root package name */
    public String f404215h;

    /* renamed from: i, reason: collision with root package name */
    public String f404216i;

    /* renamed from: m, reason: collision with root package name */
    public String f404217m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lm)) {
            return false;
        }
        lm lmVar = (lm) fVar;
        return oy0.f.a(this.f404211d, lmVar.f404211d) && oy0.f.a(this.f404212e, lmVar.f404212e) && oy0.f.a(this.f404213f, lmVar.f404213f) && oy0.f.a(this.f404214g, lmVar.f404214g) && oy0.f.a(this.f404215h, lmVar.f404215h) && oy0.f.a(this.f404216i, lmVar.f404216i) && oy0.f.a(this.f404217m, lmVar.f404217m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404211d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404212e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404213f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f404214g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f404215h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f404216i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f404217m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f404211d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f404212e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f404213f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f404214g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f404215h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f404216i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f404217m;
            return str14 != null ? iJ + gl5.a.j(7, str14) : iJ;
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
        lm lmVar = (lm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lmVar.f404211d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lmVar.f404212e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lmVar.f404213f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lmVar.f404214g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lmVar.f404215h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lmVar.f404216i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lmVar.f404217m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
