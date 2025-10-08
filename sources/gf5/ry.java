package gf5;

/* loaded from: classes2.dex */
public class ry extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f244109d;

    /* renamed from: e, reason: collision with root package name */
    public int f244110e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244111f = new boolean[3];

    static {
        new ry();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ry parseFrom(byte[] bArr) {
        return (ry) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ry)) {
            return false;
        }
        ry ryVar = (ry) fVar;
        return oy0.f.a(Boolean.valueOf(this.f244109d), Boolean.valueOf(ryVar.f244109d)) && oy0.f.a(Integer.valueOf(this.f244110e), Integer.valueOf(ryVar.f244110e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ry();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244111f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f244109d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244110e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f244109d) : 0;
            return zArr[2] ? iA + gl5.a.e(2, this.f244110e) : iA;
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
            this.f244109d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f244110e = aVar3.g(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
