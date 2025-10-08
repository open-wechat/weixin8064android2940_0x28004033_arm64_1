package wq4;

/* loaded from: classes10.dex */
public class q96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408147d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f408148e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f408149f = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q96)) {
            return false;
        }
        q96 q96Var = (q96) fVar;
        return oy0.f.a(this.f408147d, q96Var.f408147d) && oy0.f.a(Integer.valueOf(this.f408148e), Integer.valueOf(q96Var.f408148e)) && oy0.f.a(Long.valueOf(this.f408149f), Long.valueOf(q96Var.f408149f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408147d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f408148e);
            aVar.h(3, this.f408149f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f408147d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f408148e) + gl5.a.h(3, this.f408149f);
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
        q96 q96Var = (q96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            q96Var.f408147d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            q96Var.f408148e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        q96Var.f408149f = aVar3.i(iIntValue);
        return 0;
    }
}
