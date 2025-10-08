package gf5;

/* loaded from: classes2.dex */
public class o30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f242899d;

    /* renamed from: e, reason: collision with root package name */
    public float f242900e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242901f = new boolean[3];

    static {
        new o30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o30 parseFrom(byte[] bArr) {
        return (o30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o30)) {
            return false;
        }
        o30 o30Var = (o30) fVar;
        return oy0.f.a(Long.valueOf(this.f242899d), Long.valueOf(o30Var.f242899d)) && oy0.f.a(Float.valueOf(this.f242900e), Float.valueOf(o30Var.f242900e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242901f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f242899d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f242900e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f242899d) : 0;
            return zArr[2] ? iH + gl5.a.d(2, this.f242900e) : iH;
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
            this.f242899d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f242900e = aVar3.f(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
