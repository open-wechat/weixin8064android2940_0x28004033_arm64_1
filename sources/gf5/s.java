package gf5;

/* loaded from: classes2.dex */
public class s extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final s f244117g = new s();

    /* renamed from: d, reason: collision with root package name */
    public String f244118d;

    /* renamed from: e, reason: collision with root package name */
    public int f244119e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244120f = new boolean[3];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s)) {
            return false;
        }
        s sVar = (s) fVar;
        return oy0.f.a(this.f244118d, sVar.f244118d) && oy0.f.a(Integer.valueOf(this.f244119e), Integer.valueOf(sVar.f244119e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244120f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244118d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244119e);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244118d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            return zArr[2] ? iJ + gl5.a.e(2, this.f244119e) : iJ;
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
            this.f244118d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f244119e = aVar3.g(iIntValue);
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (s) super.parseFrom(bArr);
    }
}
