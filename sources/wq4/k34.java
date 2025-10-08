package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402845d;

    /* renamed from: e, reason: collision with root package name */
    public String f402846e;

    /* renamed from: f, reason: collision with root package name */
    public String f402847f;

    /* renamed from: g, reason: collision with root package name */
    public int f402848g;

    /* renamed from: h, reason: collision with root package name */
    public String f402849h;

    /* renamed from: i, reason: collision with root package name */
    public String f402850i;

    /* renamed from: m, reason: collision with root package name */
    public String f402851m;

    /* renamed from: n, reason: collision with root package name */
    public int f402852n;

    /* renamed from: o, reason: collision with root package name */
    public String f402853o;

    /* renamed from: p, reason: collision with root package name */
    public qj0 f402854p;

    /* renamed from: q, reason: collision with root package name */
    public int f402855q;

    /* renamed from: r, reason: collision with root package name */
    public int f402856r;

    /* renamed from: s, reason: collision with root package name */
    public String f402857s;

    /* renamed from: t, reason: collision with root package name */
    public fy5 f402858t;

    /* renamed from: u, reason: collision with root package name */
    public String f402859u;

    /* renamed from: v, reason: collision with root package name */
    public String f402860v;

    /* renamed from: w, reason: collision with root package name */
    public i70 f402861w;

    /* renamed from: x, reason: collision with root package name */
    public String f402862x;

    /* renamed from: y, reason: collision with root package name */
    public String f402863y;

    /* renamed from: z, reason: collision with root package name */
    public String f402864z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k34)) {
            return false;
        }
        k34 k34Var = (k34) fVar;
        return oy0.f.a(this.f402845d, k34Var.f402845d) && oy0.f.a(this.f402846e, k34Var.f402846e) && oy0.f.a(this.f402847f, k34Var.f402847f) && oy0.f.a(Integer.valueOf(this.f402848g), Integer.valueOf(k34Var.f402848g)) && oy0.f.a(this.f402849h, k34Var.f402849h) && oy0.f.a(this.f402850i, k34Var.f402850i) && oy0.f.a(this.f402851m, k34Var.f402851m) && oy0.f.a(Integer.valueOf(this.f402852n), Integer.valueOf(k34Var.f402852n)) && oy0.f.a(this.f402853o, k34Var.f402853o) && oy0.f.a(this.f402854p, k34Var.f402854p) && oy0.f.a(Integer.valueOf(this.f402855q), Integer.valueOf(k34Var.f402855q)) && oy0.f.a(Integer.valueOf(this.f402856r), Integer.valueOf(k34Var.f402856r)) && oy0.f.a(this.f402857s, k34Var.f402857s) && oy0.f.a(this.f402858t, k34Var.f402858t) && oy0.f.a(this.f402859u, k34Var.f402859u) && oy0.f.a(this.f402860v, k34Var.f402860v) && oy0.f.a(this.f402861w, k34Var.f402861w) && oy0.f.a(this.f402862x, k34Var.f402862x) && oy0.f.a(this.f402863y, k34Var.f402863y) && oy0.f.a(this.f402864z, k34Var.f402864z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402845d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402846e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402847f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f402848g);
            String str4 = this.f402849h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f402850i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f402851m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f402852n);
            String str7 = this.f402853o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            qj0 qj0Var = this.f402854p;
            if (qj0Var != null) {
                aVar.i(10, qj0Var.computeSize());
                this.f402854p.writeFields(aVar);
            }
            aVar.e(11, this.f402855q);
            aVar.e(12, this.f402856r);
            String str8 = this.f402857s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            fy5 fy5Var = this.f402858t;
            if (fy5Var != null) {
                aVar.i(14, fy5Var.computeSize());
                this.f402858t.writeFields(aVar);
            }
            String str9 = this.f402859u;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            String str10 = this.f402860v;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            i70 i70Var = this.f402861w;
            if (i70Var != null) {
                aVar.i(17, i70Var.computeSize());
                this.f402861w.writeFields(aVar);
            }
            String str11 = this.f402862x;
            if (str11 != null) {
                aVar.j(20, str11);
            }
            String str12 = this.f402863y;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            String str13 = this.f402864z;
            if (str13 != null) {
                aVar.j(22, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f402845d;
            int iJ = str14 != null ? gl5.a.j(1, str14) + 0 : 0;
            String str15 = this.f402846e;
            if (str15 != null) {
                iJ += gl5.a.j(2, str15);
            }
            String str16 = this.f402847f;
            if (str16 != null) {
                iJ += gl5.a.j(3, str16);
            }
            int iE = iJ + gl5.a.e(4, this.f402848g);
            String str17 = this.f402849h;
            if (str17 != null) {
                iE += gl5.a.j(5, str17);
            }
            String str18 = this.f402850i;
            if (str18 != null) {
                iE += gl5.a.j(6, str18);
            }
            String str19 = this.f402851m;
            if (str19 != null) {
                iE += gl5.a.j(7, str19);
            }
            int iE2 = iE + gl5.a.e(8, this.f402852n);
            String str20 = this.f402853o;
            if (str20 != null) {
                iE2 += gl5.a.j(9, str20);
            }
            qj0 qj0Var2 = this.f402854p;
            if (qj0Var2 != null) {
                iE2 += gl5.a.i(10, qj0Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(11, this.f402855q) + gl5.a.e(12, this.f402856r);
            String str21 = this.f402857s;
            if (str21 != null) {
                iE3 += gl5.a.j(13, str21);
            }
            fy5 fy5Var2 = this.f402858t;
            if (fy5Var2 != null) {
                iE3 += gl5.a.i(14, fy5Var2.computeSize());
            }
            String str22 = this.f402859u;
            if (str22 != null) {
                iE3 += gl5.a.j(15, str22);
            }
            String str23 = this.f402860v;
            if (str23 != null) {
                iE3 += gl5.a.j(16, str23);
            }
            i70 i70Var2 = this.f402861w;
            if (i70Var2 != null) {
                iE3 += gl5.a.i(17, i70Var2.computeSize());
            }
            String str24 = this.f402862x;
            if (str24 != null) {
                iE3 += gl5.a.j(20, str24);
            }
            String str25 = this.f402863y;
            if (str25 != null) {
                iE3 += gl5.a.j(21, str25);
            }
            String str26 = this.f402864z;
            return str26 != null ? iE3 + gl5.a.j(22, str26) : iE3;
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
        k34 k34Var = (k34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k34Var.f402845d = aVar3.k(iIntValue);
                return 0;
            case 2:
                k34Var.f402846e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k34Var.f402847f = aVar3.k(iIntValue);
                return 0;
            case 4:
                k34Var.f402848g = aVar3.g(iIntValue);
                return 0;
            case 5:
                k34Var.f402849h = aVar3.k(iIntValue);
                return 0;
            case 6:
                k34Var.f402850i = aVar3.k(iIntValue);
                return 0;
            case 7:
                k34Var.f402851m = aVar3.k(iIntValue);
                return 0;
            case 8:
                k34Var.f402852n = aVar3.g(iIntValue);
                return 0;
            case 9:
                k34Var.f402853o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qj0 qj0Var3 = new qj0();
                    if (bArr != null && bArr.length > 0) {
                        qj0Var3.parseFrom(bArr);
                    }
                    k34Var.f402854p = qj0Var3;
                }
                return 0;
            case 11:
                k34Var.f402855q = aVar3.g(iIntValue);
                return 0;
            case 12:
                k34Var.f402856r = aVar3.g(iIntValue);
                return 0;
            case 13:
                k34Var.f402857s = aVar3.k(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fy5 fy5Var3 = new fy5();
                    if (bArr2 != null && bArr2.length > 0) {
                        fy5Var3.parseFrom(bArr2);
                    }
                    k34Var.f402858t = fy5Var3;
                }
                return 0;
            case 15:
                k34Var.f402859u = aVar3.k(iIntValue);
                return 0;
            case 16:
                k34Var.f402860v = aVar3.k(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    i70 i70Var3 = new i70();
                    if (bArr3 != null && bArr3.length > 0) {
                        i70Var3.parseFrom(bArr3);
                    }
                    k34Var.f402861w = i70Var3;
                }
                return 0;
            case 18:
            case 19:
            default:
                return -1;
            case 20:
                k34Var.f402862x = aVar3.k(iIntValue);
                return 0;
            case 21:
                k34Var.f402863y = aVar3.k(iIntValue);
                return 0;
            case 22:
                k34Var.f402864z = aVar3.k(iIntValue);
                return 0;
        }
    }
}
