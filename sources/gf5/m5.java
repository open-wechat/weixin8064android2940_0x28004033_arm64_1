package gf5;

/* loaded from: classes4.dex */
public class m5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242214d;

    /* renamed from: e, reason: collision with root package name */
    public String f242215e;

    /* renamed from: f, reason: collision with root package name */
    public String f242216f;

    /* renamed from: g, reason: collision with root package name */
    public String f242217g;

    /* renamed from: h, reason: collision with root package name */
    public int f242218h;

    /* renamed from: i, reason: collision with root package name */
    public String f242219i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f242220m = new boolean[7];

    static {
        new m5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m5 parseFrom(byte[] bArr) {
        return (m5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m5)) {
            return false;
        }
        m5 m5Var = (m5) fVar;
        return oy0.f.a(Integer.valueOf(this.f242214d), Integer.valueOf(m5Var.f242214d)) && oy0.f.a(this.f242215e, m5Var.f242215e) && oy0.f.a(this.f242216f, m5Var.f242216f) && oy0.f.a(this.f242217g, m5Var.f242217g) && oy0.f.a(Integer.valueOf(this.f242218h), Integer.valueOf(m5Var.f242218h)) && oy0.f.a(this.f242219i, m5Var.f242219i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242220m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242214d);
            }
            String str = this.f242215e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f242216f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f242217g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242218h);
            }
            String str4 = this.f242219i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242214d) : 0;
            String str5 = this.f242215e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f242216f;
            if (str6 != null && zArr[3]) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f242217g;
            if (str7 != null && zArr[4]) {
                iE += gl5.a.j(4, str7);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f242218h);
            }
            String str8 = this.f242219i;
            return (str8 == null || !zArr[6]) ? iE : iE + gl5.a.j(6, str8);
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
                this.f242214d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242215e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242216f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242217g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242218h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242219i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
