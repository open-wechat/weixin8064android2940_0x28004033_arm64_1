package wq4;

/* loaded from: classes4.dex */
public class i56 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401345d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f401346e;

    /* renamed from: f, reason: collision with root package name */
    public String f401347f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401348g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i56)) {
            return false;
        }
        i56 i56Var = (i56) fVar;
        return oy0.f.a(this.f401345d, i56Var.f401345d) && oy0.f.a(Boolean.valueOf(this.f401346e), Boolean.valueOf(i56Var.f401346e)) && oy0.f.a(this.f401347f, i56Var.f401347f) && oy0.f.a(this.f401348g, i56Var.f401348g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401345d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f401346e);
            String str2 = this.f401347f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f401348g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f401345d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.a(2, this.f401346e);
            String str4 = this.f401347f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401348g;
            return gVar2 != null ? iJ + gl5.a.b(4, gVar2) : iJ;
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
        i56 i56Var = (i56) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i56Var.f401345d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i56Var.f401346e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i56Var.f401347f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        i56Var.f401348g = aVar3.d(iIntValue);
        return 0;
    }
}
