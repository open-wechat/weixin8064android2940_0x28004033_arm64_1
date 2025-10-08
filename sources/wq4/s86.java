package wq4;

/* loaded from: classes4.dex */
public class s86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f409701d;

    /* renamed from: e, reason: collision with root package name */
    public long f409702e;

    /* renamed from: f, reason: collision with root package name */
    public int f409703f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s86)) {
            return false;
        }
        s86 s86Var = (s86) fVar;
        return oy0.f.a(Long.valueOf(this.f409701d), Long.valueOf(s86Var.f409701d)) && oy0.f.a(Long.valueOf(this.f409702e), Long.valueOf(s86Var.f409702e)) && oy0.f.a(Integer.valueOf(this.f409703f), Integer.valueOf(s86Var.f409703f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f409701d);
            aVar.h(2, this.f409702e);
            aVar.e(3, this.f409703f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f409701d) + 0 + gl5.a.h(2, this.f409702e) + gl5.a.e(3, this.f409703f);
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
        s86 s86Var = (s86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s86Var.f409701d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s86Var.f409702e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        s86Var.f409703f = aVar3.g(iIntValue);
        return 0;
    }
}
