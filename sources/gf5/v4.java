package gf5;

/* loaded from: classes7.dex */
public class v4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245236d;

    /* renamed from: e, reason: collision with root package name */
    public int f245237e;

    /* renamed from: f, reason: collision with root package name */
    public int f245238f;

    /* renamed from: g, reason: collision with root package name */
    public int f245239g;

    /* renamed from: h, reason: collision with root package name */
    public String f245240h;

    /* renamed from: i, reason: collision with root package name */
    public int f245241i;

    /* renamed from: m, reason: collision with root package name */
    public String f245242m;

    /* renamed from: n, reason: collision with root package name */
    public String f245243n;

    /* renamed from: o, reason: collision with root package name */
    public String f245244o;

    /* renamed from: p, reason: collision with root package name */
    public String f245245p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f245246q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f245247r = new boolean[12];

    static {
        new v4();
    }

    public String b() {
        return this.f245247r[7] ? this.f245242m : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public v4 parseFrom(byte[] bArr) {
        return (v4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v4)) {
            return false;
        }
        v4 v4Var = (v4) fVar;
        return oy0.f.a(this.f245236d, v4Var.f245236d) && oy0.f.a(Integer.valueOf(this.f245237e), Integer.valueOf(v4Var.f245237e)) && oy0.f.a(Integer.valueOf(this.f245238f), Integer.valueOf(v4Var.f245238f)) && oy0.f.a(Integer.valueOf(this.f245239g), Integer.valueOf(v4Var.f245239g)) && oy0.f.a(this.f245240h, v4Var.f245240h) && oy0.f.a(Integer.valueOf(this.f245241i), Integer.valueOf(v4Var.f245241i)) && oy0.f.a(this.f245242m, v4Var.f245242m) && oy0.f.a(this.f245243n, v4Var.f245243n) && oy0.f.a(this.f245244o, v4Var.f245244o) && oy0.f.a(this.f245245p, v4Var.f245245p) && oy0.f.a(Boolean.valueOf(this.f245246q), Boolean.valueOf(v4Var.f245246q));
    }

    public String getMsgId() {
        return this.f245247r[1] ? this.f245236d : "";
    }

    public String getUrl() {
        return this.f245247r[5] ? this.f245240h : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f245247r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245236d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245237e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245238f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245239g);
            }
            String str2 = this.f245240h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245241i);
            }
            String str3 = this.f245242m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f245243n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            String str5 = this.f245244o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            String str6 = this.f245245p;
            if (str6 != null && zArr[10]) {
                aVar.j(10, str6);
            }
            if (zArr[11]) {
                aVar.a(11, this.f245246q);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f245236d;
            if (str7 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str7);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f245237e);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f245238f);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f245239g);
            }
            String str8 = this.f245240h;
            if (str8 != null && zArr[5]) {
                iJ += gl5.a.j(5, str8);
            }
            if (zArr[6]) {
                iJ += gl5.a.e(6, this.f245241i);
            }
            String str9 = this.f245242m;
            if (str9 != null && zArr[7]) {
                iJ += gl5.a.j(7, str9);
            }
            String str10 = this.f245243n;
            if (str10 != null && zArr[8]) {
                iJ += gl5.a.j(8, str10);
            }
            String str11 = this.f245244o;
            if (str11 != null && zArr[9]) {
                iJ += gl5.a.j(9, str11);
            }
            String str12 = this.f245245p;
            if (str12 != null && zArr[10]) {
                iJ += gl5.a.j(10, str12);
            }
            return zArr[11] ? iJ + gl5.a.a(11, this.f245246q) : iJ;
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
                this.f245236d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245237e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245238f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245239g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245240h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245241i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245242m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245243n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245244o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245245p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245246q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
