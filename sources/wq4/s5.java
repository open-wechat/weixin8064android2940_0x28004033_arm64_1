package wq4;

/* loaded from: classes8.dex */
public class s5 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final s5 f409610g = new s5();

    /* renamed from: d, reason: collision with root package name */
    public int f409611d;

    /* renamed from: e, reason: collision with root package name */
    public long f409612e;

    /* renamed from: f, reason: collision with root package name */
    public long f409613f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s5)) {
            return false;
        }
        s5 s5Var = (s5) fVar;
        return oy0.f.a(Integer.valueOf(this.f409611d), Integer.valueOf(s5Var.f409611d)) && oy0.f.a(Long.valueOf(this.f409612e), Long.valueOf(s5Var.f409612e)) && oy0.f.a(Long.valueOf(this.f409613f), Long.valueOf(s5Var.f409613f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409611d);
            aVar.h(2, this.f409612e);
            aVar.h(3, this.f409613f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f409611d) + 0 + gl5.a.h(2, this.f409612e) + gl5.a.h(3, this.f409613f);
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
            this.f409611d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f409612e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f409613f = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (s5) super.parseFrom(bArr);
    }
}
