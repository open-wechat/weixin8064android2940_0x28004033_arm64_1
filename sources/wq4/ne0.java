package wq4;

/* loaded from: classes10.dex */
public class ne0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f405607d;

    /* renamed from: e, reason: collision with root package name */
    public long f405608e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ne0)) {
            return false;
        }
        ne0 ne0Var = (ne0) fVar;
        return oy0.f.a(Long.valueOf(this.f405607d), Long.valueOf(ne0Var.f405607d)) && oy0.f.a(Long.valueOf(this.f405608e), Long.valueOf(ne0Var.f405608e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405607d);
            aVar.h(2, this.f405608e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f405607d) + 0 + gl5.a.h(2, this.f405608e);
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
        ne0 ne0Var = (ne0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ne0Var.f405607d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ne0Var.f405608e = aVar3.i(iIntValue);
        return 0;
    }
}
