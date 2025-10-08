package wq4;

/* loaded from: classes10.dex */
public class xr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414591d;

    /* renamed from: e, reason: collision with root package name */
    public String f414592e;

    /* renamed from: f, reason: collision with root package name */
    public String f414593f;

    /* renamed from: g, reason: collision with root package name */
    public String f414594g;

    /* renamed from: h, reason: collision with root package name */
    public String f414595h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xr4)) {
            return false;
        }
        xr4 xr4Var = (xr4) fVar;
        return oy0.f.a(this.f414591d, xr4Var.f414591d) && oy0.f.a(this.f414592e, xr4Var.f414592e) && oy0.f.a(this.f414593f, xr4Var.f414593f) && oy0.f.a(this.f414594g, xr4Var.f414594g) && oy0.f.a(this.f414595h, xr4Var.f414595h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414591d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414592e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414593f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f414594g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f414595h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f414591d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f414592e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f414593f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f414594g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f414595h;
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
        xr4 xr4Var = (xr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xr4Var.f414591d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xr4Var.f414592e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xr4Var.f414593f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            xr4Var.f414594g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        xr4Var.f414595h = aVar3.k(iIntValue);
        return 0;
    }
}
