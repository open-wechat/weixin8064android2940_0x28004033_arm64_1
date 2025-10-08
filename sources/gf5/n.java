package gf5;

/* loaded from: classes9.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f242557d;

    /* renamed from: e */
    public String f242558e;

    /* renamed from: f */
    public String f242559f;

    /* renamed from: g */
    public boolean f242560g;

    /* renamed from: h */
    public final boolean[] f242561h = new boolean[5];

    static {
        new n();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(this.f242557d, nVar.f242557d) && oy0.f.a(this.f242558e, nVar.f242558e) && oy0.f.a(this.f242559f, nVar.f242559f) && oy0.f.a(Boolean.valueOf(this.f242560g), Boolean.valueOf(nVar.f242560g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f242561h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242557d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242558e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f242559f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.a(4, this.f242560g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f242557d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f242558e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f242559f;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            return zArr[4] ? iJ + gl5.a.a(4, this.f242560g) : iJ;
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
        if (iIntValue == 1) {
            this.f242557d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242558e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242559f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f242560g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (n) super.parseFrom(bArr);
    }
}
