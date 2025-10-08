package gf5;

/* loaded from: classes2.dex */
public class nr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242815d;

    /* renamed from: e, reason: collision with root package name */
    public int f242816e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242817f = new boolean[3];

    static {
        new nr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nr parseFrom(byte[] bArr) {
        return (nr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nr)) {
            return false;
        }
        nr nrVar = (nr) fVar;
        return oy0.f.a(Integer.valueOf(this.f242815d), Integer.valueOf(nrVar.f242815d)) && oy0.f.a(Integer.valueOf(this.f242816e), Integer.valueOf(nrVar.f242816e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242817f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242815d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242816e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242815d) : 0;
            return zArr[2] ? iE + gl5.a.e(2, this.f242816e) : iE;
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
            this.f242815d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f242816e = aVar3.g(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
