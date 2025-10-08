package gf5;

/* loaded from: classes7.dex */
public class p5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243259d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243260e;

    /* renamed from: f, reason: collision with root package name */
    public int f243261f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243262g = new boolean[4];

    static {
        new p5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p5 parseFrom(byte[] bArr) {
        return (p5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p5)) {
            return false;
        }
        p5 p5Var = (p5) fVar;
        return oy0.f.a(this.f243259d, p5Var.f243259d) && oy0.f.a(this.f243260e, p5Var.f243260e) && oy0.f.a(Integer.valueOf(this.f243261f), Integer.valueOf(p5Var.f243261f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243262g;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243259d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f243260e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243261f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243259d;
            if (str2 != null && zArr[1]) {
                iB = 0 + gl5.a.j(1, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243260e;
            if (gVar2 != null && zArr[2]) {
                iB += gl5.a.b(2, gVar2);
            }
            return zArr[3] ? iB + gl5.a.e(3, this.f243261f) : iB;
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
            this.f243259d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243260e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243261f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
