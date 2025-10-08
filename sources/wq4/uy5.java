package wq4;

/* loaded from: classes4.dex */
public class uy5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412097d;

    /* renamed from: e, reason: collision with root package name */
    public long f412098e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f412099f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uy5)) {
            return false;
        }
        uy5 uy5Var = (uy5) fVar;
        return oy0.f.a(this.f412097d, uy5Var.f412097d) && oy0.f.a(Long.valueOf(this.f412098e), Long.valueOf(uy5Var.f412098e)) && oy0.f.a(Boolean.valueOf(this.f412099f), Boolean.valueOf(uy5Var.f412099f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412097d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f412098e);
            aVar.a(3, this.f412099f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f412097d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f412098e) + gl5.a.a(3, this.f412099f);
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
        uy5 uy5Var = (uy5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uy5Var.f412097d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uy5Var.f412098e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        uy5Var.f412099f = aVar3.c(iIntValue);
        return 0;
    }
}
