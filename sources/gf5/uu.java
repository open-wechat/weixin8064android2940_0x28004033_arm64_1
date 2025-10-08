package gf5;

/* loaded from: classes9.dex */
public class uu extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f245124d;

    /* renamed from: e */
    public qu f245125e;

    /* renamed from: f */
    public String f245126f;

    /* renamed from: g */
    public int f245127g;

    /* renamed from: h */
    public final boolean[] f245128h = new boolean[5];

    static {
        new uu();
    }

    public String b() {
        return this.f245128h[3] ? this.f245126f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uu)) {
            return false;
        }
        uu uuVar = (uu) fVar;
        return oy0.f.a(this.f245124d, uuVar.f245124d) && oy0.f.a(this.f245125e, uuVar.f245125e) && oy0.f.a(this.f245126f, uuVar.f245126f) && oy0.f.a(Integer.valueOf(this.f245127g), Integer.valueOf(uuVar.f245127g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f245128h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245124d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            qu quVar = this.f245125e;
            if (quVar != null && zArr[2]) {
                aVar.e(2, quVar.f243806d);
            }
            String str2 = this.f245126f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245127g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245124d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            qu quVar2 = this.f245125e;
            if (quVar2 != null && zArr[2]) {
                iJ += gl5.a.e(2, quVar2.f243806d);
            }
            String str4 = this.f245126f;
            if (str4 != null && zArr[3]) {
                iJ += gl5.a.j(3, str4);
            }
            return zArr[4] ? iJ + gl5.a.e(4, this.f245127g) : iJ;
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
            this.f245124d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245125e = qu.a(aVar3.g(iIntValue));
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245126f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f245127g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (uu) super.parseFrom(bArr);
    }
}
