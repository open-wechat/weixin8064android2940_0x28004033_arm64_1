package gf5;

/* loaded from: classes2.dex */
public class j90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241269d;

    /* renamed from: e, reason: collision with root package name */
    public long f241270e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f241271f = new boolean[3];

    static {
        new j90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j90 parseFrom(byte[] bArr) {
        return (j90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j90)) {
            return false;
        }
        j90 j90Var = (j90) fVar;
        return oy0.f.a(this.f241269d, j90Var.f241269d) && oy0.f.a(Long.valueOf(this.f241270e), Long.valueOf(j90Var.f241270e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241271f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241269d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241270e);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241269d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            return zArr[2] ? iJ + gl5.a.h(2, this.f241270e) : iJ;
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
            this.f241269d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f241270e = aVar3.i(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
