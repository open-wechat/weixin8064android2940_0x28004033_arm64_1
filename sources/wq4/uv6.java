package wq4;

/* loaded from: classes10.dex */
public class uv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412014d;

    /* renamed from: e, reason: collision with root package name */
    public String f412015e;

    /* renamed from: f, reason: collision with root package name */
    public String f412016f;

    /* renamed from: g, reason: collision with root package name */
    public String f412017g;

    /* renamed from: h, reason: collision with root package name */
    public String f412018h;

    /* renamed from: i, reason: collision with root package name */
    public String f412019i;

    /* renamed from: m, reason: collision with root package name */
    public String f412020m;

    /* renamed from: n, reason: collision with root package name */
    public String f412021n;

    /* renamed from: o, reason: collision with root package name */
    public String f412022o;

    /* renamed from: p, reason: collision with root package name */
    public int f412023p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uv6)) {
            return false;
        }
        uv6 uv6Var = (uv6) fVar;
        return oy0.f.a(this.f412014d, uv6Var.f412014d) && oy0.f.a(this.f412015e, uv6Var.f412015e) && oy0.f.a(this.f412016f, uv6Var.f412016f) && oy0.f.a(this.f412017g, uv6Var.f412017g) && oy0.f.a(this.f412018h, uv6Var.f412018h) && oy0.f.a(this.f412019i, uv6Var.f412019i) && oy0.f.a(this.f412020m, uv6Var.f412020m) && oy0.f.a(this.f412021n, uv6Var.f412021n) && oy0.f.a(this.f412022o, uv6Var.f412022o) && oy0.f.a(Integer.valueOf(this.f412023p), Integer.valueOf(uv6Var.f412023p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412014d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412015e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f412016f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f412017g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f412018h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f412019i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f412020m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f412021n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f412022o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            aVar.e(10, this.f412023p);
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f412014d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f412015e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f412016f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f412017g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f412018h;
            if (str14 != null) {
                iJ += gl5.a.j(5, str14);
            }
            String str15 = this.f412019i;
            if (str15 != null) {
                iJ += gl5.a.j(6, str15);
            }
            String str16 = this.f412020m;
            if (str16 != null) {
                iJ += gl5.a.j(7, str16);
            }
            String str17 = this.f412021n;
            if (str17 != null) {
                iJ += gl5.a.j(8, str17);
            }
            String str18 = this.f412022o;
            if (str18 != null) {
                iJ += gl5.a.j(9, str18);
            }
            return iJ + gl5.a.e(10, this.f412023p);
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
        uv6 uv6Var = (uv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uv6Var.f412014d = aVar3.k(iIntValue);
                return 0;
            case 2:
                uv6Var.f412015e = aVar3.k(iIntValue);
                return 0;
            case 3:
                uv6Var.f412016f = aVar3.k(iIntValue);
                return 0;
            case 4:
                uv6Var.f412017g = aVar3.k(iIntValue);
                return 0;
            case 5:
                uv6Var.f412018h = aVar3.k(iIntValue);
                return 0;
            case 6:
                uv6Var.f412019i = aVar3.k(iIntValue);
                return 0;
            case 7:
                uv6Var.f412020m = aVar3.k(iIntValue);
                return 0;
            case 8:
                uv6Var.f412021n = aVar3.k(iIntValue);
                return 0;
            case 9:
                uv6Var.f412022o = aVar3.k(iIntValue);
                return 0;
            case 10:
                uv6Var.f412023p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
