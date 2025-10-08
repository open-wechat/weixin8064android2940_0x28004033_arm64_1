package gf5;

/* loaded from: classes12.dex */
public class i6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public f6 f240891d;

    /* renamed from: e */
    public String f240892e;

    /* renamed from: f */
    public int f240893f;

    /* renamed from: g */
    public String f240894g;

    /* renamed from: h */
    public String f240895h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f240896i;

    /* renamed from: m */
    public final boolean[] f240897m = new boolean[7];

    static {
        new i6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i6)) {
            return false;
        }
        i6 i6Var = (i6) fVar;
        return oy0.f.a(this.f240891d, i6Var.f240891d) && oy0.f.a(this.f240892e, i6Var.f240892e) && oy0.f.a(Integer.valueOf(this.f240893f), Integer.valueOf(i6Var.f240893f)) && oy0.f.a(this.f240894g, i6Var.f240894g) && oy0.f.a(this.f240895h, i6Var.f240895h) && oy0.f.a(this.f240896i, i6Var.f240896i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240897m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f6 f6Var = this.f240891d;
            if (f6Var != null && zArr[1]) {
                aVar.e(1, f6Var.f239844d);
            }
            String str = this.f240892e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240893f);
            }
            String str2 = this.f240894g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f240895h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f240896i;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            f6 f6Var2 = this.f240891d;
            if (f6Var2 != null && zArr[1]) {
                iJ = 0 + gl5.a.e(1, f6Var2.f239844d);
            }
            String str4 = this.f240892e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f240893f);
            }
            String str5 = this.f240894g;
            if (str5 != null && zArr[4]) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f240895h;
            if (str6 != null && zArr[5]) {
                iJ += gl5.a.j(5, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240896i;
            return (gVar2 == null || !zArr[6]) ? iJ : iJ + gl5.a.b(6, gVar2);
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
                this.f240891d = f6.a(aVar3.g(iIntValue));
                zArr[1] = true;
                return 0;
            case 2:
                this.f240892e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240893f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240894g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240895h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240896i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i6) super.parseFrom(bArr);
    }
}
