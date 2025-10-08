package wq4;

/* loaded from: classes2.dex */
public class u47 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411332d;

    /* renamed from: e, reason: collision with root package name */
    public String f411333e;

    /* renamed from: f, reason: collision with root package name */
    public int f411334f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u47)) {
            return false;
        }
        u47 u47Var = (u47) fVar;
        return oy0.f.a(this.f411332d, u47Var.f411332d) && oy0.f.a(this.f411333e, u47Var.f411333e) && oy0.f.a(Integer.valueOf(this.f411334f), Integer.valueOf(u47Var.f411334f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411332d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411333e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f411334f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f411332d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f411333e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f411334f);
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
        u47 u47Var = (u47) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u47Var.f411332d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            u47Var.f411333e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        u47Var.f411334f = aVar3.g(iIntValue);
        return 0;
    }
}
