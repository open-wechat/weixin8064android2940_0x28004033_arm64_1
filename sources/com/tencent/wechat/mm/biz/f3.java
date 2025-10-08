package com.tencent.wechat.mm.biz;

/* loaded from: classes2.dex */
public class f3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203159d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f203160e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f203161f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203162g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203163h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203164i = "";

    /* renamed from: m, reason: collision with root package name */
    public int f203165m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f203166n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f203167o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f203168p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f203169q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f203170r = "";

    /* renamed from: s, reason: collision with root package name */
    public int f203171s = 0;

    static {
        new f3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f3 parseFrom(byte[] bArr) {
        return (f3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) fVar;
        return oy0.f.a(this.f203159d, f3Var.f203159d) && oy0.f.a(Integer.valueOf(this.f203160e), Integer.valueOf(f3Var.f203160e)) && oy0.f.a(this.f203161f, f3Var.f203161f) && oy0.f.a(this.f203162g, f3Var.f203162g) && oy0.f.a(this.f203163h, f3Var.f203163h) && oy0.f.a(this.f203164i, f3Var.f203164i) && oy0.f.a(Integer.valueOf(this.f203165m), Integer.valueOf(f3Var.f203165m)) && oy0.f.a(Integer.valueOf(this.f203166n), Integer.valueOf(f3Var.f203166n)) && oy0.f.a(Integer.valueOf(this.f203167o), Integer.valueOf(f3Var.f203167o)) && oy0.f.a(this.f203168p, f3Var.f203168p) && oy0.f.a(this.f203169q, f3Var.f203169q) && oy0.f.a(this.f203170r, f3Var.f203170r) && oy0.f.a(Integer.valueOf(this.f203171s), Integer.valueOf(f3Var.f203171s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203159d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f203160e);
            String str2 = this.f203161f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f203162g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f203163h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f203164i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f203165m);
            aVar.e(8, this.f203166n);
            aVar.e(9, this.f203167o);
            String str6 = this.f203168p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f203169q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f203170r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f203171s);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f203159d;
            int iJ = (str9 != null ? 0 + gl5.a.j(1, str9) : 0) + gl5.a.e(2, this.f203160e);
            String str10 = this.f203161f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f203162g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f203163h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f203164i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            int iE = iJ + gl5.a.e(7, this.f203165m) + gl5.a.e(8, this.f203166n) + gl5.a.e(9, this.f203167o);
            String str14 = this.f203168p;
            if (str14 != null) {
                iE += gl5.a.j(10, str14);
            }
            String str15 = this.f203169q;
            if (str15 != null) {
                iE += gl5.a.j(11, str15);
            }
            String str16 = this.f203170r;
            if (str16 != null) {
                iE += gl5.a.j(12, str16);
            }
            return iE + gl5.a.e(13, this.f203171s);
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
                this.f203159d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203160e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203161f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203162g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203163h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203164i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203165m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203166n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203167o = aVar3.g(iIntValue);
                return 0;
            case 10:
                this.f203168p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203169q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f203170r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f203171s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
