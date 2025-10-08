package wq4;

/* loaded from: classes4.dex */
public class i15 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401250d;

    /* renamed from: e, reason: collision with root package name */
    public long f401251e;

    /* renamed from: f, reason: collision with root package name */
    public long f401252f;

    static {
        new i15();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i15)) {
            return false;
        }
        i15 i15Var = (i15) fVar;
        return oy0.f.a(Integer.valueOf(this.f401250d), Integer.valueOf(i15Var.f401250d)) && oy0.f.a(Long.valueOf(this.f401251e), Long.valueOf(i15Var.f401251e)) && oy0.f.a(Long.valueOf(this.f401252f), Long.valueOf(i15Var.f401252f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i15();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401250d);
            aVar.h(2, this.f401251e);
            aVar.h(3, this.f401252f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f401250d) + 0 + gl5.a.h(2, this.f401251e) + gl5.a.h(3, this.f401252f);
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
            this.f401250d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f401251e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f401252f = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i15) super.parseFrom(bArr);
    }
}
