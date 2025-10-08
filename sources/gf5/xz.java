package gf5;

/* loaded from: classes2.dex */
public class xz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246241d;

    /* renamed from: e, reason: collision with root package name */
    public String f246242e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f246243f;

    /* renamed from: g, reason: collision with root package name */
    public int f246244g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246245h = new boolean[5];

    static {
        new xz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xz parseFrom(byte[] bArr) {
        return (xz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xz)) {
            return false;
        }
        xz xzVar = (xz) fVar;
        return oy0.f.a(this.f246241d, xzVar.f246241d) && oy0.f.a(this.f246242e, xzVar.f246242e) && oy0.f.a(Boolean.valueOf(this.f246243f), Boolean.valueOf(xzVar.f246243f)) && oy0.f.a(Integer.valueOf(this.f246244g), Integer.valueOf(xzVar.f246244g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f246245h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246241d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246242e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246243f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246244g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f246241d;
            if (str3 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f246242e;
            if (str4 != null && zArr[2]) {
                iA += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f246243f);
            }
            return zArr[4] ? iA + gl5.a.e(4, this.f246244g) : iA;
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
            this.f246241d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246242e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246243f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f246244g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
