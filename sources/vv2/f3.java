package vv2;

/* loaded from: classes9.dex */
public class f3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386389d;

    /* renamed from: e, reason: collision with root package name */
    public int f386390e;

    /* renamed from: f, reason: collision with root package name */
    public float f386391f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) fVar;
        return oy0.f.a(Integer.valueOf(this.f386389d), Integer.valueOf(f3Var.f386389d)) && oy0.f.a(Integer.valueOf(this.f386390e), Integer.valueOf(f3Var.f386390e)) && oy0.f.a(Float.valueOf(this.f386391f), Float.valueOf(f3Var.f386391f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386389d);
            aVar.e(2, this.f386390e);
            aVar.d(3, this.f386391f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f386389d) + 0 + gl5.a.e(2, this.f386390e) + gl5.a.d(3, this.f386391f);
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
        f3 f3Var = (f3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f3Var.f386389d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            f3Var.f386390e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        f3Var.f386391f = aVar3.f(iIntValue);
        return 0;
    }
}
