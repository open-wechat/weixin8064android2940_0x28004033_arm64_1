package gf5;

/* loaded from: classes2.dex */
public class es extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f239713d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239714e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239715f = new boolean[6];

    static {
        new es();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public es parseFrom(byte[] bArr) {
        return (es) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof es)) {
            return false;
        }
        es esVar = (es) fVar;
        return oy0.f.a(Float.valueOf(this.f239713d), Float.valueOf(esVar.f239713d)) && oy0.f.a(this.f239714e, esVar.f239714e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new es();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239715f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[4]) {
                aVar.d(4, this.f239713d);
            }
            com.tencent.mm.protobuf.g gVar = this.f239714e;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[4] ? 0 + gl5.a.d(4, this.f239713d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f239714e;
            return (gVar2 == null || !zArr[5]) ? iD : iD + gl5.a.b(5, gVar2);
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
        if (iIntValue == 4) {
            this.f239713d = aVar3.f(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239714e = aVar3.d(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
