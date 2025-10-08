package wq4;

/* loaded from: classes8.dex */
public class nb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405550d;

    /* renamed from: e, reason: collision with root package name */
    public String f405551e;

    /* renamed from: f, reason: collision with root package name */
    public int f405552f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nb0)) {
            return false;
        }
        nb0 nb0Var = (nb0) fVar;
        return oy0.f.a(this.f405550d, nb0Var.f405550d) && oy0.f.a(this.f405551e, nb0Var.f405551e) && oy0.f.a(Integer.valueOf(this.f405552f), Integer.valueOf(nb0Var.f405552f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405550d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405551e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f405552f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f405550d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f405551e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f405552f);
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
        nb0 nb0Var = (nb0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nb0Var.f405550d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nb0Var.f405551e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        nb0Var.f405552f = aVar3.g(iIntValue);
        return 0;
    }
}
