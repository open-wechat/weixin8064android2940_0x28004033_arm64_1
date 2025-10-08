package gf5;

/* loaded from: classes2.dex */
public class g20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240199d;

    /* renamed from: e, reason: collision with root package name */
    public float f240200e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240201f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240202g = new boolean[4];

    static {
        new g20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g20 parseFrom(byte[] bArr) {
        return (g20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g20)) {
            return false;
        }
        g20 g20Var = (g20) fVar;
        return oy0.f.a(Integer.valueOf(this.f240199d), Integer.valueOf(g20Var.f240199d)) && oy0.f.a(Float.valueOf(this.f240200e), Float.valueOf(g20Var.f240200e)) && oy0.f.a(this.f240201f, g20Var.f240201f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240202g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240199d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f240200e);
            }
            com.tencent.mm.protobuf.g gVar = this.f240201f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240199d) : 0;
            if (zArr[2]) {
                iE += gl5.a.d(2, this.f240200e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240201f;
            return (gVar2 == null || !zArr[3]) ? iE : iE + gl5.a.b(3, gVar2);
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
            this.f240199d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240200e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f240201f = aVar3.d(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
