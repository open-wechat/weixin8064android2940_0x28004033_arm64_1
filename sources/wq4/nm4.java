package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class nm4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405777d;

    /* renamed from: e, reason: collision with root package name */
    public om4 f405778e;

    /* renamed from: f, reason: collision with root package name */
    public int f405779f;

    /* renamed from: g, reason: collision with root package name */
    public String f405780g;

    /* renamed from: h, reason: collision with root package name */
    public String f405781h;

    /* renamed from: i, reason: collision with root package name */
    public String f405782i;

    /* renamed from: m, reason: collision with root package name */
    public String f405783m;

    /* renamed from: n, reason: collision with root package name */
    public String f405784n;

    /* renamed from: o, reason: collision with root package name */
    public String f405785o;

    /* renamed from: p, reason: collision with root package name */
    public String f405786p;

    /* renamed from: q, reason: collision with root package name */
    public String f405787q;

    /* renamed from: r, reason: collision with root package name */
    public String f405788r;

    /* renamed from: s, reason: collision with root package name */
    public int f405789s;

    /* renamed from: t, reason: collision with root package name */
    public String f405790t;

    /* renamed from: u, reason: collision with root package name */
    public String f405791u;

    /* renamed from: v, reason: collision with root package name */
    public String f405792v;

    /* renamed from: w, reason: collision with root package name */
    public String f405793w;

    /* renamed from: x, reason: collision with root package name */
    public String f405794x;

    /* renamed from: y, reason: collision with root package name */
    public String f405795y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nm4)) {
            return false;
        }
        nm4 nm4Var = (nm4) fVar;
        return oy0.f.a(Integer.valueOf(this.f405777d), Integer.valueOf(nm4Var.f405777d)) && oy0.f.a(this.f405778e, nm4Var.f405778e) && oy0.f.a(Integer.valueOf(this.f405779f), Integer.valueOf(nm4Var.f405779f)) && oy0.f.a(this.f405780g, nm4Var.f405780g) && oy0.f.a(this.f405781h, nm4Var.f405781h) && oy0.f.a(this.f405782i, nm4Var.f405782i) && oy0.f.a(this.f405783m, nm4Var.f405783m) && oy0.f.a(this.f405784n, nm4Var.f405784n) && oy0.f.a(this.f405785o, nm4Var.f405785o) && oy0.f.a(this.f405786p, nm4Var.f405786p) && oy0.f.a(this.f405787q, nm4Var.f405787q) && oy0.f.a(this.f405788r, nm4Var.f405788r) && oy0.f.a(Integer.valueOf(this.f405789s), Integer.valueOf(nm4Var.f405789s)) && oy0.f.a(this.f405790t, nm4Var.f405790t) && oy0.f.a(this.f405791u, nm4Var.f405791u) && oy0.f.a(this.f405792v, nm4Var.f405792v) && oy0.f.a(this.f405793w, nm4Var.f405793w) && oy0.f.a(this.f405794x, nm4Var.f405794x) && oy0.f.a(this.f405795y, nm4Var.f405795y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405777d);
            om4 om4Var = this.f405778e;
            if (om4Var != null) {
                aVar.i(2, om4Var.computeSize());
                this.f405778e.writeFields(aVar);
            }
            aVar.e(3, this.f405779f);
            String str = this.f405780g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f405781h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f405782i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f405783m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f405784n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f405785o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f405786p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f405787q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f405788r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            aVar.e(13, this.f405789s);
            String str10 = this.f405790t;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            String str11 = this.f405791u;
            if (str11 != null) {
                aVar.j(15, str11);
            }
            String str12 = this.f405792v;
            if (str12 != null) {
                aVar.j(16, str12);
            }
            String str13 = this.f405793w;
            if (str13 != null) {
                aVar.j(17, str13);
            }
            String str14 = this.f405794x;
            if (str14 != null) {
                aVar.j(18, str14);
            }
            String str15 = this.f405795y;
            if (str15 != null) {
                aVar.j(19, str15);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405777d) + 0;
            om4 om4Var2 = this.f405778e;
            if (om4Var2 != null) {
                iE += gl5.a.i(2, om4Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(3, this.f405779f);
            String str16 = this.f405780g;
            if (str16 != null) {
                iE2 += gl5.a.j(4, str16);
            }
            String str17 = this.f405781h;
            if (str17 != null) {
                iE2 += gl5.a.j(5, str17);
            }
            String str18 = this.f405782i;
            if (str18 != null) {
                iE2 += gl5.a.j(6, str18);
            }
            String str19 = this.f405783m;
            if (str19 != null) {
                iE2 += gl5.a.j(7, str19);
            }
            String str20 = this.f405784n;
            if (str20 != null) {
                iE2 += gl5.a.j(8, str20);
            }
            String str21 = this.f405785o;
            if (str21 != null) {
                iE2 += gl5.a.j(9, str21);
            }
            String str22 = this.f405786p;
            if (str22 != null) {
                iE2 += gl5.a.j(10, str22);
            }
            String str23 = this.f405787q;
            if (str23 != null) {
                iE2 += gl5.a.j(11, str23);
            }
            String str24 = this.f405788r;
            if (str24 != null) {
                iE2 += gl5.a.j(12, str24);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f405789s);
            String str25 = this.f405790t;
            if (str25 != null) {
                iE3 += gl5.a.j(14, str25);
            }
            String str26 = this.f405791u;
            if (str26 != null) {
                iE3 += gl5.a.j(15, str26);
            }
            String str27 = this.f405792v;
            if (str27 != null) {
                iE3 += gl5.a.j(16, str27);
            }
            String str28 = this.f405793w;
            if (str28 != null) {
                iE3 += gl5.a.j(17, str28);
            }
            String str29 = this.f405794x;
            if (str29 != null) {
                iE3 += gl5.a.j(18, str29);
            }
            String str30 = this.f405795y;
            return str30 != null ? iE3 + gl5.a.j(19, str30) : iE3;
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
        nm4 nm4Var = (nm4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nm4Var.f405777d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    om4 om4Var3 = new om4();
                    if (bArr != null && bArr.length > 0) {
                        om4Var3.parseFrom(bArr);
                    }
                    nm4Var.f405778e = om4Var3;
                }
                return 0;
            case 3:
                nm4Var.f405779f = aVar3.g(iIntValue);
                return 0;
            case 4:
                nm4Var.f405780g = aVar3.k(iIntValue);
                return 0;
            case 5:
                nm4Var.f405781h = aVar3.k(iIntValue);
                return 0;
            case 6:
                nm4Var.f405782i = aVar3.k(iIntValue);
                return 0;
            case 7:
                nm4Var.f405783m = aVar3.k(iIntValue);
                return 0;
            case 8:
                nm4Var.f405784n = aVar3.k(iIntValue);
                return 0;
            case 9:
                nm4Var.f405785o = aVar3.k(iIntValue);
                return 0;
            case 10:
                nm4Var.f405786p = aVar3.k(iIntValue);
                return 0;
            case 11:
                nm4Var.f405787q = aVar3.k(iIntValue);
                return 0;
            case 12:
                nm4Var.f405788r = aVar3.k(iIntValue);
                return 0;
            case 13:
                nm4Var.f405789s = aVar3.g(iIntValue);
                return 0;
            case 14:
                nm4Var.f405790t = aVar3.k(iIntValue);
                return 0;
            case 15:
                nm4Var.f405791u = aVar3.k(iIntValue);
                return 0;
            case 16:
                nm4Var.f405792v = aVar3.k(iIntValue);
                return 0;
            case 17:
                nm4Var.f405793w = aVar3.k(iIntValue);
                return 0;
            case 18:
                nm4Var.f405794x = aVar3.k(iIntValue);
                return 0;
            case 19:
                nm4Var.f405795y = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
