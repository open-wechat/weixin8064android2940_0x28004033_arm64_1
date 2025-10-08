package gf5;

/* loaded from: classes2.dex */
public class sv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244407d;

    /* renamed from: e, reason: collision with root package name */
    public int f244408e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244409f = new boolean[3];

    static {
        new sv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sv parseFrom(byte[] bArr) {
        return (sv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sv)) {
            return false;
        }
        sv svVar = (sv) fVar;
        return oy0.f.a(Long.valueOf(this.f244407d), Long.valueOf(svVar.f244407d)) && oy0.f.a(Integer.valueOf(this.f244408e), Integer.valueOf(svVar.f244408e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244409f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244407d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244408e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244407d) : 0;
            return zArr[2] ? iH + gl5.a.e(2, this.f244408e) : iH;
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
            this.f244407d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f244408e = aVar3.g(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
