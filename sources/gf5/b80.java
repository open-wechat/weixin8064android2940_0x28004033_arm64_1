package gf5;

/* loaded from: classes9.dex */
public class b80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f238518d;

    /* renamed from: e */
    public String f238519e;

    /* renamed from: f */
    public String f238520f;

    /* renamed from: g */
    public final boolean[] f238521g = new boolean[4];

    static {
        new b80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public b80 parseFrom(byte[] bArr) {
        return (b80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b80)) {
            return false;
        }
        b80 b80Var = (b80) fVar;
        return oy0.f.a(this.f238518d, b80Var.f238518d) && oy0.f.a(this.f238519e, b80Var.f238519e) && oy0.f.a(this.f238520f, b80Var.f238520f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238521g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238518d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238519e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238520f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f238518d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f238519e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f238520f;
            return (str6 == null || !zArr[3]) ? iJ : iJ + gl5.a.j(3, str6);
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
            this.f238518d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238519e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f238520f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
