package wq4;

/* loaded from: classes10.dex */
public class za5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f415896d;

    /* renamed from: e */
    public String f415897e;

    /* renamed from: f */
    public String f415898f;

    /* renamed from: g */
    public int f415899g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof za5)) {
            return false;
        }
        za5 za5Var = (za5) fVar;
        return oy0.f.a(Integer.valueOf(this.f415896d), Integer.valueOf(za5Var.f415896d)) && oy0.f.a(this.f415897e, za5Var.f415897e) && oy0.f.a(this.f415898f, za5Var.f415898f) && oy0.f.a(Integer.valueOf(this.f415899g), Integer.valueOf(za5Var.f415899g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415896d);
            String str = this.f415897e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415898f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f415899g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415896d) + 0;
            String str3 = this.f415897e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f415898f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.e(4, this.f415899g);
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
        za5 za5Var = (za5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            za5Var.f415896d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            za5Var.f415897e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            za5Var.f415898f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        za5Var.f415899g = aVar3.g(iIntValue);
        return 0;
    }
}
