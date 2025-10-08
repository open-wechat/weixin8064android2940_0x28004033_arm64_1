package vv2;

/* loaded from: classes9.dex */
public class i1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386489d;

    /* renamed from: e, reason: collision with root package name */
    public String f386490e;

    /* renamed from: f, reason: collision with root package name */
    public String f386491f;

    /* renamed from: g, reason: collision with root package name */
    public String f386492g;

    /* renamed from: h, reason: collision with root package name */
    public String f386493h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) fVar;
        return oy0.f.a(this.f386489d, i1Var.f386489d) && oy0.f.a(this.f386490e, i1Var.f386490e) && oy0.f.a(this.f386491f, i1Var.f386491f) && oy0.f.a(this.f386492g, i1Var.f386492g) && oy0.f.a(this.f386493h, i1Var.f386493h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386489d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386490e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386491f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386492g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386493h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f386489d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f386490e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f386491f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f386492g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f386493h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        i1 i1Var = (i1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i1Var.f386489d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i1Var.f386490e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i1Var.f386491f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            i1Var.f386492g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        i1Var.f386493h = aVar3.k(iIntValue);
        return 0;
    }
}
