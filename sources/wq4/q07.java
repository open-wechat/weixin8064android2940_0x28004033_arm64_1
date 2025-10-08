package wq4;

/* loaded from: classes8.dex */
public class q07 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407876d;

    /* renamed from: e, reason: collision with root package name */
    public String f407877e;

    /* renamed from: f, reason: collision with root package name */
    public String f407878f;

    /* renamed from: g, reason: collision with root package name */
    public int f407879g;

    /* renamed from: h, reason: collision with root package name */
    public int f407880h;

    /* renamed from: i, reason: collision with root package name */
    public int f407881i;

    /* renamed from: m, reason: collision with root package name */
    public String f407882m;

    /* renamed from: n, reason: collision with root package name */
    public int f407883n;

    /* renamed from: o, reason: collision with root package name */
    public String f407884o;

    /* renamed from: p, reason: collision with root package name */
    public String f407885p;

    /* renamed from: q, reason: collision with root package name */
    public int f407886q;

    /* renamed from: r, reason: collision with root package name */
    public int f407887r;

    /* renamed from: s, reason: collision with root package name */
    public String f407888s;

    /* renamed from: t, reason: collision with root package name */
    public String f407889t;

    /* renamed from: u, reason: collision with root package name */
    public int f407890u;

    /* renamed from: v, reason: collision with root package name */
    public String f407891v;

    /* renamed from: w, reason: collision with root package name */
    public int f407892w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q07)) {
            return false;
        }
        q07 q07Var = (q07) fVar;
        return oy0.f.a(Integer.valueOf(this.f407876d), Integer.valueOf(q07Var.f407876d)) && oy0.f.a(this.f407877e, q07Var.f407877e) && oy0.f.a(this.f407878f, q07Var.f407878f) && oy0.f.a(Integer.valueOf(this.f407879g), Integer.valueOf(q07Var.f407879g)) && oy0.f.a(Integer.valueOf(this.f407880h), Integer.valueOf(q07Var.f407880h)) && oy0.f.a(Integer.valueOf(this.f407881i), Integer.valueOf(q07Var.f407881i)) && oy0.f.a(this.f407882m, q07Var.f407882m) && oy0.f.a(Integer.valueOf(this.f407883n), Integer.valueOf(q07Var.f407883n)) && oy0.f.a(this.f407884o, q07Var.f407884o) && oy0.f.a(this.f407885p, q07Var.f407885p) && oy0.f.a(Integer.valueOf(this.f407886q), Integer.valueOf(q07Var.f407886q)) && oy0.f.a(Integer.valueOf(this.f407887r), Integer.valueOf(q07Var.f407887r)) && oy0.f.a(this.f407888s, q07Var.f407888s) && oy0.f.a(this.f407889t, q07Var.f407889t) && oy0.f.a(Integer.valueOf(this.f407890u), Integer.valueOf(q07Var.f407890u)) && oy0.f.a(this.f407891v, q07Var.f407891v) && oy0.f.a(Integer.valueOf(this.f407892w), Integer.valueOf(q07Var.f407892w));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407876d);
            String str = this.f407877e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407878f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f407879g);
            aVar.e(5, this.f407880h);
            aVar.e(6, this.f407881i);
            String str3 = this.f407882m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f407883n);
            String str4 = this.f407884o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f407885p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.e(11, this.f407886q);
            aVar.e(12, this.f407887r);
            String str6 = this.f407888s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f407889t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.e(15, this.f407890u);
            String str8 = this.f407891v;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            aVar.e(17, this.f407892w);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407876d) + 0;
            String str9 = this.f407877e;
            if (str9 != null) {
                iE += gl5.a.j(2, str9);
            }
            String str10 = this.f407878f;
            if (str10 != null) {
                iE += gl5.a.j(3, str10);
            }
            int iE2 = iE + gl5.a.e(4, this.f407879g) + gl5.a.e(5, this.f407880h) + gl5.a.e(6, this.f407881i);
            String str11 = this.f407882m;
            if (str11 != null) {
                iE2 += gl5.a.j(7, str11);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f407883n);
            String str12 = this.f407884o;
            if (str12 != null) {
                iE3 += gl5.a.j(9, str12);
            }
            String str13 = this.f407885p;
            if (str13 != null) {
                iE3 += gl5.a.j(10, str13);
            }
            int iE4 = iE3 + gl5.a.e(11, this.f407886q) + gl5.a.e(12, this.f407887r);
            String str14 = this.f407888s;
            if (str14 != null) {
                iE4 += gl5.a.j(13, str14);
            }
            String str15 = this.f407889t;
            if (str15 != null) {
                iE4 += gl5.a.j(14, str15);
            }
            int iE5 = iE4 + gl5.a.e(15, this.f407890u);
            String str16 = this.f407891v;
            if (str16 != null) {
                iE5 += gl5.a.j(16, str16);
            }
            return iE5 + gl5.a.e(17, this.f407892w);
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
        q07 q07Var = (q07) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q07Var.f407876d = aVar3.g(iIntValue);
                return 0;
            case 2:
                q07Var.f407877e = aVar3.k(iIntValue);
                return 0;
            case 3:
                q07Var.f407878f = aVar3.k(iIntValue);
                return 0;
            case 4:
                q07Var.f407879g = aVar3.g(iIntValue);
                return 0;
            case 5:
                q07Var.f407880h = aVar3.g(iIntValue);
                return 0;
            case 6:
                q07Var.f407881i = aVar3.g(iIntValue);
                return 0;
            case 7:
                q07Var.f407882m = aVar3.k(iIntValue);
                return 0;
            case 8:
                q07Var.f407883n = aVar3.g(iIntValue);
                return 0;
            case 9:
                q07Var.f407884o = aVar3.k(iIntValue);
                return 0;
            case 10:
                q07Var.f407885p = aVar3.k(iIntValue);
                return 0;
            case 11:
                q07Var.f407886q = aVar3.g(iIntValue);
                return 0;
            case 12:
                q07Var.f407887r = aVar3.g(iIntValue);
                return 0;
            case 13:
                q07Var.f407888s = aVar3.k(iIntValue);
                return 0;
            case 14:
                q07Var.f407889t = aVar3.k(iIntValue);
                return 0;
            case 15:
                q07Var.f407890u = aVar3.g(iIntValue);
                return 0;
            case 16:
                q07Var.f407891v = aVar3.k(iIntValue);
                return 0;
            case 17:
                q07Var.f407892w = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
