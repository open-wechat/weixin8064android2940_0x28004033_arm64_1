package gf5;

/* loaded from: classes9.dex */
public class h4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240549d;

    /* renamed from: e, reason: collision with root package name */
    public int f240550e;

    /* renamed from: f, reason: collision with root package name */
    public int f240551f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240552g = new boolean[4];

    static {
        new h4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h4 parseFrom(byte[] bArr) {
        return (h4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) fVar;
        return oy0.f.a(this.f240549d, h4Var.f240549d) && oy0.f.a(Integer.valueOf(this.f240550e), Integer.valueOf(h4Var.f240550e)) && oy0.f.a(Integer.valueOf(this.f240551f), Integer.valueOf(h4Var.f240551f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240552g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240549d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240550e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240551f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240549d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240550e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f240551f) : iE;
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
            this.f240549d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240550e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f240551f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
