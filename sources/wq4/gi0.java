package wq4;

/* loaded from: classes2.dex */
public class gi0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399942d;

    /* renamed from: e, reason: collision with root package name */
    public int f399943e;

    /* renamed from: f, reason: collision with root package name */
    public String f399944f;

    /* renamed from: g, reason: collision with root package name */
    public int f399945g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gi0)) {
            return false;
        }
        gi0 gi0Var = (gi0) fVar;
        return oy0.f.a(this.f399942d, gi0Var.f399942d) && oy0.f.a(Integer.valueOf(this.f399943e), Integer.valueOf(gi0Var.f399943e)) && oy0.f.a(this.f399944f, gi0Var.f399944f) && oy0.f.a(Integer.valueOf(this.f399945g), Integer.valueOf(gi0Var.f399945g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399942d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399943e);
            String str2 = this.f399944f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f399945g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f399942d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f399943e);
            String str4 = this.f399944f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f399945g);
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
        gi0 gi0Var = (gi0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gi0Var.f399942d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gi0Var.f399943e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gi0Var.f399944f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        gi0Var.f399945g = aVar3.g(iIntValue);
        return 0;
    }
}
