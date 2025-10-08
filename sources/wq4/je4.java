package wq4;

/* loaded from: classes4.dex */
public class je4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402312d;

    /* renamed from: e, reason: collision with root package name */
    public String f402313e;

    /* renamed from: f, reason: collision with root package name */
    public String f402314f;

    /* renamed from: g, reason: collision with root package name */
    public String f402315g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof je4)) {
            return false;
        }
        je4 je4Var = (je4) fVar;
        return oy0.f.a(this.f402312d, je4Var.f402312d) && oy0.f.a(this.f402313e, je4Var.f402313e) && oy0.f.a(this.f402314f, je4Var.f402314f) && oy0.f.a(this.f402315g, je4Var.f402315g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402312d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402313e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402314f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f402315g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f402312d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f402313e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f402314f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f402315g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        je4 je4Var = (je4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            je4Var.f402312d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            je4Var.f402313e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            je4Var.f402314f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        je4Var.f402315g = aVar3.k(iIntValue);
        return 0;
    }
}
