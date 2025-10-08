package wq4;

/* loaded from: classes4.dex */
public class sw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410254d;

    /* renamed from: e, reason: collision with root package name */
    public String f410255e;

    /* renamed from: f, reason: collision with root package name */
    public String f410256f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sw6)) {
            return false;
        }
        sw6 sw6Var = (sw6) fVar;
        return oy0.f.a(this.f410254d, sw6Var.f410254d) && oy0.f.a(this.f410255e, sw6Var.f410255e) && oy0.f.a(this.f410256f, sw6Var.f410256f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410254d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410255e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410256f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f410254d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f410255e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f410256f;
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
        sw6 sw6Var = (sw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sw6Var.f410254d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sw6Var.f410255e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        sw6Var.f410256f = aVar3.k(iIntValue);
        return 0;
    }
}
