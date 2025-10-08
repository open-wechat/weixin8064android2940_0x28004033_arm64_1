package gf5;

/* loaded from: classes10.dex */
public class m0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242126d;

    /* renamed from: e, reason: collision with root package name */
    public int f242127e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f242128f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242129g = new boolean[4];

    static {
        new m0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 parseFrom(byte[] bArr) {
        return (m0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) fVar;
        return oy0.f.a(Integer.valueOf(this.f242126d), Integer.valueOf(m0Var.f242126d)) && oy0.f.a(Integer.valueOf(this.f242127e), Integer.valueOf(m0Var.f242127e)) && oy0.f.a(Boolean.valueOf(this.f242128f), Boolean.valueOf(m0Var.f242128f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242129g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242126d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242127e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f242128f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242126d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242127e);
            }
            return zArr[3] ? iE + gl5.a.a(3, this.f242128f) : iE;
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
            this.f242126d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242127e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f242128f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
