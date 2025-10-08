package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class no4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f405863d;

    /* renamed from: e */
    public String f405864e;

    /* renamed from: f */
    public String f405865f;

    /* renamed from: g */
    public String f405866g;

    /* renamed from: h */
    public String f405867h;

    /* renamed from: i */
    public String f405868i;

    /* renamed from: m */
    public String f405869m;

    /* renamed from: n */
    public String f405870n;

    /* renamed from: o */
    public int f405871o;

    /* renamed from: p */
    public ho4 f405872p;

    /* renamed from: q */
    public String f405873q;

    /* renamed from: r */
    public so4 f405874r;

    /* renamed from: s */
    public String f405875s;

    /* renamed from: t */
    public int f405876t;

    /* renamed from: u */
    public String f405877u;

    /* renamed from: v */
    public int f405878v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof no4)) {
            return false;
        }
        no4 no4Var = (no4) fVar;
        return oy0.f.a(this.f405863d, no4Var.f405863d) && oy0.f.a(this.f405864e, no4Var.f405864e) && oy0.f.a(this.f405865f, no4Var.f405865f) && oy0.f.a(this.f405866g, no4Var.f405866g) && oy0.f.a(this.f405867h, no4Var.f405867h) && oy0.f.a(this.f405868i, no4Var.f405868i) && oy0.f.a(this.f405869m, no4Var.f405869m) && oy0.f.a(this.f405870n, no4Var.f405870n) && oy0.f.a(Integer.valueOf(this.f405871o), Integer.valueOf(no4Var.f405871o)) && oy0.f.a(this.f405872p, no4Var.f405872p) && oy0.f.a(this.f405873q, no4Var.f405873q) && oy0.f.a(this.f405874r, no4Var.f405874r) && oy0.f.a(this.f405875s, no4Var.f405875s) && oy0.f.a(Integer.valueOf(this.f405876t), Integer.valueOf(no4Var.f405876t)) && oy0.f.a(this.f405877u, no4Var.f405877u) && oy0.f.a(Integer.valueOf(this.f405878v), Integer.valueOf(no4Var.f405878v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405863d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405864e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405865f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405866g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f405867h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f405868i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f405869m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f405870n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            aVar.e(9, this.f405871o);
            ho4 ho4Var = this.f405872p;
            if (ho4Var != null) {
                aVar.i(10, ho4Var.computeSize());
                this.f405872p.writeFields(aVar);
            }
            String str9 = this.f405873q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            so4 so4Var = this.f405874r;
            if (so4Var != null) {
                aVar.i(12, so4Var.computeSize());
                this.f405874r.writeFields(aVar);
            }
            String str10 = this.f405875s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            aVar.e(15, this.f405876t);
            String str11 = this.f405877u;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            aVar.e(17, this.f405878v);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f405863d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f405864e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f405865f;
            if (str14 != null) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f405866g;
            if (str15 != null) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f405867h;
            if (str16 != null) {
                iJ += gl5.a.j(5, str16);
            }
            String str17 = this.f405868i;
            if (str17 != null) {
                iJ += gl5.a.j(6, str17);
            }
            String str18 = this.f405869m;
            if (str18 != null) {
                iJ += gl5.a.j(7, str18);
            }
            String str19 = this.f405870n;
            if (str19 != null) {
                iJ += gl5.a.j(8, str19);
            }
            int iE = iJ + gl5.a.e(9, this.f405871o);
            ho4 ho4Var2 = this.f405872p;
            if (ho4Var2 != null) {
                iE += gl5.a.i(10, ho4Var2.computeSize());
            }
            String str20 = this.f405873q;
            if (str20 != null) {
                iE += gl5.a.j(11, str20);
            }
            so4 so4Var2 = this.f405874r;
            if (so4Var2 != null) {
                iE += gl5.a.i(12, so4Var2.computeSize());
            }
            String str21 = this.f405875s;
            if (str21 != null) {
                iE += gl5.a.j(13, str21);
            }
            int iE2 = iE + gl5.a.e(15, this.f405876t);
            String str22 = this.f405877u;
            if (str22 != null) {
                iE2 += gl5.a.j(16, str22);
            }
            return iE2 + gl5.a.e(17, this.f405878v);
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
        no4 no4Var = (no4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                no4Var.f405863d = aVar3.k(iIntValue);
                return 0;
            case 2:
                no4Var.f405864e = aVar3.k(iIntValue);
                return 0;
            case 3:
                no4Var.f405865f = aVar3.k(iIntValue);
                return 0;
            case 4:
                no4Var.f405866g = aVar3.k(iIntValue);
                return 0;
            case 5:
                no4Var.f405867h = aVar3.k(iIntValue);
                return 0;
            case 6:
                no4Var.f405868i = aVar3.k(iIntValue);
                return 0;
            case 7:
                no4Var.f405869m = aVar3.k(iIntValue);
                return 0;
            case 8:
                no4Var.f405870n = aVar3.k(iIntValue);
                return 0;
            case 9:
                no4Var.f405871o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ho4 ho4Var3 = new ho4();
                    if (bArr != null && bArr.length > 0) {
                        ho4Var3.parseFrom(bArr);
                    }
                    no4Var.f405872p = ho4Var3;
                }
                return 0;
            case 11:
                no4Var.f405873q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    so4 so4Var3 = new so4();
                    if (bArr2 != null && bArr2.length > 0) {
                        so4Var3.parseFrom(bArr2);
                    }
                    no4Var.f405874r = so4Var3;
                }
                return 0;
            case 13:
                no4Var.f405875s = aVar3.k(iIntValue);
                return 0;
            case 14:
            default:
                return -1;
            case 15:
                no4Var.f405876t = aVar3.g(iIntValue);
                return 0;
            case 16:
                no4Var.f405877u = aVar3.k(iIntValue);
                return 0;
            case 17:
                no4Var.f405878v = aVar3.g(iIntValue);
                return 0;
        }
    }
}
