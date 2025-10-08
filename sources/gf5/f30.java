package gf5;

/* loaded from: classes9.dex */
public class f30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239819d;

    /* renamed from: e, reason: collision with root package name */
    public String f239820e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f239821f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f239822g;

    /* renamed from: h, reason: collision with root package name */
    public String f239823h;

    /* renamed from: i, reason: collision with root package name */
    public String f239824i;

    /* renamed from: m, reason: collision with root package name */
    public int f239825m;

    /* renamed from: n, reason: collision with root package name */
    public String f239826n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f239827o = new boolean[9];

    static {
        new f30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f30 parseFrom(byte[] bArr) {
        return (f30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f30)) {
            return false;
        }
        f30 f30Var = (f30) fVar;
        return oy0.f.a(this.f239819d, f30Var.f239819d) && oy0.f.a(this.f239820e, f30Var.f239820e) && oy0.f.a(Boolean.valueOf(this.f239821f), Boolean.valueOf(f30Var.f239821f)) && oy0.f.a(Boolean.valueOf(this.f239822g), Boolean.valueOf(f30Var.f239822g)) && oy0.f.a(this.f239823h, f30Var.f239823h) && oy0.f.a(this.f239824i, f30Var.f239824i) && oy0.f.a(Integer.valueOf(this.f239825m), Integer.valueOf(f30Var.f239825m)) && oy0.f.a(this.f239826n, f30Var.f239826n);
    }

    public String getAppId() {
        return this.f239827o[1] ? this.f239819d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239827o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239819d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239820e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.a(3, this.f239821f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f239822g);
            }
            String str3 = this.f239823h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f239824i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239825m);
            }
            String str5 = this.f239826n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f239819d;
            if (str6 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f239820e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            if (zArr[3]) {
                iE += gl5.a.a(3, this.f239821f);
            }
            if (zArr[4]) {
                iE += gl5.a.a(4, this.f239822g);
            }
            String str8 = this.f239823h;
            if (str8 != null && zArr[5]) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f239824i;
            if (str9 != null && zArr[6]) {
                iE += gl5.a.j(6, str9);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239825m);
            }
            String str10 = this.f239826n;
            return (str10 == null || !zArr[8]) ? iE : iE + gl5.a.j(8, str10);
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
                this.f239819d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239820e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239821f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239822g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239823h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239824i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239825m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239826n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
