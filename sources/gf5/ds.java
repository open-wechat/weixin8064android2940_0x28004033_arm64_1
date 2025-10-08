package gf5;

/* loaded from: classes2.dex */
public class ds extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f239392d;

    /* renamed from: e, reason: collision with root package name */
    public long f239393e;

    /* renamed from: f, reason: collision with root package name */
    public String f239394f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239395g = new boolean[4];

    static {
        new ds();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ds parseFrom(byte[] bArr) {
        return (ds) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ds)) {
            return false;
        }
        ds dsVar = (ds) fVar;
        return oy0.f.a(Long.valueOf(this.f239392d), Long.valueOf(dsVar.f239392d)) && oy0.f.a(Long.valueOf(this.f239393e), Long.valueOf(dsVar.f239393e)) && oy0.f.a(this.f239394f, dsVar.f239394f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ds();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239395g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239392d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f239393e);
            }
            String str = this.f239394f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239392d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f239393e);
            }
            String str2 = this.f239394f;
            return (str2 == null || !zArr[3]) ? iH : iH + gl5.a.j(3, str2);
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
            this.f239392d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239393e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239394f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
