package vv2;

/* loaded from: classes7.dex */
public class o5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386659d;

    /* renamed from: e, reason: collision with root package name */
    public String f386660e;

    /* renamed from: f, reason: collision with root package name */
    public String f386661f;

    /* renamed from: g, reason: collision with root package name */
    public String f386662g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o5)) {
            return false;
        }
        o5 o5Var = (o5) fVar;
        return oy0.f.a(this.f386659d, o5Var.f386659d) && oy0.f.a(this.f386660e, o5Var.f386660e) && oy0.f.a(this.f386661f, o5Var.f386661f) && oy0.f.a(this.f386662g, o5Var.f386662g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386659d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386660e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386661f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386662g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f386659d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f386660e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f386661f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f386662g;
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
        o5 o5Var = (o5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o5Var.f386659d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            o5Var.f386660e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o5Var.f386661f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        o5Var.f386662g = aVar3.k(iIntValue);
        return 0;
    }
}
