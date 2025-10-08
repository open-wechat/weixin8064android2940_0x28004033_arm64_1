package gf5;

/* loaded from: classes2.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f242122d;

    /* renamed from: e */
    public String f242123e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f242124f;

    /* renamed from: g */
    public final boolean[] f242125g = new boolean[4];

    static {
        new m();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(Long.valueOf(this.f242122d), Long.valueOf(mVar.f242122d)) && oy0.f.a(this.f242123e, mVar.f242123e) && oy0.f.a(this.f242124f, mVar.f242124f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242125g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f242122d);
            }
            String str = this.f242123e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f242124f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f242122d) : 0;
            String str2 = this.f242123e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242124f;
            return (gVar2 == null || !zArr[3]) ? iH : iH + gl5.a.b(3, gVar2);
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
            this.f242122d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242123e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f242124f = aVar3.d(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (m) super.parseFrom(bArr);
    }
}
