package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class nn5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405833d;

    /* renamed from: e, reason: collision with root package name */
    public String f405834e;

    /* renamed from: f, reason: collision with root package name */
    public String f405835f;

    /* renamed from: g, reason: collision with root package name */
    public String f405836g;

    /* renamed from: h, reason: collision with root package name */
    public String f405837h;

    /* renamed from: i, reason: collision with root package name */
    public int f405838i;

    /* renamed from: m, reason: collision with root package name */
    public int f405839m;

    /* renamed from: n, reason: collision with root package name */
    public int f405840n;

    /* renamed from: o, reason: collision with root package name */
    public int f405841o;

    /* renamed from: p, reason: collision with root package name */
    public String f405842p;

    /* renamed from: q, reason: collision with root package name */
    public String f405843q;

    /* renamed from: r, reason: collision with root package name */
    public String f405844r;

    /* renamed from: s, reason: collision with root package name */
    public int f405845s;

    /* renamed from: t, reason: collision with root package name */
    public String f405846t;

    /* renamed from: u, reason: collision with root package name */
    public int f405847u;

    /* renamed from: v, reason: collision with root package name */
    public String f405848v;

    /* renamed from: w, reason: collision with root package name */
    public String f405849w;

    /* renamed from: x, reason: collision with root package name */
    public String f405850x;

    /* renamed from: y, reason: collision with root package name */
    public String f405851y;

    /* renamed from: z, reason: collision with root package name */
    public String f405852z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nn5)) {
            return false;
        }
        nn5 nn5Var = (nn5) fVar;
        return oy0.f.a(this.BaseRequest, nn5Var.BaseRequest) && oy0.f.a(this.f405833d, nn5Var.f405833d) && oy0.f.a(this.f405834e, nn5Var.f405834e) && oy0.f.a(this.f405835f, nn5Var.f405835f) && oy0.f.a(this.f405836g, nn5Var.f405836g) && oy0.f.a(this.f405837h, nn5Var.f405837h) && oy0.f.a(Integer.valueOf(this.f405838i), Integer.valueOf(nn5Var.f405838i)) && oy0.f.a(Integer.valueOf(this.f405839m), Integer.valueOf(nn5Var.f405839m)) && oy0.f.a(Integer.valueOf(this.f405840n), Integer.valueOf(nn5Var.f405840n)) && oy0.f.a(Integer.valueOf(this.f405841o), Integer.valueOf(nn5Var.f405841o)) && oy0.f.a(this.f405842p, nn5Var.f405842p) && oy0.f.a(this.f405843q, nn5Var.f405843q) && oy0.f.a(this.f405844r, nn5Var.f405844r) && oy0.f.a(Integer.valueOf(this.f405845s), Integer.valueOf(nn5Var.f405845s)) && oy0.f.a(this.f405846t, nn5Var.f405846t) && oy0.f.a(Integer.valueOf(this.f405847u), Integer.valueOf(nn5Var.f405847u)) && oy0.f.a(this.f405848v, nn5Var.f405848v) && oy0.f.a(this.f405849w, nn5Var.f405849w) && oy0.f.a(this.f405850x, nn5Var.f405850x) && oy0.f.a(this.f405851y, nn5Var.f405851y) && oy0.f.a(this.f405852z, nn5Var.f405852z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f405833d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f405834e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405835f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f405836g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f405837h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f405838i);
            aVar.e(8, this.f405839m);
            aVar.e(9, this.f405840n);
            aVar.e(10, this.f405841o);
            String str6 = this.f405842p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f405843q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f405844r;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.e(14, this.f405845s);
            String str9 = this.f405846t;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            aVar.e(16, this.f405847u);
            String str10 = this.f405848v;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            String str11 = this.f405849w;
            if (str11 != null) {
                aVar.j(18, str11);
            }
            String str12 = this.f405850x;
            if (str12 != null) {
                aVar.j(19, str12);
            }
            String str13 = this.f405851y;
            if (str13 != null) {
                aVar.j(20, str13);
            }
            String str14 = this.f405852z;
            if (str14 != null) {
                aVar.j(21, str14);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str15 = this.f405833d;
            if (str15 != null) {
                i17 += gl5.a.j(2, str15);
            }
            String str16 = this.f405834e;
            if (str16 != null) {
                i17 += gl5.a.j(3, str16);
            }
            String str17 = this.f405835f;
            if (str17 != null) {
                i17 += gl5.a.j(4, str17);
            }
            String str18 = this.f405836g;
            if (str18 != null) {
                i17 += gl5.a.j(5, str18);
            }
            String str19 = this.f405837h;
            if (str19 != null) {
                i17 += gl5.a.j(6, str19);
            }
            int iE = i17 + gl5.a.e(7, this.f405838i) + gl5.a.e(8, this.f405839m) + gl5.a.e(9, this.f405840n) + gl5.a.e(10, this.f405841o);
            String str20 = this.f405842p;
            if (str20 != null) {
                iE += gl5.a.j(11, str20);
            }
            String str21 = this.f405843q;
            if (str21 != null) {
                iE += gl5.a.j(12, str21);
            }
            String str22 = this.f405844r;
            if (str22 != null) {
                iE += gl5.a.j(13, str22);
            }
            int iE2 = iE + gl5.a.e(14, this.f405845s);
            String str23 = this.f405846t;
            if (str23 != null) {
                iE2 += gl5.a.j(15, str23);
            }
            int iE3 = iE2 + gl5.a.e(16, this.f405847u);
            String str24 = this.f405848v;
            if (str24 != null) {
                iE3 += gl5.a.j(17, str24);
            }
            String str25 = this.f405849w;
            if (str25 != null) {
                iE3 += gl5.a.j(18, str25);
            }
            String str26 = this.f405850x;
            if (str26 != null) {
                iE3 += gl5.a.j(19, str26);
            }
            String str27 = this.f405851y;
            if (str27 != null) {
                iE3 += gl5.a.j(20, str27);
            }
            String str28 = this.f405852z;
            return str28 != null ? iE3 + gl5.a.j(21, str28) : iE3;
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
        nn5 nn5Var = (nn5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    nn5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                nn5Var.f405833d = aVar3.k(iIntValue);
                return 0;
            case 3:
                nn5Var.f405834e = aVar3.k(iIntValue);
                return 0;
            case 4:
                nn5Var.f405835f = aVar3.k(iIntValue);
                return 0;
            case 5:
                nn5Var.f405836g = aVar3.k(iIntValue);
                return 0;
            case 6:
                nn5Var.f405837h = aVar3.k(iIntValue);
                return 0;
            case 7:
                nn5Var.f405838i = aVar3.g(iIntValue);
                return 0;
            case 8:
                nn5Var.f405839m = aVar3.g(iIntValue);
                return 0;
            case 9:
                nn5Var.f405840n = aVar3.g(iIntValue);
                return 0;
            case 10:
                nn5Var.f405841o = aVar3.g(iIntValue);
                return 0;
            case 11:
                nn5Var.f405842p = aVar3.k(iIntValue);
                return 0;
            case 12:
                nn5Var.f405843q = aVar3.k(iIntValue);
                return 0;
            case 13:
                nn5Var.f405844r = aVar3.k(iIntValue);
                return 0;
            case 14:
                nn5Var.f405845s = aVar3.g(iIntValue);
                return 0;
            case 15:
                nn5Var.f405846t = aVar3.k(iIntValue);
                return 0;
            case 16:
                nn5Var.f405847u = aVar3.g(iIntValue);
                return 0;
            case 17:
                nn5Var.f405848v = aVar3.k(iIntValue);
                return 0;
            case 18:
                nn5Var.f405849w = aVar3.k(iIntValue);
                return 0;
            case 19:
                nn5Var.f405850x = aVar3.k(iIntValue);
                return 0;
            case 20:
                nn5Var.f405851y = aVar3.k(iIntValue);
                return 0;
            case 21:
                nn5Var.f405852z = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
