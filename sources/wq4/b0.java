package wq4;

/* loaded from: classes2.dex */
public class b0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395195d;

    /* renamed from: e, reason: collision with root package name */
    public long f395196e;

    /* renamed from: f, reason: collision with root package name */
    public int f395197f;

    /* renamed from: g, reason: collision with root package name */
    public int f395198g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) fVar;
        return oy0.f.a(this.f395195d, b0Var.f395195d) && oy0.f.a(Long.valueOf(this.f395196e), Long.valueOf(b0Var.f395196e)) && oy0.f.a(Integer.valueOf(this.f395197f), Integer.valueOf(b0Var.f395197f)) && oy0.f.a(Integer.valueOf(this.f395198g), Integer.valueOf(b0Var.f395198g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395195d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f395196e);
            aVar.e(3, this.f395197f);
            aVar.e(4, this.f395198g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f395195d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f395196e) + gl5.a.e(3, this.f395197f) + gl5.a.e(4, this.f395198g);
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
        b0 b0Var = (b0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b0Var.f395195d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            b0Var.f395196e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            b0Var.f395197f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        b0Var.f395198g = aVar3.g(iIntValue);
        return 0;
    }
}
