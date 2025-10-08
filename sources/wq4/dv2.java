package wq4;

/* loaded from: classes4.dex */
public class dv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f397673d;

    /* renamed from: e */
    public String f397674e;

    /* renamed from: f */
    public int f397675f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dv2)) {
            return false;
        }
        dv2 dv2Var = (dv2) fVar;
        return oy0.f.a(Integer.valueOf(this.f397673d), Integer.valueOf(dv2Var.f397673d)) && oy0.f.a(this.f397674e, dv2Var.f397674e) && oy0.f.a(Integer.valueOf(this.f397675f), Integer.valueOf(dv2Var.f397675f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397673d);
            String str = this.f397674e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f397675f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397673d) + 0;
            String str2 = this.f397674e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f397675f);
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
        dv2 dv2Var = (dv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dv2Var.f397673d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dv2Var.f397674e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        dv2Var.f397675f = aVar3.g(iIntValue);
        return 0;
    }
}
