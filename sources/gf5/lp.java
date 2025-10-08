package gf5;

/* loaded from: classes2.dex */
public class lp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242028d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f242029e = new boolean[2];

    static {
        new lp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lp parseFrom(byte[] bArr) {
        return (lp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof lp) && oy0.f.a(this.f242028d, ((lp) fVar).f242028d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242029e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242028d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f242028d;
            if (str2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.j(1, str2);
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
        if (iIntValue != 1) {
            return -1;
        }
        this.f242028d = aVar3.k(iIntValue);
        zArr[1] = true;
        return 0;
    }
}
