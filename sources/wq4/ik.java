package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ik extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;

    /* renamed from: d, reason: collision with root package name */
    public int f401655d;

    /* renamed from: e, reason: collision with root package name */
    public String f401656e;

    /* renamed from: f, reason: collision with root package name */
    public String f401657f;

    /* renamed from: g, reason: collision with root package name */
    public String f401658g;

    /* renamed from: h, reason: collision with root package name */
    public String f401659h;

    /* renamed from: i, reason: collision with root package name */
    public String f401660i;

    /* renamed from: m, reason: collision with root package name */
    public String f401661m;

    /* renamed from: n, reason: collision with root package name */
    public int f401662n;

    /* renamed from: o, reason: collision with root package name */
    public String f401663o;

    /* renamed from: p, reason: collision with root package name */
    public int f401664p;

    /* renamed from: q, reason: collision with root package name */
    public int f401665q;

    /* renamed from: r, reason: collision with root package name */
    public int f401666r;

    /* renamed from: s, reason: collision with root package name */
    public int f401667s;

    /* renamed from: t, reason: collision with root package name */
    public long f401668t;

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f401669u = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public int f401670v;

    /* renamed from: w, reason: collision with root package name */
    public String f401671w;

    /* renamed from: x, reason: collision with root package name */
    public String f401672x;

    /* renamed from: y, reason: collision with root package name */
    public int f401673y;

    /* renamed from: z, reason: collision with root package name */
    public int f401674z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ik)) {
            return false;
        }
        ik ikVar = (ik) fVar;
        return oy0.f.a(Integer.valueOf(this.f401655d), Integer.valueOf(ikVar.f401655d)) && oy0.f.a(this.f401656e, ikVar.f401656e) && oy0.f.a(this.f401657f, ikVar.f401657f) && oy0.f.a(this.f401658g, ikVar.f401658g) && oy0.f.a(this.f401659h, ikVar.f401659h) && oy0.f.a(this.f401660i, ikVar.f401660i) && oy0.f.a(this.f401661m, ikVar.f401661m) && oy0.f.a(Integer.valueOf(this.f401662n), Integer.valueOf(ikVar.f401662n)) && oy0.f.a(this.f401663o, ikVar.f401663o) && oy0.f.a(Integer.valueOf(this.f401664p), Integer.valueOf(ikVar.f401664p)) && oy0.f.a(Integer.valueOf(this.f401665q), Integer.valueOf(ikVar.f401665q)) && oy0.f.a(Integer.valueOf(this.f401666r), Integer.valueOf(ikVar.f401666r)) && oy0.f.a(Integer.valueOf(this.f401667s), Integer.valueOf(ikVar.f401667s)) && oy0.f.a(Long.valueOf(this.f401668t), Long.valueOf(ikVar.f401668t)) && oy0.f.a(this.f401669u, ikVar.f401669u) && oy0.f.a(Integer.valueOf(this.f401670v), Integer.valueOf(ikVar.f401670v)) && oy0.f.a(this.f401671w, ikVar.f401671w) && oy0.f.a(this.f401672x, ikVar.f401672x) && oy0.f.a(Integer.valueOf(this.f401673y), Integer.valueOf(ikVar.f401673y)) && oy0.f.a(Integer.valueOf(this.f401674z), Integer.valueOf(ikVar.f401674z)) && oy0.f.a(this.A, ikVar.A) && oy0.f.a(this.B, ikVar.B);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401669u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401655d);
            String str = this.f401656e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401657f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401658g;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f401659h;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f401660i;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f401661m;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.e(11, this.f401662n);
            String str7 = this.f401663o;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            aVar.e(16, this.f401664p);
            aVar.e(17, this.f401665q);
            aVar.e(18, this.f401666r);
            aVar.e(19, this.f401667s);
            aVar.h(20, this.f401668t);
            aVar.g(21, 1, linkedList);
            aVar.e(22, this.f401670v);
            String str8 = this.f401671w;
            if (str8 != null) {
                aVar.j(23, str8);
            }
            String str9 = this.f401672x;
            if (str9 != null) {
                aVar.j(24, str9);
            }
            aVar.e(25, this.f401673y);
            aVar.e(26, this.f401674z);
            String str10 = this.A;
            if (str10 != null) {
                aVar.j(27, str10);
            }
            String str11 = this.B;
            if (str11 != null) {
                aVar.j(33, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401655d) + 0;
            String str12 = this.f401656e;
            if (str12 != null) {
                iE += gl5.a.j(2, str12);
            }
            String str13 = this.f401657f;
            if (str13 != null) {
                iE += gl5.a.j(3, str13);
            }
            String str14 = this.f401658g;
            if (str14 != null) {
                iE += gl5.a.j(6, str14);
            }
            String str15 = this.f401659h;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            String str16 = this.f401660i;
            if (str16 != null) {
                iE += gl5.a.j(9, str16);
            }
            String str17 = this.f401661m;
            if (str17 != null) {
                iE += gl5.a.j(10, str17);
            }
            int iE2 = iE + gl5.a.e(11, this.f401662n);
            String str18 = this.f401663o;
            if (str18 != null) {
                iE2 += gl5.a.j(15, str18);
            }
            int iE3 = iE2 + gl5.a.e(16, this.f401664p) + gl5.a.e(17, this.f401665q) + gl5.a.e(18, this.f401666r) + gl5.a.e(19, this.f401667s) + gl5.a.h(20, this.f401668t) + gl5.a.g(21, 1, linkedList) + gl5.a.e(22, this.f401670v);
            String str19 = this.f401671w;
            if (str19 != null) {
                iE3 += gl5.a.j(23, str19);
            }
            String str20 = this.f401672x;
            if (str20 != null) {
                iE3 += gl5.a.j(24, str20);
            }
            int iE4 = iE3 + gl5.a.e(25, this.f401673y) + gl5.a.e(26, this.f401674z);
            String str21 = this.A;
            if (str21 != null) {
                iE4 += gl5.a.j(27, str21);
            }
            String str22 = this.B;
            return str22 != null ? iE4 + gl5.a.j(33, str22) : iE4;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ik ikVar = (ik) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ikVar.f401655d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ikVar.f401656e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ikVar.f401657f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 6) {
            ikVar.f401658g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 33) {
            ikVar.B = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 8:
                ikVar.f401659h = aVar3.k(iIntValue);
                return 0;
            case 9:
                ikVar.f401660i = aVar3.k(iIntValue);
                return 0;
            case 10:
                ikVar.f401661m = aVar3.k(iIntValue);
                return 0;
            case 11:
                ikVar.f401662n = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 15:
                        ikVar.f401663o = aVar3.k(iIntValue);
                        return 0;
                    case 16:
                        ikVar.f401664p = aVar3.g(iIntValue);
                        return 0;
                    case 17:
                        ikVar.f401665q = aVar3.g(iIntValue);
                        return 0;
                    case 18:
                        ikVar.f401666r = aVar3.g(iIntValue);
                        return 0;
                    case 19:
                        ikVar.f401667s = aVar3.g(iIntValue);
                        return 0;
                    case 20:
                        ikVar.f401668t = aVar3.i(iIntValue);
                        return 0;
                    case 21:
                        ikVar.f401669u.add(aVar3.k(iIntValue));
                        return 0;
                    case 22:
                        ikVar.f401670v = aVar3.g(iIntValue);
                        return 0;
                    case 23:
                        ikVar.f401671w = aVar3.k(iIntValue);
                        return 0;
                    case 24:
                        ikVar.f401672x = aVar3.k(iIntValue);
                        return 0;
                    case 25:
                        ikVar.f401673y = aVar3.g(iIntValue);
                        return 0;
                    case 26:
                        ikVar.f401674z = aVar3.g(iIntValue);
                        return 0;
                    case 27:
                        ikVar.A = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
