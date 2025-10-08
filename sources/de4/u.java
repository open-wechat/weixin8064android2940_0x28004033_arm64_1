package de4;

/* loaded from: classes8.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public static final u f210767g = new u();

    /* renamed from: d */
    public long f210768d;

    /* renamed from: e */
    public long f210769e;

    /* renamed from: f */
    public final boolean[] f210770f = new boolean[3];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(Long.valueOf(this.f210768d), Long.valueOf(uVar.f210768d)) && oy0.f.a(Long.valueOf(this.f210769e), Long.valueOf(uVar.f210769e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f210770f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f210768d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f210769e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f210768d) : 0;
            return zArr[2] ? iH + gl5.a.h(2, this.f210769e) : iH;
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
            this.f210768d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f210769e = aVar3.i(iIntValue);
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (u) super.parseFrom(bArr);
    }
}
