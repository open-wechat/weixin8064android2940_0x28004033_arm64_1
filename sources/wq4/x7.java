package wq4;

/* loaded from: classes4.dex */
public class x7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414061d;

    /* renamed from: e, reason: collision with root package name */
    public int f414062e;

    /* renamed from: f, reason: collision with root package name */
    public int f414063f;

    /* renamed from: g, reason: collision with root package name */
    public String f414064g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x7)) {
            return false;
        }
        x7 x7Var = (x7) fVar;
        return oy0.f.a(this.f414061d, x7Var.f414061d) && oy0.f.a(Integer.valueOf(this.f414062e), Integer.valueOf(x7Var.f414062e)) && oy0.f.a(Integer.valueOf(this.f414063f), Integer.valueOf(x7Var.f414063f)) && oy0.f.a(this.f414064g, x7Var.f414064g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414061d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414062e);
            aVar.e(3, this.f414063f);
            String str2 = this.f414064g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f414061d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f414062e) + gl5.a.e(3, this.f414063f);
            String str4 = this.f414064g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
        x7 x7Var = (x7) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            x7Var.f414061d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            x7Var.f414062e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            x7Var.f414063f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        x7Var.f414064g = aVar3.k(iIntValue);
        return 0;
    }
}
