package wq4;

/* loaded from: classes9.dex */
public class ic0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f401475d;

    /* renamed from: e */
    public boolean f401476e;

    /* renamed from: f */
    public String f401477f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ic0)) {
            return false;
        }
        ic0 ic0Var = (ic0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f401475d), Boolean.valueOf(ic0Var.f401475d)) && oy0.f.a(Boolean.valueOf(this.f401476e), Boolean.valueOf(ic0Var.f401476e)) && oy0.f.a(this.f401477f, ic0Var.f401477f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f401475d);
            aVar.a(2, this.f401476e);
            String str = this.f401477f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f401475d) + 0 + gl5.a.a(2, this.f401476e);
            String str2 = this.f401477f;
            return str2 != null ? iA + gl5.a.j(3, str2) : iA;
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
        ic0 ic0Var = (ic0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ic0Var.f401475d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ic0Var.f401476e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ic0Var.f401477f = aVar3.k(iIntValue);
        return 0;
    }
}
