package gf5;

/* loaded from: classes8.dex */
public class k40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f241522d;

    /* renamed from: e, reason: collision with root package name */
    public String f241523e;

    /* renamed from: f, reason: collision with root package name */
    public String f241524f;

    /* renamed from: g, reason: collision with root package name */
    public String f241525g;

    /* renamed from: h, reason: collision with root package name */
    public String f241526h;

    /* renamed from: i, reason: collision with root package name */
    public String f241527i;

    /* renamed from: m, reason: collision with root package name */
    public String f241528m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f241529n = new boolean[8];

    static {
        new k40();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k40 parseFrom(byte[] bArr) {
        return (k40) super.parseFrom(bArr);
    }

    public k40 c(long j16) {
        this.f241522d = j16;
        this.f241529n[1] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k40)) {
            return false;
        }
        k40 k40Var = (k40) fVar;
        return oy0.f.a(Long.valueOf(this.f241522d), Long.valueOf(k40Var.f241522d)) && oy0.f.a(this.f241523e, k40Var.f241523e) && oy0.f.a(this.f241524f, k40Var.f241524f) && oy0.f.a(this.f241525g, k40Var.f241525g) && oy0.f.a(this.f241526h, k40Var.f241526h) && oy0.f.a(this.f241527i, k40Var.f241527i) && oy0.f.a(this.f241528m, k40Var.f241528m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241529n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f241522d);
            }
            String str = this.f241523e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f241524f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f241525g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f241526h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f241527i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            String str6 = this.f241528m;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f241522d) : 0;
            String str7 = this.f241523e;
            if (str7 != null && zArr[2]) {
                iH += gl5.a.j(2, str7);
            }
            String str8 = this.f241524f;
            if (str8 != null && zArr[3]) {
                iH += gl5.a.j(3, str8);
            }
            String str9 = this.f241525g;
            if (str9 != null && zArr[4]) {
                iH += gl5.a.j(4, str9);
            }
            String str10 = this.f241526h;
            if (str10 != null && zArr[5]) {
                iH += gl5.a.j(5, str10);
            }
            String str11 = this.f241527i;
            if (str11 != null && zArr[6]) {
                iH += gl5.a.j(6, str11);
            }
            String str12 = this.f241528m;
            return (str12 == null || !zArr[7]) ? iH : iH + gl5.a.j(7, str12);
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
                this.f241522d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241523e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241524f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241525g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241526h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241527i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241528m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
