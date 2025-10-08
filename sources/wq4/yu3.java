package wq4;

/* loaded from: classes2.dex */
public class yu3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f415538d;

    /* renamed from: e */
    public int f415539e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yu3)) {
            return false;
        }
        yu3 yu3Var = (yu3) fVar;
        return oy0.f.a(this.f415538d, yu3Var.f415538d) && oy0.f.a(Integer.valueOf(this.f415539e), Integer.valueOf(yu3Var.f415539e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415538d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415539e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415538d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f415539e);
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
        yu3 yu3Var = (yu3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yu3Var.f415538d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        yu3Var.f415539e = aVar3.g(iIntValue);
        return 0;
    }
}
