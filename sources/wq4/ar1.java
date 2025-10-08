package wq4;

/* loaded from: classes4.dex */
public class ar1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f395027d;

    /* renamed from: e */
    public String f395028e;

    /* renamed from: f */
    public String f395029f;

    /* renamed from: g */
    public String f395030g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ar1)) {
            return false;
        }
        ar1 ar1Var = (ar1) fVar;
        return oy0.f.a(Integer.valueOf(this.f395027d), Integer.valueOf(ar1Var.f395027d)) && oy0.f.a(this.f395028e, ar1Var.f395028e) && oy0.f.a(this.f395029f, ar1Var.f395029f) && oy0.f.a(this.f395030g, ar1Var.f395030g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395027d);
            String str = this.f395028e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395029f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395030g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395027d) + 0;
            String str4 = this.f395028e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f395029f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f395030g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        ar1 ar1Var = (ar1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ar1Var.f395027d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ar1Var.f395028e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ar1Var.f395029f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ar1Var.f395030g = aVar3.k(iIntValue);
        return 0;
    }
}
