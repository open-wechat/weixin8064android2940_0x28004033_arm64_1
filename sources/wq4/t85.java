package wq4;

/* loaded from: classes2.dex */
public class t85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410573d;

    /* renamed from: e, reason: collision with root package name */
    public int f410574e;

    /* renamed from: f, reason: collision with root package name */
    public int f410575f;

    /* renamed from: g, reason: collision with root package name */
    public long f410576g;

    /* renamed from: h, reason: collision with root package name */
    public int f410577h;

    /* renamed from: i, reason: collision with root package name */
    public String f410578i;

    /* renamed from: m, reason: collision with root package name */
    public String f410579m;

    /* renamed from: n, reason: collision with root package name */
    public String f410580n;

    /* renamed from: o, reason: collision with root package name */
    public String f410581o;

    /* renamed from: p, reason: collision with root package name */
    public String f410582p;

    /* renamed from: q, reason: collision with root package name */
    public String f410583q;

    /* renamed from: r, reason: collision with root package name */
    public String f410584r;

    /* renamed from: s, reason: collision with root package name */
    public String f410585s;

    /* renamed from: t, reason: collision with root package name */
    public int f410586t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t85)) {
            return false;
        }
        t85 t85Var = (t85) fVar;
        return oy0.f.a(this.f410573d, t85Var.f410573d) && oy0.f.a(Integer.valueOf(this.f410574e), Integer.valueOf(t85Var.f410574e)) && oy0.f.a(Integer.valueOf(this.f410575f), Integer.valueOf(t85Var.f410575f)) && oy0.f.a(Long.valueOf(this.f410576g), Long.valueOf(t85Var.f410576g)) && oy0.f.a(Integer.valueOf(this.f410577h), Integer.valueOf(t85Var.f410577h)) && oy0.f.a(this.f410578i, t85Var.f410578i) && oy0.f.a(this.f410579m, t85Var.f410579m) && oy0.f.a(this.f410580n, t85Var.f410580n) && oy0.f.a(this.f410581o, t85Var.f410581o) && oy0.f.a(this.f410582p, t85Var.f410582p) && oy0.f.a(this.f410583q, t85Var.f410583q) && oy0.f.a(this.f410584r, t85Var.f410584r) && oy0.f.a(this.f410585s, t85Var.f410585s) && oy0.f.a(Integer.valueOf(this.f410586t), Integer.valueOf(t85Var.f410586t));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410573d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f410574e);
            aVar.e(3, this.f410575f);
            aVar.h(4, this.f410576g);
            aVar.e(5, this.f410577h);
            String str2 = this.f410578i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f410579m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f410580n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f410581o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f410582p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f410583q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f410584r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            String str9 = this.f410585s;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            aVar.e(14, this.f410586t);
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f410573d;
            int iJ = (str10 != null ? gl5.a.j(1, str10) + 0 : 0) + gl5.a.e(2, this.f410574e) + gl5.a.e(3, this.f410575f) + gl5.a.h(4, this.f410576g) + gl5.a.e(5, this.f410577h);
            String str11 = this.f410578i;
            if (str11 != null) {
                iJ += gl5.a.j(6, str11);
            }
            String str12 = this.f410579m;
            if (str12 != null) {
                iJ += gl5.a.j(7, str12);
            }
            String str13 = this.f410580n;
            if (str13 != null) {
                iJ += gl5.a.j(8, str13);
            }
            String str14 = this.f410581o;
            if (str14 != null) {
                iJ += gl5.a.j(9, str14);
            }
            String str15 = this.f410582p;
            if (str15 != null) {
                iJ += gl5.a.j(10, str15);
            }
            String str16 = this.f410583q;
            if (str16 != null) {
                iJ += gl5.a.j(11, str16);
            }
            String str17 = this.f410584r;
            if (str17 != null) {
                iJ += gl5.a.j(12, str17);
            }
            String str18 = this.f410585s;
            if (str18 != null) {
                iJ += gl5.a.j(13, str18);
            }
            return iJ + gl5.a.e(14, this.f410586t);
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
        t85 t85Var = (t85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t85Var.f410573d = aVar3.k(iIntValue);
                return 0;
            case 2:
                t85Var.f410574e = aVar3.g(iIntValue);
                return 0;
            case 3:
                t85Var.f410575f = aVar3.g(iIntValue);
                return 0;
            case 4:
                t85Var.f410576g = aVar3.i(iIntValue);
                return 0;
            case 5:
                t85Var.f410577h = aVar3.g(iIntValue);
                return 0;
            case 6:
                t85Var.f410578i = aVar3.k(iIntValue);
                return 0;
            case 7:
                t85Var.f410579m = aVar3.k(iIntValue);
                return 0;
            case 8:
                t85Var.f410580n = aVar3.k(iIntValue);
                return 0;
            case 9:
                t85Var.f410581o = aVar3.k(iIntValue);
                return 0;
            case 10:
                t85Var.f410582p = aVar3.k(iIntValue);
                return 0;
            case 11:
                t85Var.f410583q = aVar3.k(iIntValue);
                return 0;
            case 12:
                t85Var.f410584r = aVar3.k(iIntValue);
                return 0;
            case 13:
                t85Var.f410585s = aVar3.k(iIntValue);
                return 0;
            case 14:
                t85Var.f410586t = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
