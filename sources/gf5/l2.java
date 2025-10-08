package gf5;

/* loaded from: classes2.dex */
public class l2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public i2 f241823d;

    /* renamed from: e, reason: collision with root package name */
    public String f241824e;

    /* renamed from: f, reason: collision with root package name */
    public int f241825f;

    /* renamed from: g, reason: collision with root package name */
    public String f241826g;

    /* renamed from: h, reason: collision with root package name */
    public int f241827h;

    /* renamed from: i, reason: collision with root package name */
    public int f241828i;

    /* renamed from: m, reason: collision with root package name */
    public int f241829m;

    /* renamed from: n, reason: collision with root package name */
    public String f241830n;

    /* renamed from: o, reason: collision with root package name */
    public int f241831o;

    /* renamed from: p, reason: collision with root package name */
    public String f241832p;

    /* renamed from: q, reason: collision with root package name */
    public int f241833q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f241834r = new boolean[13];

    static {
        new l2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l2 parseFrom(byte[] bArr) {
        return (l2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) fVar;
        return oy0.f.a(this.f241823d, l2Var.f241823d) && oy0.f.a(this.f241824e, l2Var.f241824e) && oy0.f.a(Integer.valueOf(this.f241825f), Integer.valueOf(l2Var.f241825f)) && oy0.f.a(this.f241826g, l2Var.f241826g) && oy0.f.a(Integer.valueOf(this.f241827h), Integer.valueOf(l2Var.f241827h)) && oy0.f.a(Integer.valueOf(this.f241828i), Integer.valueOf(l2Var.f241828i)) && oy0.f.a(Integer.valueOf(this.f241829m), Integer.valueOf(l2Var.f241829m)) && oy0.f.a(this.f241830n, l2Var.f241830n) && oy0.f.a(Integer.valueOf(this.f241831o), Integer.valueOf(l2Var.f241831o)) && oy0.f.a(this.f241832p, l2Var.f241832p) && oy0.f.a(Integer.valueOf(this.f241833q), Integer.valueOf(l2Var.f241833q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        i2 i2Var;
        int iJ = 0;
        boolean[] zArr = this.f241834r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            i2 i2Var2 = this.f241823d;
            if (i2Var2 != null && zArr[1]) {
                aVar.e(1, i2Var2.f240860d);
            }
            String str = this.f241824e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241825f);
            }
            String str2 = this.f241826g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241827h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241828i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f241829m);
            }
            String str3 = this.f241830n;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241831o);
            }
            String str4 = this.f241832p;
            if (str4 != null && zArr[11]) {
                aVar.j(11, str4);
            }
            if (zArr[12]) {
                aVar.e(12, this.f241833q);
            }
            return 0;
        }
        if (i16 == 1) {
            i2 i2Var3 = this.f241823d;
            if (i2Var3 != null && zArr[1]) {
                iJ = 0 + gl5.a.e(1, i2Var3.f240860d);
            }
            String str5 = this.f241824e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f241825f);
            }
            String str6 = this.f241826g;
            if (str6 != null && zArr[4]) {
                iJ += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f241827h);
            }
            if (zArr[6]) {
                iJ += gl5.a.e(6, this.f241828i);
            }
            if (zArr[7]) {
                iJ += gl5.a.e(7, this.f241829m);
            }
            String str7 = this.f241830n;
            if (str7 != null && zArr[8]) {
                iJ += gl5.a.j(8, str7);
            }
            if (zArr[10]) {
                iJ += gl5.a.e(10, this.f241831o);
            }
            String str8 = this.f241832p;
            if (str8 != null && zArr[11]) {
                iJ += gl5.a.j(11, str8);
            }
            return zArr[12] ? iJ + gl5.a.e(12, this.f241833q) : iJ;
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
                int iG = aVar3.g(iIntValue);
                if (iG == 101) {
                    i2Var = i2.CDN_QUALITY_AUTO_CLIQOS;
                } else if (iG != 102) {
                    switch (iG) {
                        case 0:
                            i2Var = i2.CDN_QUALITY_HD;
                            break;
                        case 1:
                            i2Var = i2.CDN_QUALITY_SD1;
                            break;
                        case 2:
                            i2Var = i2.CDN_QUALITY_SD2;
                            break;
                        case 3:
                            i2Var = i2.CDN_QUALITY_SM;
                            break;
                        case 4:
                            i2Var = i2.CDN_QUALITY_SB;
                            break;
                        case 5:
                            i2Var = i2.CDN_QUALITY_HEVC;
                            break;
                        case 6:
                            i2Var = i2.CDN_QUALITY_UL;
                            break;
                        default:
                            i2Var = null;
                            break;
                    }
                } else {
                    i2Var = i2.CDN_QUALITY_AUTO_SVRML;
                }
                this.f241823d = i2Var;
                zArr[1] = true;
                return 0;
            case 2:
                this.f241824e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241825f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241826g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241827h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241828i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241829m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241830n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                this.f241831o = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241832p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241833q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
        }
    }
}
