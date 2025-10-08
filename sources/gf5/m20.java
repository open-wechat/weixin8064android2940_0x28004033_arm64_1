package gf5;

/* loaded from: classes7.dex */
public class m20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242165d;

    /* renamed from: e, reason: collision with root package name */
    public int f242166e;

    /* renamed from: f, reason: collision with root package name */
    public int f242167f;

    /* renamed from: g, reason: collision with root package name */
    public String f242168g;

    /* renamed from: h, reason: collision with root package name */
    public String f242169h;

    /* renamed from: i, reason: collision with root package name */
    public String f242170i;

    /* renamed from: m, reason: collision with root package name */
    public int f242171m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f242172n;

    /* renamed from: o, reason: collision with root package name */
    public int f242173o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f242174p = new boolean[10];

    static {
        new m20();
    }

    public String b() {
        return this.f242174p[1] ? this.f242165d : "";
    }

    public String c() {
        return this.f242174p[5] ? this.f242169h : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m20)) {
            return false;
        }
        m20 m20Var = (m20) fVar;
        return oy0.f.a(this.f242165d, m20Var.f242165d) && oy0.f.a(Integer.valueOf(this.f242166e), Integer.valueOf(m20Var.f242166e)) && oy0.f.a(Integer.valueOf(this.f242167f), Integer.valueOf(m20Var.f242167f)) && oy0.f.a(this.f242168g, m20Var.f242168g) && oy0.f.a(this.f242169h, m20Var.f242169h) && oy0.f.a(this.f242170i, m20Var.f242170i) && oy0.f.a(Integer.valueOf(this.f242171m), Integer.valueOf(m20Var.f242171m)) && oy0.f.a(this.f242172n, m20Var.f242172n) && oy0.f.a(Integer.valueOf(this.f242173o), Integer.valueOf(m20Var.f242173o));
    }

    public String d() {
        return this.f242174p[4] ? this.f242168g : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public m20 parseFrom(byte[] bArr) {
        return (m20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        boolean[] zArr = this.f242174p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242165d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242166e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242167f);
            }
            String str2 = this.f242168g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f242169h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f242170i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.e(7, this.f242171m);
            }
            com.tencent.mm.protobuf.g gVar = this.f242172n;
            if (gVar != null && zArr[8]) {
                aVar.b(8, gVar);
            }
            if (zArr[9]) {
                aVar.e(9, this.f242173o);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f242165d;
            if (str5 != null && zArr[1]) {
                iB = 0 + gl5.a.j(1, str5);
            }
            if (zArr[2]) {
                iB += gl5.a.e(2, this.f242166e);
            }
            if (zArr[3]) {
                iB += gl5.a.e(3, this.f242167f);
            }
            String str6 = this.f242168g;
            if (str6 != null && zArr[4]) {
                iB += gl5.a.j(4, str6);
            }
            String str7 = this.f242169h;
            if (str7 != null && zArr[5]) {
                iB += gl5.a.j(5, str7);
            }
            String str8 = this.f242170i;
            if (str8 != null && zArr[6]) {
                iB += gl5.a.j(6, str8);
            }
            if (zArr[7]) {
                iB += gl5.a.e(7, this.f242171m);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242172n;
            if (gVar2 != null && zArr[8]) {
                iB += gl5.a.b(8, gVar2);
            }
            return zArr[9] ? iB + gl5.a.e(9, this.f242173o) : iB;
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
                this.f242165d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242166e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242167f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242168g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242169h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242170i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242171m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242172n = aVar3.d(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242173o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
