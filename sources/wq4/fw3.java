package wq4;

/* loaded from: classes10.dex */
public class fw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399448d;

    /* renamed from: e, reason: collision with root package name */
    public String f399449e;

    /* renamed from: f, reason: collision with root package name */
    public int f399450f;

    static {
        new fw3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fw3 parseFrom(byte[] bArr) {
        return (fw3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fw3)) {
            return false;
        }
        fw3 fw3Var = (fw3) fVar;
        return oy0.f.a(this.f399448d, fw3Var.f399448d) && oy0.f.a(this.f399449e, fw3Var.f399449e) && oy0.f.a(Integer.valueOf(this.f399450f), Integer.valueOf(fw3Var.f399450f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fw3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399448d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399449e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f399450f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f399448d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f399449e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f399450f);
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
            this.f399448d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f399449e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f399450f = aVar3.g(iIntValue);
        return 0;
    }
}
