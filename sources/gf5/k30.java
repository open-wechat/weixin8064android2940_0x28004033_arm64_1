package gf5;

/* loaded from: classes2.dex */
public class k30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241513d;

    /* renamed from: e, reason: collision with root package name */
    public String f241514e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f241515f = new boolean[3];

    static {
        new k30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k30 parseFrom(byte[] bArr) {
        return (k30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k30)) {
            return false;
        }
        k30 k30Var = (k30) fVar;
        return oy0.f.a(this.f241513d, k30Var.f241513d) && oy0.f.a(this.f241514e, k30Var.f241514e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241515f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241513d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241514e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241513d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f241514e;
            return (str4 == null || !zArr[2]) ? iJ : iJ + gl5.a.j(2, str4);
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
            this.f241513d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f241514e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
