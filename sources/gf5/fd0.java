package gf5;

/* loaded from: classes2.dex */
public class fd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239951d;

    /* renamed from: e, reason: collision with root package name */
    public long f239952e;

    /* renamed from: f, reason: collision with root package name */
    public String f239953f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239954g = new boolean[4];

    static {
        new fd0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fd0 parseFrom(byte[] bArr) {
        return (fd0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fd0)) {
            return false;
        }
        fd0 fd0Var = (fd0) fVar;
        return oy0.f.a(this.f239951d, fd0Var.f239951d) && oy0.f.a(Long.valueOf(this.f239952e), Long.valueOf(fd0Var.f239952e)) && oy0.f.a(this.f239953f, fd0Var.f239953f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fd0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239954g;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239951d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f239952e);
            }
            String str2 = this.f239953f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f239951d;
            if (str3 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f239952e);
            }
            String str4 = this.f239953f;
            return (str4 == null || !zArr[3]) ? iH : iH + gl5.a.j(3, str4);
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
            this.f239951d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239952e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239953f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
