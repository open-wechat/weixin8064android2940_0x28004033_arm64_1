package wq4;

/* loaded from: classes8.dex */
public class l17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f403665d;

    /* renamed from: e */
    public long f403666e;

    /* renamed from: f */
    public int f403667f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l17)) {
            return false;
        }
        l17 l17Var = (l17) fVar;
        return oy0.f.a(Integer.valueOf(this.f403665d), Integer.valueOf(l17Var.f403665d)) && oy0.f.a(Long.valueOf(this.f403666e), Long.valueOf(l17Var.f403666e)) && oy0.f.a(Integer.valueOf(this.f403667f), Integer.valueOf(l17Var.f403667f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403665d);
            aVar.h(2, this.f403666e);
            aVar.e(3, this.f403667f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f403665d) + 0 + gl5.a.h(2, this.f403666e) + gl5.a.e(3, this.f403667f);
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
        l17 l17Var = (l17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l17Var.f403665d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l17Var.f403666e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        l17Var.f403667f = aVar3.g(iIntValue);
        return 0;
    }
}
