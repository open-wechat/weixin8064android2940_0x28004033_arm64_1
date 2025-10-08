package gf5;

/* loaded from: classes2.dex */
public class qa extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243636d;

    /* renamed from: e, reason: collision with root package name */
    public int f243637e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f243638f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243639g = new boolean[4];

    static {
        new qa();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qa parseFrom(byte[] bArr) {
        return (qa) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qa)) {
            return false;
        }
        qa qaVar = (qa) fVar;
        return oy0.f.a(Long.valueOf(this.f243636d), Long.valueOf(qaVar.f243636d)) && oy0.f.a(Integer.valueOf(this.f243637e), Integer.valueOf(qaVar.f243637e)) && oy0.f.a(Boolean.valueOf(this.f243638f), Boolean.valueOf(qaVar.f243638f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qa();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243639g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243636d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243637e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f243638f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243636d) : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f243637e);
            }
            return zArr[3] ? iH + gl5.a.a(3, this.f243638f) : iH;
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
            this.f243636d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243637e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243638f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
