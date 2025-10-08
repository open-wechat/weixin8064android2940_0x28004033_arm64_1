package gf5;

/* loaded from: classes2.dex */
public class yj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f246406d;

    /* renamed from: e, reason: collision with root package name */
    public float f246407e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246408f = new boolean[3];

    static {
        new yj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yj parseFrom(byte[] bArr) {
        return (yj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yj)) {
            return false;
        }
        yj yjVar = (yj) fVar;
        return oy0.f.a(Float.valueOf(this.f246406d), Float.valueOf(yjVar.f246406d)) && oy0.f.a(Float.valueOf(this.f246407e), Float.valueOf(yjVar.f246407e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246408f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f246406d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f246407e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f246406d) : 0;
            return zArr[2] ? iD + gl5.a.d(2, this.f246407e) : iD;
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
            this.f246406d = aVar3.f(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f246407e = aVar3.f(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
