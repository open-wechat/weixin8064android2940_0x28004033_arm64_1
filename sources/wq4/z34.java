package wq4;

/* loaded from: classes2.dex */
public class z34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415720d;

    /* renamed from: e, reason: collision with root package name */
    public String f415721e;

    /* renamed from: f, reason: collision with root package name */
    public int f415722f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z34)) {
            return false;
        }
        z34 z34Var = (z34) fVar;
        return oy0.f.a(this.f415720d, z34Var.f415720d) && oy0.f.a(this.f415721e, z34Var.f415721e) && oy0.f.a(Integer.valueOf(this.f415722f), Integer.valueOf(z34Var.f415722f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415720d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415721e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415722f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f415720d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f415721e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f415722f);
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
        z34 z34Var = (z34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z34Var.f415720d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            z34Var.f415721e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        z34Var.f415722f = aVar3.g(iIntValue);
        return 0;
    }
}
