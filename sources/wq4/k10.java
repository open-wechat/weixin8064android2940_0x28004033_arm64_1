package wq4;

/* loaded from: classes8.dex */
public class k10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402799d;

    /* renamed from: e, reason: collision with root package name */
    public double f402800e;

    /* renamed from: f, reason: collision with root package name */
    public double f402801f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k10)) {
            return false;
        }
        k10 k10Var = (k10) fVar;
        return oy0.f.a(this.f402799d, k10Var.f402799d) && oy0.f.a(Double.valueOf(this.f402800e), Double.valueOf(k10Var.f402800e)) && oy0.f.a(Double.valueOf(this.f402801f), Double.valueOf(k10Var.f402801f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402799d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.c(2, this.f402800e);
            aVar.c(3, this.f402801f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f402799d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.c(2, this.f402800e) + gl5.a.c(3, this.f402801f);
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
        k10 k10Var = (k10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k10Var.f402799d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            k10Var.f402800e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        k10Var.f402801f = aVar3.e(iIntValue);
        return 0;
    }
}
