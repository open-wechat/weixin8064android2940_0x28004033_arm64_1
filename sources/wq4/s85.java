package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409684d;

    /* renamed from: e, reason: collision with root package name */
    public int f409685e;

    /* renamed from: f, reason: collision with root package name */
    public String f409686f;

    /* renamed from: g, reason: collision with root package name */
    public String f409687g;

    /* renamed from: h, reason: collision with root package name */
    public String f409688h;

    /* renamed from: i, reason: collision with root package name */
    public String f409689i;

    /* renamed from: m, reason: collision with root package name */
    public String f409690m;

    /* renamed from: n, reason: collision with root package name */
    public String f409691n;

    /* renamed from: o, reason: collision with root package name */
    public String f409692o;

    /* renamed from: p, reason: collision with root package name */
    public double f409693p;

    /* renamed from: q, reason: collision with root package name */
    public String f409694q;

    /* renamed from: r, reason: collision with root package name */
    public String f409695r;

    /* renamed from: s, reason: collision with root package name */
    public ck3 f409696s;

    /* renamed from: t, reason: collision with root package name */
    public String f409697t;

    /* renamed from: u, reason: collision with root package name */
    public String f409698u;

    /* renamed from: v, reason: collision with root package name */
    public String f409699v;

    /* renamed from: w, reason: collision with root package name */
    public String f409700w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s85)) {
            return false;
        }
        s85 s85Var = (s85) fVar;
        return oy0.f.a(Integer.valueOf(this.f409684d), Integer.valueOf(s85Var.f409684d)) && oy0.f.a(Integer.valueOf(this.f409685e), Integer.valueOf(s85Var.f409685e)) && oy0.f.a(this.f409686f, s85Var.f409686f) && oy0.f.a(this.f409687g, s85Var.f409687g) && oy0.f.a(this.f409688h, s85Var.f409688h) && oy0.f.a(this.f409689i, s85Var.f409689i) && oy0.f.a(this.f409690m, s85Var.f409690m) && oy0.f.a(this.f409691n, s85Var.f409691n) && oy0.f.a(this.f409692o, s85Var.f409692o) && oy0.f.a(Double.valueOf(this.f409693p), Double.valueOf(s85Var.f409693p)) && oy0.f.a(this.f409694q, s85Var.f409694q) && oy0.f.a(this.f409695r, s85Var.f409695r) && oy0.f.a(this.f409696s, s85Var.f409696s) && oy0.f.a(this.f409697t, s85Var.f409697t) && oy0.f.a(this.f409698u, s85Var.f409698u) && oy0.f.a(this.f409699v, s85Var.f409699v) && oy0.f.a(this.f409700w, s85Var.f409700w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409684d);
            aVar.e(2, this.f409685e);
            String str = this.f409686f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f409687g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f409688h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f409689i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f409690m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f409691n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f409692o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.c(10, this.f409693p);
            String str8 = this.f409694q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f409695r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            ck3 ck3Var = this.f409696s;
            if (ck3Var != null) {
                aVar.i(14, ck3Var.computeSize());
                this.f409696s.writeFields(aVar);
            }
            String str10 = this.f409697t;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            String str11 = this.f409698u;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            String str12 = this.f409699v;
            if (str12 != null) {
                aVar.j(17, str12);
            }
            String str13 = this.f409700w;
            if (str13 != null) {
                aVar.j(18, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409684d) + 0 + gl5.a.e(2, this.f409685e);
            String str14 = this.f409686f;
            if (str14 != null) {
                iE += gl5.a.j(3, str14);
            }
            String str15 = this.f409687g;
            if (str15 != null) {
                iE += gl5.a.j(4, str15);
            }
            String str16 = this.f409688h;
            if (str16 != null) {
                iE += gl5.a.j(5, str16);
            }
            String str17 = this.f409689i;
            if (str17 != null) {
                iE += gl5.a.j(6, str17);
            }
            String str18 = this.f409690m;
            if (str18 != null) {
                iE += gl5.a.j(7, str18);
            }
            String str19 = this.f409691n;
            if (str19 != null) {
                iE += gl5.a.j(8, str19);
            }
            String str20 = this.f409692o;
            if (str20 != null) {
                iE += gl5.a.j(9, str20);
            }
            int iC = iE + gl5.a.c(10, this.f409693p);
            String str21 = this.f409694q;
            if (str21 != null) {
                iC += gl5.a.j(11, str21);
            }
            String str22 = this.f409695r;
            if (str22 != null) {
                iC += gl5.a.j(12, str22);
            }
            ck3 ck3Var2 = this.f409696s;
            if (ck3Var2 != null) {
                iC += gl5.a.i(14, ck3Var2.computeSize());
            }
            String str23 = this.f409697t;
            if (str23 != null) {
                iC += gl5.a.j(15, str23);
            }
            String str24 = this.f409698u;
            if (str24 != null) {
                iC += gl5.a.j(16, str24);
            }
            String str25 = this.f409699v;
            if (str25 != null) {
                iC += gl5.a.j(17, str25);
            }
            String str26 = this.f409700w;
            return str26 != null ? iC + gl5.a.j(18, str26) : iC;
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
        s85 s85Var = (s85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s85Var.f409684d = aVar3.g(iIntValue);
                return 0;
            case 2:
                s85Var.f409685e = aVar3.g(iIntValue);
                return 0;
            case 3:
                s85Var.f409686f = aVar3.k(iIntValue);
                return 0;
            case 4:
                s85Var.f409687g = aVar3.k(iIntValue);
                return 0;
            case 5:
                s85Var.f409688h = aVar3.k(iIntValue);
                return 0;
            case 6:
                s85Var.f409689i = aVar3.k(iIntValue);
                return 0;
            case 7:
                s85Var.f409690m = aVar3.k(iIntValue);
                return 0;
            case 8:
                s85Var.f409691n = aVar3.k(iIntValue);
                return 0;
            case 9:
                s85Var.f409692o = aVar3.k(iIntValue);
                return 0;
            case 10:
                s85Var.f409693p = aVar3.e(iIntValue);
                return 0;
            case 11:
                s85Var.f409694q = aVar3.k(iIntValue);
                return 0;
            case 12:
                s85Var.f409695r = aVar3.k(iIntValue);
                return 0;
            case 13:
            default:
                return -1;
            case 14:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ck3 ck3Var3 = new ck3();
                    if (bArr != null && bArr.length > 0) {
                        ck3Var3.parseFrom(bArr);
                    }
                    s85Var.f409696s = ck3Var3;
                }
                return 0;
            case 15:
                s85Var.f409697t = aVar3.k(iIntValue);
                return 0;
            case 16:
                s85Var.f409698u = aVar3.k(iIntValue);
                return 0;
            case 17:
                s85Var.f409699v = aVar3.k(iIntValue);
                return 0;
            case 18:
                s85Var.f409700w = aVar3.k(iIntValue);
                return 0;
        }
    }
}
