package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class g8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399673d;

    /* renamed from: e, reason: collision with root package name */
    public String f399674e;

    /* renamed from: f, reason: collision with root package name */
    public int f399675f;

    /* renamed from: g, reason: collision with root package name */
    public String f399676g;

    /* renamed from: h, reason: collision with root package name */
    public int f399677h;

    /* renamed from: i, reason: collision with root package name */
    public String f399678i;

    /* renamed from: m, reason: collision with root package name */
    public int f399679m;

    /* renamed from: n, reason: collision with root package name */
    public String f399680n;

    /* renamed from: o, reason: collision with root package name */
    public nh5 f399681o;

    /* renamed from: p, reason: collision with root package name */
    public int f399682p;

    /* renamed from: q, reason: collision with root package name */
    public int f399683q;

    /* renamed from: r, reason: collision with root package name */
    public String f399684r;

    /* renamed from: s, reason: collision with root package name */
    public String f399685s;

    /* renamed from: t, reason: collision with root package name */
    public String f399686t;

    /* renamed from: u, reason: collision with root package name */
    public String f399687u;

    /* renamed from: v, reason: collision with root package name */
    public int f399688v;

    /* renamed from: w, reason: collision with root package name */
    public String f399689w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g8)) {
            return false;
        }
        g8 g8Var = (g8) fVar;
        return oy0.f.a(this.f399673d, g8Var.f399673d) && oy0.f.a(this.f399674e, g8Var.f399674e) && oy0.f.a(Integer.valueOf(this.f399675f), Integer.valueOf(g8Var.f399675f)) && oy0.f.a(this.f399676g, g8Var.f399676g) && oy0.f.a(Integer.valueOf(this.f399677h), Integer.valueOf(g8Var.f399677h)) && oy0.f.a(this.f399678i, g8Var.f399678i) && oy0.f.a(Integer.valueOf(this.f399679m), Integer.valueOf(g8Var.f399679m)) && oy0.f.a(this.f399680n, g8Var.f399680n) && oy0.f.a(this.f399681o, g8Var.f399681o) && oy0.f.a(Integer.valueOf(this.f399682p), Integer.valueOf(g8Var.f399682p)) && oy0.f.a(Integer.valueOf(this.f399683q), Integer.valueOf(g8Var.f399683q)) && oy0.f.a(this.f399684r, g8Var.f399684r) && oy0.f.a(this.f399685s, g8Var.f399685s) && oy0.f.a(this.f399686t, g8Var.f399686t) && oy0.f.a(this.f399687u, g8Var.f399687u) && oy0.f.a(Integer.valueOf(this.f399688v), Integer.valueOf(g8Var.f399688v)) && oy0.f.a(this.f399689w, g8Var.f399689w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399673d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399674e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f399675f);
            String str3 = this.f399676g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f399677h);
            String str4 = this.f399678i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f399679m);
            String str5 = this.f399680n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            nh5 nh5Var = this.f399681o;
            if (nh5Var != null) {
                aVar.i(9, nh5Var.computeSize());
                this.f399681o.writeFields(aVar);
            }
            aVar.e(10, this.f399682p);
            aVar.e(11, this.f399683q);
            String str6 = this.f399684r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f399685s;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f399686t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f399687u;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            aVar.e(16, this.f399688v);
            String str10 = this.f399689w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f399673d;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.f399674e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            int iE = iJ + gl5.a.e(3, this.f399675f);
            String str13 = this.f399676g;
            if (str13 != null) {
                iE += gl5.a.j(4, str13);
            }
            int iE2 = iE + gl5.a.e(5, this.f399677h);
            String str14 = this.f399678i;
            if (str14 != null) {
                iE2 += gl5.a.j(6, str14);
            }
            int iE3 = iE2 + gl5.a.e(7, this.f399679m);
            String str15 = this.f399680n;
            if (str15 != null) {
                iE3 += gl5.a.j(8, str15);
            }
            nh5 nh5Var2 = this.f399681o;
            if (nh5Var2 != null) {
                iE3 += gl5.a.i(9, nh5Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(10, this.f399682p) + gl5.a.e(11, this.f399683q);
            String str16 = this.f399684r;
            if (str16 != null) {
                iE4 += gl5.a.j(12, str16);
            }
            String str17 = this.f399685s;
            if (str17 != null) {
                iE4 += gl5.a.j(13, str17);
            }
            String str18 = this.f399686t;
            if (str18 != null) {
                iE4 += gl5.a.j(14, str18);
            }
            String str19 = this.f399687u;
            if (str19 != null) {
                iE4 += gl5.a.j(15, str19);
            }
            int iE5 = iE4 + gl5.a.e(16, this.f399688v);
            String str20 = this.f399689w;
            return str20 != null ? iE5 + gl5.a.j(17, str20) : iE5;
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
        g8 g8Var = (g8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                g8Var.f399673d = aVar3.k(iIntValue);
                return 0;
            case 2:
                g8Var.f399674e = aVar3.k(iIntValue);
                return 0;
            case 3:
                g8Var.f399675f = aVar3.g(iIntValue);
                return 0;
            case 4:
                g8Var.f399676g = aVar3.k(iIntValue);
                return 0;
            case 5:
                g8Var.f399677h = aVar3.g(iIntValue);
                return 0;
            case 6:
                g8Var.f399678i = aVar3.k(iIntValue);
                return 0;
            case 7:
                g8Var.f399679m = aVar3.g(iIntValue);
                return 0;
            case 8:
                g8Var.f399680n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    g8Var.f399681o = nh5Var3;
                }
                return 0;
            case 10:
                g8Var.f399682p = aVar3.g(iIntValue);
                return 0;
            case 11:
                g8Var.f399683q = aVar3.g(iIntValue);
                return 0;
            case 12:
                g8Var.f399684r = aVar3.k(iIntValue);
                return 0;
            case 13:
                g8Var.f399685s = aVar3.k(iIntValue);
                return 0;
            case 14:
                g8Var.f399686t = aVar3.k(iIntValue);
                return 0;
            case 15:
                g8Var.f399687u = aVar3.k(iIntValue);
                return 0;
            case 16:
                g8Var.f399688v = aVar3.g(iIntValue);
                return 0;
            case 17:
                g8Var.f399689w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
