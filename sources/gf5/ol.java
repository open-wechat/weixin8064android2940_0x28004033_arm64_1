package gf5;

/* loaded from: classes2.dex */
public class ol extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243098d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243099e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243100f = new boolean[3];

    static {
        new ol();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ol parseFrom(byte[] bArr) {
        return (ol) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ol)) {
            return false;
        }
        ol olVar = (ol) fVar;
        return oy0.f.a(Long.valueOf(this.f243098d), Long.valueOf(olVar.f243098d)) && oy0.f.a(this.f243099e, olVar.f243099e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ol();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243100f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243098d);
            }
            com.tencent.mm.protobuf.g gVar = this.f243099e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243098d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f243099e;
            return (gVar2 == null || !zArr[2]) ? iH : iH + gl5.a.b(2, gVar2);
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
            this.f243098d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f243099e = aVar3.d(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
