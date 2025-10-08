package gf5;

/* loaded from: classes7.dex */
public class d6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public f6 f239209d;

    /* renamed from: e */
    public String f239210e;

    /* renamed from: f */
    public String f239211f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f239212g;

    /* renamed from: h */
    public final boolean[] f239213h = new boolean[5];

    static {
        new d6();
    }

    public String b() {
        return this.f239213h[3] ? this.f239211f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d6)) {
            return false;
        }
        d6 d6Var = (d6) fVar;
        return oy0.f.a(this.f239209d, d6Var.f239209d) && oy0.f.a(this.f239210e, d6Var.f239210e) && oy0.f.a(this.f239211f, d6Var.f239211f) && oy0.f.a(this.f239212g, d6Var.f239212g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239213h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f6 f6Var = this.f239209d;
            if (f6Var != null && zArr[1]) {
                aVar.e(1, f6Var.f239844d);
            }
            String str = this.f239210e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f239211f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f239212g;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            f6 f6Var2 = this.f239209d;
            if (f6Var2 != null && zArr[1]) {
                iJ = 0 + gl5.a.e(1, f6Var2.f239844d);
            }
            String str3 = this.f239210e;
            if (str3 != null && zArr[2]) {
                iJ += gl5.a.j(2, str3);
            }
            String str4 = this.f239211f;
            if (str4 != null && zArr[3]) {
                iJ += gl5.a.j(3, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239212g;
            return (gVar2 == null || !zArr[4]) ? iJ : iJ + gl5.a.b(4, gVar2);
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
            this.f239209d = f6.a(aVar3.g(iIntValue));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239210e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239211f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f239212g = aVar3.d(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (d6) super.parseFrom(bArr);
    }
}
