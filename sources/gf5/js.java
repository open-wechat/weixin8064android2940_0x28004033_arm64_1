package gf5;

/* loaded from: classes2.dex */
public class js extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f241408d;

    /* renamed from: e, reason: collision with root package name */
    public long f241409e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f241410f = new boolean[3];

    static {
        new js();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public js parseFrom(byte[] bArr) {
        return (js) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof js)) {
            return false;
        }
        js jsVar = (js) fVar;
        return oy0.f.a(Long.valueOf(this.f241408d), Long.valueOf(jsVar.f241408d)) && oy0.f.a(Long.valueOf(this.f241409e), Long.valueOf(jsVar.f241409e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new js();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241410f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f241408d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241409e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f241408d) : 0;
            return zArr[2] ? iH + gl5.a.h(2, this.f241409e) : iH;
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
            this.f241408d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f241409e = aVar3.i(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
