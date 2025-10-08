package gf5;

/* loaded from: classes2.dex */
public class gi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f240359d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f240360e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f240361f = new boolean[3];

    static {
        new gi();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gi parseFrom(byte[] bArr) {
        return (gi) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gi)) {
            return false;
        }
        gi giVar = (gi) fVar;
        return oy0.f.a(Long.valueOf(this.f240359d), Long.valueOf(giVar.f240359d)) && oy0.f.a(Boolean.valueOf(this.f240360e), Boolean.valueOf(giVar.f240360e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gi();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240361f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240359d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f240360e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f240359d) : 0;
            return zArr[2] ? iH + gl5.a.a(2, this.f240360e) : iH;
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
            this.f240359d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f240360e = aVar3.c(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
