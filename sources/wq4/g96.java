package wq4;

/* loaded from: classes9.dex */
public class g96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399734d;

    /* renamed from: e, reason: collision with root package name */
    public String f399735e;

    /* renamed from: f, reason: collision with root package name */
    public String f399736f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g96)) {
            return false;
        }
        g96 g96Var = (g96) fVar;
        return oy0.f.a(this.f399734d, g96Var.f399734d) && oy0.f.a(this.f399735e, g96Var.f399735e) && oy0.f.a(this.f399736f, g96Var.f399736f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399734d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399735e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399736f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f399734d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f399735e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f399736f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        g96 g96Var = (g96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g96Var.f399734d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            g96Var.f399735e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        g96Var.f399736f = aVar3.k(iIntValue);
        return 0;
    }
}
