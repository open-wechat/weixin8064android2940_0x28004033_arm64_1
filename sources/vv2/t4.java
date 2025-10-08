package vv2;

/* loaded from: classes4.dex */
public class t4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f386788d;

    /* renamed from: e, reason: collision with root package name */
    public int f386789e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t4)) {
            return false;
        }
        t4 t4Var = (t4) fVar;
        return oy0.f.a(Float.valueOf(this.f386788d), Float.valueOf(t4Var.f386788d)) && oy0.f.a(Integer.valueOf(this.f386789e), Integer.valueOf(t4Var.f386789e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f386788d);
            aVar.e(2, this.f386789e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f386788d) + 0 + gl5.a.e(2, this.f386789e);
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
        t4 t4Var = (t4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t4Var.f386788d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        t4Var.f386789e = aVar3.g(iIntValue);
        return 0;
    }
}
