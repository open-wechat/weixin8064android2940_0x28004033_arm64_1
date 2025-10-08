package gf5;

/* loaded from: classes9.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f240484d;

    /* renamed from: e */
    public String f240485e;

    /* renamed from: f */
    public String f240486f;

    /* renamed from: g */
    public String f240487g;

    /* renamed from: h */
    public final boolean[] f240488h = new boolean[5];

    static {
        new h0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(this.f240484d, h0Var.f240484d) && oy0.f.a(this.f240485e, h0Var.f240485e) && oy0.f.a(this.f240486f, h0Var.f240486f) && oy0.f.a(this.f240487g, h0Var.f240487g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240488h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240484d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240485e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240486f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f240487g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f240484d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f240485e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f240486f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f240487g;
            return (str8 == null || !zArr[4]) ? iJ : iJ + gl5.a.j(4, str8);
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
            this.f240484d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240485e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240486f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f240487g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (h0) super.parseFrom(bArr);
    }
}
