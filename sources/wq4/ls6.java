package wq4;

/* loaded from: classes2.dex */
public class ls6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f404381d;

    /* renamed from: e */
    public String f404382e;

    /* renamed from: f */
    public int f404383f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ls6)) {
            return false;
        }
        ls6 ls6Var = (ls6) fVar;
        return oy0.f.a(this.f404381d, ls6Var.f404381d) && oy0.f.a(this.f404382e, ls6Var.f404382e) && oy0.f.a(Integer.valueOf(this.f404383f), Integer.valueOf(ls6Var.f404383f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404381d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404382e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f404383f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f404381d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f404382e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f404383f);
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
        ls6 ls6Var = (ls6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ls6Var.f404381d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ls6Var.f404382e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ls6Var.f404383f = aVar3.g(iIntValue);
        return 0;
    }
}
