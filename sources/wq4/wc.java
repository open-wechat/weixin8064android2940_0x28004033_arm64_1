package wq4;

/* loaded from: classes7.dex */
public class wc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413279d;

    /* renamed from: e, reason: collision with root package name */
    public String f413280e;

    /* renamed from: f, reason: collision with root package name */
    public String f413281f;

    /* renamed from: g, reason: collision with root package name */
    public String f413282g;

    /* renamed from: h, reason: collision with root package name */
    public String f413283h;

    /* renamed from: i, reason: collision with root package name */
    public String f413284i;

    /* renamed from: m, reason: collision with root package name */
    public String f413285m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wc)) {
            return false;
        }
        wc wcVar = (wc) fVar;
        return oy0.f.a(this.f413279d, wcVar.f413279d) && oy0.f.a(this.f413280e, wcVar.f413280e) && oy0.f.a(this.f413281f, wcVar.f413281f) && oy0.f.a(this.f413282g, wcVar.f413282g) && oy0.f.a(this.f413283h, wcVar.f413283h) && oy0.f.a(this.f413284i, wcVar.f413284i) && oy0.f.a(this.f413285m, wcVar.f413285m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413279d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413280e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f413281f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f413282g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f413283h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f413284i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f413285m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f413279d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f413280e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f413281f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f413282g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f413283h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f413284i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f413285m;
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
        wc wcVar = (wc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wcVar.f413279d = aVar3.k(iIntValue);
                return 0;
            case 2:
                wcVar.f413280e = aVar3.k(iIntValue);
                return 0;
            case 3:
                wcVar.f413281f = aVar3.k(iIntValue);
                return 0;
            case 4:
                wcVar.f413282g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wcVar.f413283h = aVar3.k(iIntValue);
                return 0;
            case 6:
                wcVar.f413284i = aVar3.k(iIntValue);
                return 0;
            case 7:
                wcVar.f413285m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
