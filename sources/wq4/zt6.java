package wq4;

/* loaded from: classes8.dex */
public class zt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416381d;

    /* renamed from: e, reason: collision with root package name */
    public String f416382e;

    /* renamed from: f, reason: collision with root package name */
    public int f416383f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zt6)) {
            return false;
        }
        zt6 zt6Var = (zt6) fVar;
        return oy0.f.a(this.f416381d, zt6Var.f416381d) && oy0.f.a(this.f416382e, zt6Var.f416382e) && oy0.f.a(Integer.valueOf(this.f416383f), Integer.valueOf(zt6Var.f416383f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416381d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416382e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f416383f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f416381d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f416382e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f416383f);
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
        zt6 zt6Var = (zt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zt6Var.f416381d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            zt6Var.f416382e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        zt6Var.f416383f = aVar3.g(iIntValue);
        return 0;
    }
}
