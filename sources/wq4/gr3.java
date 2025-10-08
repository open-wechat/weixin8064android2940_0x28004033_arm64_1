package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gr3 extends df5 {
    public int A;
    public int B;

    /* renamed from: d, reason: collision with root package name */
    public String f400208d;

    /* renamed from: e, reason: collision with root package name */
    public String f400209e;

    /* renamed from: f, reason: collision with root package name */
    public int f400210f;

    /* renamed from: g, reason: collision with root package name */
    public String f400211g;

    /* renamed from: h, reason: collision with root package name */
    public String f400212h;

    /* renamed from: i, reason: collision with root package name */
    public int f400213i;

    /* renamed from: m, reason: collision with root package name */
    public int f400214m;

    /* renamed from: n, reason: collision with root package name */
    public int f400215n;

    /* renamed from: o, reason: collision with root package name */
    public String f400216o;

    /* renamed from: p, reason: collision with root package name */
    public String f400217p;

    /* renamed from: q, reason: collision with root package name */
    public String f400218q;

    /* renamed from: r, reason: collision with root package name */
    public int f400219r;

    /* renamed from: s, reason: collision with root package name */
    public String f400220s;

    /* renamed from: t, reason: collision with root package name */
    public String f400221t;

    /* renamed from: u, reason: collision with root package name */
    public String f400222u;

    /* renamed from: v, reason: collision with root package name */
    public int f400223v;

    /* renamed from: w, reason: collision with root package name */
    public int f400224w;

    /* renamed from: x, reason: collision with root package name */
    public int f400225x;

    /* renamed from: y, reason: collision with root package name */
    public int f400226y;

    /* renamed from: z, reason: collision with root package name */
    public long f400227z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gr3)) {
            return false;
        }
        gr3 gr3Var = (gr3) fVar;
        return oy0.f.a(this.BaseRequest, gr3Var.BaseRequest) && oy0.f.a(this.f400208d, gr3Var.f400208d) && oy0.f.a(this.f400209e, gr3Var.f400209e) && oy0.f.a(Integer.valueOf(this.f400210f), Integer.valueOf(gr3Var.f400210f)) && oy0.f.a(this.f400211g, gr3Var.f400211g) && oy0.f.a(this.f400212h, gr3Var.f400212h) && oy0.f.a(Integer.valueOf(this.f400213i), Integer.valueOf(gr3Var.f400213i)) && oy0.f.a(Integer.valueOf(this.f400214m), Integer.valueOf(gr3Var.f400214m)) && oy0.f.a(Integer.valueOf(this.f400215n), Integer.valueOf(gr3Var.f400215n)) && oy0.f.a(this.f400216o, gr3Var.f400216o) && oy0.f.a(this.f400217p, gr3Var.f400217p) && oy0.f.a(this.f400218q, gr3Var.f400218q) && oy0.f.a(Integer.valueOf(this.f400219r), Integer.valueOf(gr3Var.f400219r)) && oy0.f.a(this.f400220s, gr3Var.f400220s) && oy0.f.a(this.f400221t, gr3Var.f400221t) && oy0.f.a(this.f400222u, gr3Var.f400222u) && oy0.f.a(Integer.valueOf(this.f400223v), Integer.valueOf(gr3Var.f400223v)) && oy0.f.a(Integer.valueOf(this.f400224w), Integer.valueOf(gr3Var.f400224w)) && oy0.f.a(Integer.valueOf(this.f400225x), Integer.valueOf(gr3Var.f400225x)) && oy0.f.a(Integer.valueOf(this.f400226y), Integer.valueOf(gr3Var.f400226y)) && oy0.f.a(Long.valueOf(this.f400227z), Long.valueOf(gr3Var.f400227z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(gr3Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(gr3Var.B));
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
            String str = this.f400208d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400209e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f400210f);
            String str3 = this.f400211g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f400212h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f400213i);
            aVar.e(8, this.f400214m);
            aVar.e(9, this.f400215n);
            String str5 = this.f400216o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f400217p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f400218q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            aVar.e(13, this.f400219r);
            String str8 = this.f400220s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f400221t;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            String str10 = this.f400222u;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            aVar.e(17, this.f400223v);
            aVar.e(18, this.f400224w);
            aVar.e(19, this.f400225x);
            aVar.e(20, this.f400226y);
            aVar.h(21, this.f400227z);
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str11 = this.f400208d;
            if (str11 != null) {
                i17 += gl5.a.j(2, str11);
            }
            String str12 = this.f400209e;
            if (str12 != null) {
                i17 += gl5.a.j(3, str12);
            }
            int iE = i17 + gl5.a.e(4, this.f400210f);
            String str13 = this.f400211g;
            if (str13 != null) {
                iE += gl5.a.j(5, str13);
            }
            String str14 = this.f400212h;
            if (str14 != null) {
                iE += gl5.a.j(6, str14);
            }
            int iE2 = iE + gl5.a.e(7, this.f400213i) + gl5.a.e(8, this.f400214m) + gl5.a.e(9, this.f400215n);
            String str15 = this.f400216o;
            if (str15 != null) {
                iE2 += gl5.a.j(10, str15);
            }
            String str16 = this.f400217p;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            String str17 = this.f400218q;
            if (str17 != null) {
                iE2 += gl5.a.j(12, str17);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f400219r);
            String str18 = this.f400220s;
            if (str18 != null) {
                iE3 += gl5.a.j(14, str18);
            }
            String str19 = this.f400221t;
            if (str19 != null) {
                iE3 += gl5.a.j(15, str19);
            }
            String str20 = this.f400222u;
            if (str20 != null) {
                iE3 += gl5.a.j(16, str20);
            }
            return iE3 + gl5.a.e(17, this.f400223v) + gl5.a.e(18, this.f400224w) + gl5.a.e(19, this.f400225x) + gl5.a.e(20, this.f400226y) + gl5.a.h(21, this.f400227z) + gl5.a.e(22, this.A) + gl5.a.e(23, this.B);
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
        gr3 gr3Var = (gr3) objArr[1];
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
                    gr3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gr3Var.f400208d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gr3Var.f400209e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gr3Var.f400210f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gr3Var.f400211g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gr3Var.f400212h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gr3Var.f400213i = aVar3.g(iIntValue);
                return 0;
            case 8:
                gr3Var.f400214m = aVar3.g(iIntValue);
                return 0;
            case 9:
                gr3Var.f400215n = aVar3.g(iIntValue);
                return 0;
            case 10:
                gr3Var.f400216o = aVar3.k(iIntValue);
                return 0;
            case 11:
                gr3Var.f400217p = aVar3.k(iIntValue);
                return 0;
            case 12:
                gr3Var.f400218q = aVar3.k(iIntValue);
                return 0;
            case 13:
                gr3Var.f400219r = aVar3.g(iIntValue);
                return 0;
            case 14:
                gr3Var.f400220s = aVar3.k(iIntValue);
                return 0;
            case 15:
                gr3Var.f400221t = aVar3.k(iIntValue);
                return 0;
            case 16:
                gr3Var.f400222u = aVar3.k(iIntValue);
                return 0;
            case 17:
                gr3Var.f400223v = aVar3.g(iIntValue);
                return 0;
            case 18:
                gr3Var.f400224w = aVar3.g(iIntValue);
                return 0;
            case 19:
                gr3Var.f400225x = aVar3.g(iIntValue);
                return 0;
            case 20:
                gr3Var.f400226y = aVar3.g(iIntValue);
                return 0;
            case 21:
                gr3Var.f400227z = aVar3.i(iIntValue);
                return 0;
            case 22:
                gr3Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                gr3Var.B = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
