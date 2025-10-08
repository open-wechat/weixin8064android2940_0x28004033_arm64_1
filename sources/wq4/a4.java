package wq4;

/* loaded from: classes4.dex */
public class a4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f394422d;

    /* renamed from: e */
    public int f394423e;

    /* renamed from: f */
    public String f394424f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) fVar;
        return oy0.f.a(this.f394422d, a4Var.f394422d) && oy0.f.a(Integer.valueOf(this.f394423e), Integer.valueOf(a4Var.f394423e)) && oy0.f.a(this.f394424f, a4Var.f394424f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394422d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f394423e);
            String str2 = this.f394424f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f394422d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f394423e);
            String str4 = this.f394424f;
            return str4 != null ? iJ + gl5.a.j(3, str4) : iJ;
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
        a4 a4Var = (a4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a4Var.f394422d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a4Var.f394423e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        a4Var.f394424f = aVar3.k(iIntValue);
        return 0;
    }
}
