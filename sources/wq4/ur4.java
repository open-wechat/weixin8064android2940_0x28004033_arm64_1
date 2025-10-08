package wq4;

/* loaded from: classes10.dex */
public class ur4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411901d;

    /* renamed from: e, reason: collision with root package name */
    public String f411902e;

    /* renamed from: f, reason: collision with root package name */
    public String f411903f;

    /* renamed from: g, reason: collision with root package name */
    public String f411904g;

    /* renamed from: h, reason: collision with root package name */
    public String f411905h;

    /* renamed from: i, reason: collision with root package name */
    public String f411906i;

    /* renamed from: m, reason: collision with root package name */
    public String f411907m;

    /* renamed from: n, reason: collision with root package name */
    public String f411908n;

    /* renamed from: o, reason: collision with root package name */
    public String f411909o;

    /* renamed from: p, reason: collision with root package name */
    public String f411910p;

    /* renamed from: q, reason: collision with root package name */
    public long f411911q;

    static {
        new ur4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ur4 parseFrom(byte[] bArr) {
        return (ur4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ur4)) {
            return false;
        }
        ur4 ur4Var = (ur4) fVar;
        return oy0.f.a(this.f411901d, ur4Var.f411901d) && oy0.f.a(this.f411902e, ur4Var.f411902e) && oy0.f.a(this.f411903f, ur4Var.f411903f) && oy0.f.a(this.f411904g, ur4Var.f411904g) && oy0.f.a(this.f411905h, ur4Var.f411905h) && oy0.f.a(this.f411906i, ur4Var.f411906i) && oy0.f.a(this.f411907m, ur4Var.f411907m) && oy0.f.a(this.f411908n, ur4Var.f411908n) && oy0.f.a(this.f411909o, ur4Var.f411909o) && oy0.f.a(this.f411910p, ur4Var.f411910p) && oy0.f.a(Long.valueOf(this.f411911q), Long.valueOf(ur4Var.f411911q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ur4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411901d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411902e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411903f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f411904g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f411905h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f411906i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f411907m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f411908n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f411909o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            String str10 = this.f411910p;
            if (str10 != null) {
                aVar.j(10, str10);
            }
            aVar.h(11, this.f411911q);
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f411901d;
            int iJ = str11 != null ? 0 + gl5.a.j(1, str11) : 0;
            String str12 = this.f411902e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f411903f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f411904g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f411905h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f411906i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f411907m;
            if (str17 != null) {
                iJ += gl5.a.j(7, str17);
            }
            String str18 = this.f411908n;
            if (str18 != null) {
                iJ += gl5.a.j(8, str18);
            }
            String str19 = this.f411909o;
            if (str19 != null) {
                iJ += gl5.a.j(9, str19);
            }
            String str20 = this.f411910p;
            if (str20 != null) {
                iJ += gl5.a.j(10, str20);
            }
            return iJ + gl5.a.h(11, this.f411911q);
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
                this.f411901d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f411902e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f411903f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f411904g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f411905h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f411906i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f411907m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f411908n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f411909o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f411910p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f411911q = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
