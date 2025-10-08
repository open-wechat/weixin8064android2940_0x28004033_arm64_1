package gf5;

/* loaded from: classes8.dex */
public class ec0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f239631d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f239632e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f239633f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f239634g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239635h = new boolean[5];

    static {
        new ec0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ec0)) {
            return false;
        }
        ec0 ec0Var = (ec0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239631d), Boolean.valueOf(ec0Var.f239631d)) && oy0.f.a(Boolean.valueOf(this.f239632e), Boolean.valueOf(ec0Var.f239632e)) && oy0.f.a(Boolean.valueOf(this.f239633f), Boolean.valueOf(ec0Var.f239633f)) && oy0.f.a(Boolean.valueOf(this.f239634g), Boolean.valueOf(ec0Var.f239634g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ec0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239635h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239631d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f239632e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f239633f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f239634g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f239631d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f239632e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f239633f);
            }
            return zArr[4] ? iA + gl5.a.a(4, this.f239634g) : iA;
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
            this.f239631d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239632e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239633f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f239634g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ec0) super.parseFrom(bArr);
    }
}
