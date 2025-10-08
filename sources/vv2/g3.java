package vv2;

/* loaded from: classes4.dex */
public class g3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386416d;

    /* renamed from: e, reason: collision with root package name */
    public double f386417e;

    /* renamed from: f, reason: collision with root package name */
    public int f386418f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) fVar;
        return oy0.f.a(Integer.valueOf(this.f386416d), Integer.valueOf(g3Var.f386416d)) && oy0.f.a(Double.valueOf(this.f386417e), Double.valueOf(g3Var.f386417e)) && oy0.f.a(Integer.valueOf(this.f386418f), Integer.valueOf(g3Var.f386418f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386416d);
            aVar.c(2, this.f386417e);
            aVar.e(3, this.f386418f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f386416d) + 0 + gl5.a.c(2, this.f386417e) + gl5.a.e(3, this.f386418f);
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
        g3 g3Var = (g3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g3Var.f386416d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            g3Var.f386417e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        g3Var.f386418f = aVar3.g(iIntValue);
        return 0;
    }
}
