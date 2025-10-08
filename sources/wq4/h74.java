package wq4;

/* loaded from: classes4.dex */
public class h74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400591d;

    /* renamed from: e, reason: collision with root package name */
    public int f400592e;

    /* renamed from: f, reason: collision with root package name */
    public String f400593f;

    /* renamed from: g, reason: collision with root package name */
    public String f400594g;

    /* renamed from: h, reason: collision with root package name */
    public String f400595h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h74)) {
            return false;
        }
        h74 h74Var = (h74) fVar;
        return oy0.f.a(this.f400591d, h74Var.f400591d) && oy0.f.a(Integer.valueOf(this.f400592e), Integer.valueOf(h74Var.f400592e)) && oy0.f.a(this.f400593f, h74Var.f400593f) && oy0.f.a(this.f400594g, h74Var.f400594g) && oy0.f.a(this.f400595h, h74Var.f400595h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400591d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400592e);
            String str2 = this.f400593f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f400594g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f400595h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f400591d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f400592e);
            String str6 = this.f400593f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f400594g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f400595h;
            return str8 != null ? iJ + gl5.a.j(5, str8) : iJ;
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
        h74 h74Var = (h74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h74Var.f400591d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h74Var.f400592e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            h74Var.f400593f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            h74Var.f400594g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        h74Var.f400595h = aVar3.k(iIntValue);
        return 0;
    }
}
