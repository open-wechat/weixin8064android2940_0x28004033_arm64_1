package vv2;

/* loaded from: classes2.dex */
public class d5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386342d;

    /* renamed from: e, reason: collision with root package name */
    public String f386343e;

    /* renamed from: f, reason: collision with root package name */
    public String f386344f;

    /* renamed from: g, reason: collision with root package name */
    public String f386345g;

    /* renamed from: h, reason: collision with root package name */
    public String f386346h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f386347i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f386348m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) fVar;
        return oy0.f.a(this.f386342d, d5Var.f386342d) && oy0.f.a(this.f386343e, d5Var.f386343e) && oy0.f.a(this.f386344f, d5Var.f386344f) && oy0.f.a(this.f386345g, d5Var.f386345g) && oy0.f.a(this.f386346h, d5Var.f386346h) && oy0.f.a(Boolean.valueOf(this.f386347i), Boolean.valueOf(d5Var.f386347i)) && oy0.f.a(Boolean.valueOf(this.f386348m), Boolean.valueOf(d5Var.f386348m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386342d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386343e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386344f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386345g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386346h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.a(6, this.f386347i);
            aVar.a(7, this.f386348m);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f386342d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f386343e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f386344f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f386345g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f386346h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            return iJ + gl5.a.a(6, this.f386347i) + gl5.a.a(7, this.f386348m);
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
        d5 d5Var = (d5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d5Var.f386342d = aVar3.k(iIntValue);
                return 0;
            case 2:
                d5Var.f386343e = aVar3.k(iIntValue);
                return 0;
            case 3:
                d5Var.f386344f = aVar3.k(iIntValue);
                return 0;
            case 4:
                d5Var.f386345g = aVar3.k(iIntValue);
                return 0;
            case 5:
                d5Var.f386346h = aVar3.k(iIntValue);
                return 0;
            case 6:
                d5Var.f386347i = aVar3.c(iIntValue);
                return 0;
            case 7:
                d5Var.f386348m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
