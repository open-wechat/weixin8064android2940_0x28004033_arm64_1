package gf5;

/* loaded from: classes7.dex */
public class ks extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241737d;

    /* renamed from: e, reason: collision with root package name */
    public long f241738e;

    /* renamed from: f, reason: collision with root package name */
    public long f241739f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241740g = new boolean[4];

    static {
        new ks();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ks parseFrom(byte[] bArr) {
        return (ks) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ks)) {
            return false;
        }
        ks ksVar = (ks) fVar;
        return oy0.f.a(this.f241737d, ksVar.f241737d) && oy0.f.a(Long.valueOf(this.f241738e), Long.valueOf(ksVar.f241738e)) && oy0.f.a(Long.valueOf(this.f241739f), Long.valueOf(ksVar.f241739f));
    }

    public String getText() {
        return this.f241740g[1] ? this.f241737d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ks();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241740g;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241737d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241738e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f241739f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241737d;
            if (str2 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f241738e);
            }
            return zArr[3] ? iH + gl5.a.h(3, this.f241739f) : iH;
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
            this.f241737d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241738e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241739f = aVar3.i(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
