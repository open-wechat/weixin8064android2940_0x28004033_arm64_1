package gf5;

/* loaded from: classes2.dex */
public class qb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243642d;

    /* renamed from: e, reason: collision with root package name */
    public String f243643e;

    /* renamed from: f, reason: collision with root package name */
    public String f243644f;

    /* renamed from: g, reason: collision with root package name */
    public String f243645g;

    /* renamed from: h, reason: collision with root package name */
    public String f243646h;

    /* renamed from: i, reason: collision with root package name */
    public String f243647i;

    /* renamed from: m, reason: collision with root package name */
    public String f243648m;

    /* renamed from: n, reason: collision with root package name */
    public String f243649n;

    /* renamed from: o, reason: collision with root package name */
    public String f243650o;

    /* renamed from: p, reason: collision with root package name */
    public String f243651p;

    /* renamed from: q, reason: collision with root package name */
    public String f243652q;

    /* renamed from: r, reason: collision with root package name */
    public String f243653r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f243654s = new boolean[16];

    static {
        new qb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qb parseFrom(byte[] bArr) {
        return (qb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qb)) {
            return false;
        }
        qb qbVar = (qb) fVar;
        return oy0.f.a(this.f243642d, qbVar.f243642d) && oy0.f.a(this.f243643e, qbVar.f243643e) && oy0.f.a(this.f243644f, qbVar.f243644f) && oy0.f.a(this.f243645g, qbVar.f243645g) && oy0.f.a(this.f243646h, qbVar.f243646h) && oy0.f.a(this.f243647i, qbVar.f243647i) && oy0.f.a(this.f243648m, qbVar.f243648m) && oy0.f.a(this.f243649n, qbVar.f243649n) && oy0.f.a(this.f243650o, qbVar.f243650o) && oy0.f.a(this.f243651p, qbVar.f243651p) && oy0.f.a(this.f243652q, qbVar.f243652q) && oy0.f.a(this.f243653r, qbVar.f243653r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243654s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243642d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243643e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f243644f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f243645g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f243646h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f243647i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f243648m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f243649n;
            if (str8 != null && zArr[11]) {
                aVar.j(11, str8);
            }
            String str9 = this.f243650o;
            if (str9 != null && zArr[12]) {
                aVar.j(12, str9);
            }
            String str10 = this.f243651p;
            if (str10 != null && zArr[13]) {
                aVar.j(13, str10);
            }
            String str11 = this.f243652q;
            if (str11 != null && zArr[14]) {
                aVar.j(14, str11);
            }
            String str12 = this.f243653r;
            if (str12 == null || !zArr[15]) {
                return 0;
            }
            aVar.j(15, str12);
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f243642d;
            int iJ = (str13 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str13);
            String str14 = this.f243643e;
            if (str14 != null && zArr[2]) {
                iJ += gl5.a.j(2, str14);
            }
            String str15 = this.f243644f;
            if (str15 != null && zArr[3]) {
                iJ += gl5.a.j(3, str15);
            }
            String str16 = this.f243645g;
            if (str16 != null && zArr[4]) {
                iJ += gl5.a.j(4, str16);
            }
            String str17 = this.f243646h;
            if (str17 != null && zArr[5]) {
                iJ += gl5.a.j(5, str17);
            }
            String str18 = this.f243647i;
            if (str18 != null && zArr[6]) {
                iJ += gl5.a.j(6, str18);
            }
            String str19 = this.f243648m;
            if (str19 != null && zArr[7]) {
                iJ += gl5.a.j(7, str19);
            }
            String str20 = this.f243649n;
            if (str20 != null && zArr[11]) {
                iJ += gl5.a.j(11, str20);
            }
            String str21 = this.f243650o;
            if (str21 != null && zArr[12]) {
                iJ += gl5.a.j(12, str21);
            }
            String str22 = this.f243651p;
            if (str22 != null && zArr[13]) {
                iJ += gl5.a.j(13, str22);
            }
            String str23 = this.f243652q;
            if (str23 != null && zArr[14]) {
                iJ += gl5.a.j(14, str23);
            }
            String str24 = this.f243653r;
            return (str24 == null || !zArr[15]) ? iJ : iJ + gl5.a.j(15, str24);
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
                this.f243642d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243643e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243644f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243645g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243646h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243647i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243648m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
            case 9:
            case 10:
            default:
                return -1;
            case 11:
                this.f243649n = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243650o = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243651p = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243652q = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243653r = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
        }
    }
}
