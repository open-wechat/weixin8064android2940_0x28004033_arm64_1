package gf5;

/* loaded from: classes2.dex */
public class ep extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f239704d;

    /* renamed from: e, reason: collision with root package name */
    public String f239705e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239706f = new boolean[3];

    static {
        new ep();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ep parseFrom(byte[] bArr) {
        return (ep) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ep)) {
            return false;
        }
        ep epVar = (ep) fVar;
        return oy0.f.a(Long.valueOf(this.f239704d), Long.valueOf(epVar.f239704d)) && oy0.f.a(this.f239705e, epVar.f239705e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ep();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239706f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239704d);
            }
            String str = this.f239705e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239704d) : 0;
            String str2 = this.f239705e;
            return (str2 == null || !zArr[2]) ? iH : iH + gl5.a.j(2, str2);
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
            this.f239704d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f239705e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
