package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class go4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400107d;

    /* renamed from: e */
    public String f400108e;

    /* renamed from: f */
    public int f400109f;

    /* renamed from: g */
    public String f400110g;

    /* renamed from: h */
    public String f400111h;

    /* renamed from: i */
    public String f400112i;

    /* renamed from: m */
    public int f400113m;

    /* renamed from: n */
    public String f400114n;

    /* renamed from: o */
    public String f400115o;

    /* renamed from: p */
    public String f400116p;

    /* renamed from: q */
    public String f400117q;

    /* renamed from: r */
    public ho4 f400118r;

    /* renamed from: s */
    public String f400119s;

    /* renamed from: t */
    public String f400120t;

    /* renamed from: u */
    public int f400121u;

    /* renamed from: v */
    public String f400122v;

    /* renamed from: w */
    public String f400123w;

    /* renamed from: x */
    public long f400124x;

    /* renamed from: y */
    public long f400125y;

    /* renamed from: z */
    public int f400126z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof go4)) {
            return false;
        }
        go4 go4Var = (go4) fVar;
        return oy0.f.a(this.f400107d, go4Var.f400107d) && oy0.f.a(this.f400108e, go4Var.f400108e) && oy0.f.a(Integer.valueOf(this.f400109f), Integer.valueOf(go4Var.f400109f)) && oy0.f.a(this.f400110g, go4Var.f400110g) && oy0.f.a(this.f400111h, go4Var.f400111h) && oy0.f.a(this.f400112i, go4Var.f400112i) && oy0.f.a(Integer.valueOf(this.f400113m), Integer.valueOf(go4Var.f400113m)) && oy0.f.a(this.f400114n, go4Var.f400114n) && oy0.f.a(this.f400115o, go4Var.f400115o) && oy0.f.a(this.f400116p, go4Var.f400116p) && oy0.f.a(this.f400117q, go4Var.f400117q) && oy0.f.a(this.f400118r, go4Var.f400118r) && oy0.f.a(this.f400119s, go4Var.f400119s) && oy0.f.a(this.f400120t, go4Var.f400120t) && oy0.f.a(Integer.valueOf(this.f400121u), Integer.valueOf(go4Var.f400121u)) && oy0.f.a(this.f400122v, go4Var.f400122v) && oy0.f.a(this.f400123w, go4Var.f400123w) && oy0.f.a(Long.valueOf(this.f400124x), Long.valueOf(go4Var.f400124x)) && oy0.f.a(Long.valueOf(this.f400125y), Long.valueOf(go4Var.f400125y)) && oy0.f.a(Integer.valueOf(this.f400126z), Integer.valueOf(go4Var.f400126z));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400107d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400108e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f400109f);
            String str3 = this.f400110g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f400111h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f400112i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f400113m);
            String str6 = this.f400114n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f400115o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f400116p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f400117q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            ho4 ho4Var = this.f400118r;
            if (ho4Var != null) {
                aVar.i(12, ho4Var.computeSize());
                this.f400118r.writeFields(aVar);
            }
            String str10 = this.f400119s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f400120t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            aVar.e(15, this.f400121u);
            String str12 = this.f400122v;
            if (str12 != null) {
                aVar.j(16, str12);
            }
            String str13 = this.f400123w;
            if (str13 != null) {
                aVar.j(17, str13);
            }
            aVar.h(18, this.f400124x);
            aVar.h(21, this.f400125y);
            aVar.e(22, this.f400126z);
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f400107d;
            int iJ = str14 != null ? gl5.a.j(1, str14) + 0 : 0;
            String str15 = this.f400108e;
            if (str15 != null) {
                iJ += gl5.a.j(2, str15);
            }
            int iE = iJ + gl5.a.e(3, this.f400109f);
            String str16 = this.f400110g;
            if (str16 != null) {
                iE += gl5.a.j(4, str16);
            }
            String str17 = this.f400111h;
            if (str17 != null) {
                iE += gl5.a.j(5, str17);
            }
            String str18 = this.f400112i;
            if (str18 != null) {
                iE += gl5.a.j(6, str18);
            }
            int iE2 = iE + gl5.a.e(7, this.f400113m);
            String str19 = this.f400114n;
            if (str19 != null) {
                iE2 += gl5.a.j(8, str19);
            }
            String str20 = this.f400115o;
            if (str20 != null) {
                iE2 += gl5.a.j(9, str20);
            }
            String str21 = this.f400116p;
            if (str21 != null) {
                iE2 += gl5.a.j(10, str21);
            }
            String str22 = this.f400117q;
            if (str22 != null) {
                iE2 += gl5.a.j(11, str22);
            }
            ho4 ho4Var2 = this.f400118r;
            if (ho4Var2 != null) {
                iE2 += gl5.a.i(12, ho4Var2.computeSize());
            }
            String str23 = this.f400119s;
            if (str23 != null) {
                iE2 += gl5.a.j(13, str23);
            }
            String str24 = this.f400120t;
            if (str24 != null) {
                iE2 += gl5.a.j(14, str24);
            }
            int iE3 = iE2 + gl5.a.e(15, this.f400121u);
            String str25 = this.f400122v;
            if (str25 != null) {
                iE3 += gl5.a.j(16, str25);
            }
            String str26 = this.f400123w;
            if (str26 != null) {
                iE3 += gl5.a.j(17, str26);
            }
            return iE3 + gl5.a.h(18, this.f400124x) + gl5.a.h(21, this.f400125y) + gl5.a.e(22, this.f400126z);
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
        go4 go4Var = (go4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                go4Var.f400107d = aVar3.k(iIntValue);
                return 0;
            case 2:
                go4Var.f400108e = aVar3.k(iIntValue);
                return 0;
            case 3:
                go4Var.f400109f = aVar3.g(iIntValue);
                return 0;
            case 4:
                go4Var.f400110g = aVar3.k(iIntValue);
                return 0;
            case 5:
                go4Var.f400111h = aVar3.k(iIntValue);
                return 0;
            case 6:
                go4Var.f400112i = aVar3.k(iIntValue);
                return 0;
            case 7:
                go4Var.f400113m = aVar3.g(iIntValue);
                return 0;
            case 8:
                go4Var.f400114n = aVar3.k(iIntValue);
                return 0;
            case 9:
                go4Var.f400115o = aVar3.k(iIntValue);
                return 0;
            case 10:
                go4Var.f400116p = aVar3.k(iIntValue);
                return 0;
            case 11:
                go4Var.f400117q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ho4 ho4Var3 = new ho4();
                    if (bArr != null && bArr.length > 0) {
                        ho4Var3.parseFrom(bArr);
                    }
                    go4Var.f400118r = ho4Var3;
                }
                return 0;
            case 13:
                go4Var.f400119s = aVar3.k(iIntValue);
                return 0;
            case 14:
                go4Var.f400120t = aVar3.k(iIntValue);
                return 0;
            case 15:
                go4Var.f400121u = aVar3.g(iIntValue);
                return 0;
            case 16:
                go4Var.f400122v = aVar3.k(iIntValue);
                return 0;
            case 17:
                go4Var.f400123w = aVar3.k(iIntValue);
                return 0;
            case 18:
                go4Var.f400124x = aVar3.i(iIntValue);
                return 0;
            case 19:
            case 20:
            default:
                return -1;
            case 21:
                go4Var.f400125y = aVar3.i(iIntValue);
                return 0;
            case 22:
                go4Var.f400126z = aVar3.g(iIntValue);
                return 0;
        }
    }
}
