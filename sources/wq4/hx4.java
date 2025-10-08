package wq4;

/* loaded from: classes2.dex */
public class hx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f401129d;

    /* renamed from: e, reason: collision with root package name */
    public float f401130e;

    /* renamed from: f, reason: collision with root package name */
    public int f401131f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hx4)) {
            return false;
        }
        hx4 hx4Var = (hx4) fVar;
        return oy0.f.a(Float.valueOf(this.f401129d), Float.valueOf(hx4Var.f401129d)) && oy0.f.a(Float.valueOf(this.f401130e), Float.valueOf(hx4Var.f401130e)) && oy0.f.a(Integer.valueOf(this.f401131f), Integer.valueOf(hx4Var.f401131f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f401129d);
            aVar.d(2, this.f401130e);
            aVar.e(3, this.f401131f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f401129d) + 0 + gl5.a.d(2, this.f401130e) + gl5.a.e(3, this.f401131f);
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
        hx4 hx4Var = (hx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hx4Var.f401129d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hx4Var.f401130e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        hx4Var.f401131f = aVar3.g(iIntValue);
        return 0;
    }
}
