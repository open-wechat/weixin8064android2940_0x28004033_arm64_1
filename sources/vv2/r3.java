package vv2;

/* loaded from: classes4.dex */
public class r3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386718d;

    /* renamed from: e, reason: collision with root package name */
    public String f386719e;

    /* renamed from: f, reason: collision with root package name */
    public int f386720f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) fVar;
        return oy0.f.a(this.f386718d, r3Var.f386718d) && oy0.f.a(this.f386719e, r3Var.f386719e) && oy0.f.a(Integer.valueOf(this.f386720f), Integer.valueOf(r3Var.f386720f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386718d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386719e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f386720f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f386718d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f386719e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f386720f);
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
        r3 r3Var = (r3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r3Var.f386718d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            r3Var.f386719e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        r3Var.f386720f = aVar3.g(iIntValue);
        return 0;
    }
}
