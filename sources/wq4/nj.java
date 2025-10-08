package wq4;

/* loaded from: classes3.dex */
public class nj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405687d;

    /* renamed from: e, reason: collision with root package name */
    public String f405688e;

    /* renamed from: f, reason: collision with root package name */
    public String f405689f;

    /* renamed from: g, reason: collision with root package name */
    public String f405690g;

    /* renamed from: h, reason: collision with root package name */
    public int f405691h;

    /* renamed from: i, reason: collision with root package name */
    public int f405692i;

    /* renamed from: m, reason: collision with root package name */
    public int f405693m;

    /* renamed from: n, reason: collision with root package name */
    public String f405694n;

    /* renamed from: o, reason: collision with root package name */
    public int f405695o;

    /* renamed from: p, reason: collision with root package name */
    public int f405696p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nj)) {
            return false;
        }
        nj njVar = (nj) fVar;
        return oy0.f.a(this.f405687d, njVar.f405687d) && oy0.f.a(this.f405688e, njVar.f405688e) && oy0.f.a(this.f405689f, njVar.f405689f) && oy0.f.a(this.f405690g, njVar.f405690g) && oy0.f.a(Integer.valueOf(this.f405691h), Integer.valueOf(njVar.f405691h)) && oy0.f.a(Integer.valueOf(this.f405692i), Integer.valueOf(njVar.f405692i)) && oy0.f.a(Integer.valueOf(this.f405693m), Integer.valueOf(njVar.f405693m)) && oy0.f.a(this.f405694n, njVar.f405694n) && oy0.f.a(Integer.valueOf(this.f405695o), Integer.valueOf(njVar.f405695o)) && oy0.f.a(Integer.valueOf(this.f405696p), Integer.valueOf(njVar.f405696p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405687d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405688e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405689f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405690g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f405691h);
            aVar.e(6, this.f405692i);
            aVar.e(7, this.f405693m);
            String str5 = this.f405694n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f405695o);
            aVar.e(10, this.f405696p);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f405687d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f405688e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f405689f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f405690g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f405691h) + gl5.a.e(6, this.f405692i) + gl5.a.e(7, this.f405693m);
            String str10 = this.f405694n;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            return iE + gl5.a.e(9, this.f405695o) + gl5.a.e(10, this.f405696p);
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
        nj njVar = (nj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                njVar.f405687d = aVar3.k(iIntValue);
                return 0;
            case 2:
                njVar.f405688e = aVar3.k(iIntValue);
                return 0;
            case 3:
                njVar.f405689f = aVar3.k(iIntValue);
                return 0;
            case 4:
                njVar.f405690g = aVar3.k(iIntValue);
                return 0;
            case 5:
                njVar.f405691h = aVar3.g(iIntValue);
                return 0;
            case 6:
                njVar.f405692i = aVar3.g(iIntValue);
                return 0;
            case 7:
                njVar.f405693m = aVar3.g(iIntValue);
                return 0;
            case 8:
                njVar.f405694n = aVar3.k(iIntValue);
                return 0;
            case 9:
                njVar.f405695o = aVar3.g(iIntValue);
                return 0;
            case 10:
                njVar.f405696p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
