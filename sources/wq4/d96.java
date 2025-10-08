package wq4;

/* loaded from: classes4.dex */
public class d96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397241d;

    /* renamed from: e, reason: collision with root package name */
    public String f397242e;

    /* renamed from: f, reason: collision with root package name */
    public int f397243f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d96)) {
            return false;
        }
        d96 d96Var = (d96) fVar;
        return oy0.f.a(this.f397241d, d96Var.f397241d) && oy0.f.a(this.f397242e, d96Var.f397242e) && oy0.f.a(Integer.valueOf(this.f397243f), Integer.valueOf(d96Var.f397243f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397241d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397242e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f397243f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f397241d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f397242e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f397243f);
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
        d96 d96Var = (d96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d96Var.f397241d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d96Var.f397242e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        d96Var.f397243f = aVar3.g(iIntValue);
        return 0;
    }
}
