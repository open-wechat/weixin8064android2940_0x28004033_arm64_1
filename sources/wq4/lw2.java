package wq4;

/* loaded from: classes8.dex */
public class lw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404475d;

    /* renamed from: e, reason: collision with root package name */
    public String f404476e;

    /* renamed from: f, reason: collision with root package name */
    public String f404477f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lw2)) {
            return false;
        }
        lw2 lw2Var = (lw2) fVar;
        return oy0.f.a(Integer.valueOf(this.f404475d), Integer.valueOf(lw2Var.f404475d)) && oy0.f.a(this.f404476e, lw2Var.f404476e) && oy0.f.a(this.f404477f, lw2Var.f404477f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404475d);
            String str = this.f404476e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404477f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404475d) + 0;
            String str3 = this.f404476e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f404477f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
        lw2 lw2Var = (lw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lw2Var.f404475d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lw2Var.f404476e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        lw2Var.f404477f = aVar3.k(iIntValue);
        return 0;
    }
}
