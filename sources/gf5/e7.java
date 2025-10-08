package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e7 extends com.tencent.mm.protobuf.f {
    public static final e7 F = new e7();

    /* renamed from: d, reason: collision with root package name */
    public String f239545d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f239546e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f239547f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f239548g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f239549h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f239550i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f239551m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f239552n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f239553o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f239554p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f239555q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f239556r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f239557s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f239558t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f239559u = "";

    /* renamed from: v, reason: collision with root package name */
    public String f239560v = "";

    /* renamed from: w, reason: collision with root package name */
    public int f239561w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f239562x = 0;

    /* renamed from: y, reason: collision with root package name */
    public String f239563y = "";

    /* renamed from: z, reason: collision with root package name */
    public String f239564z = "";
    public String A = "";
    public String B = "";
    public boolean C = false;
    public boolean D = false;
    public d7 E = new d7();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e7)) {
            return false;
        }
        e7 e7Var = (e7) fVar;
        return oy0.f.a(this.f239545d, e7Var.f239545d) && oy0.f.a(Integer.valueOf(this.f239546e), Integer.valueOf(e7Var.f239546e)) && oy0.f.a(Integer.valueOf(this.f239547f), Integer.valueOf(e7Var.f239547f)) && oy0.f.a(Integer.valueOf(this.f239548g), Integer.valueOf(e7Var.f239548g)) && oy0.f.a(this.f239549h, e7Var.f239549h) && oy0.f.a(this.f239550i, e7Var.f239550i) && oy0.f.a(this.f239551m, e7Var.f239551m) && oy0.f.a(this.f239552n, e7Var.f239552n) && oy0.f.a(this.f239553o, e7Var.f239553o) && oy0.f.a(this.f239554p, e7Var.f239554p) && oy0.f.a(this.f239555q, e7Var.f239555q) && oy0.f.a(this.f239556r, e7Var.f239556r) && oy0.f.a(this.f239557s, e7Var.f239557s) && oy0.f.a(this.f239558t, e7Var.f239558t) && oy0.f.a(this.f239559u, e7Var.f239559u) && oy0.f.a(this.f239560v, e7Var.f239560v) && oy0.f.a(Integer.valueOf(this.f239561w), Integer.valueOf(e7Var.f239561w)) && oy0.f.a(Integer.valueOf(this.f239562x), Integer.valueOf(e7Var.f239562x)) && oy0.f.a(this.f239563y, e7Var.f239563y) && oy0.f.a(this.f239564z, e7Var.f239564z) && oy0.f.a(this.A, e7Var.A) && oy0.f.a(this.B, e7Var.B) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(e7Var.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(e7Var.D)) && oy0.f.a(this.E, e7Var.E);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239545d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f239546e);
            aVar.e(3, this.f239547f);
            aVar.e(4, this.f239548g);
            String str2 = this.f239549h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f239550i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f239551m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f239552n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f239553o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f239554p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f239555q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f239556r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f239557s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f239558t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f239559u;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            String str13 = this.f239560v;
            if (str13 != null) {
                aVar.j(16, str13);
            }
            aVar.e(17, this.f239561w);
            aVar.e(18, this.f239562x);
            String str14 = this.f239563y;
            if (str14 != null) {
                aVar.j(19, str14);
            }
            String str15 = this.f239564z;
            if (str15 != null) {
                aVar.j(20, str15);
            }
            String str16 = this.A;
            if (str16 != null) {
                aVar.j(21, str16);
            }
            String str17 = this.B;
            if (str17 != null) {
                aVar.j(22, str17);
            }
            aVar.a(23, this.C);
            aVar.a(24, this.D);
            d7 d7Var = this.E;
            if (d7Var != null) {
                aVar.i(25, d7Var.computeSize());
                this.E.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str18 = this.f239545d;
            int iJ = (str18 != null ? gl5.a.j(1, str18) + 0 : 0) + gl5.a.e(2, this.f239546e) + gl5.a.e(3, this.f239547f) + gl5.a.e(4, this.f239548g);
            String str19 = this.f239549h;
            if (str19 != null) {
                iJ += gl5.a.j(5, str19);
            }
            String str20 = this.f239550i;
            if (str20 != null) {
                iJ += gl5.a.j(6, str20);
            }
            String str21 = this.f239551m;
            if (str21 != null) {
                iJ += gl5.a.j(7, str21);
            }
            String str22 = this.f239552n;
            if (str22 != null) {
                iJ += gl5.a.j(8, str22);
            }
            String str23 = this.f239553o;
            if (str23 != null) {
                iJ += gl5.a.j(9, str23);
            }
            String str24 = this.f239554p;
            if (str24 != null) {
                iJ += gl5.a.j(10, str24);
            }
            String str25 = this.f239555q;
            if (str25 != null) {
                iJ += gl5.a.j(11, str25);
            }
            String str26 = this.f239556r;
            if (str26 != null) {
                iJ += gl5.a.j(12, str26);
            }
            String str27 = this.f239557s;
            if (str27 != null) {
                iJ += gl5.a.j(13, str27);
            }
            String str28 = this.f239558t;
            if (str28 != null) {
                iJ += gl5.a.j(14, str28);
            }
            String str29 = this.f239559u;
            if (str29 != null) {
                iJ += gl5.a.j(15, str29);
            }
            String str30 = this.f239560v;
            if (str30 != null) {
                iJ += gl5.a.j(16, str30);
            }
            int iE = iJ + gl5.a.e(17, this.f239561w) + gl5.a.e(18, this.f239562x);
            String str31 = this.f239563y;
            if (str31 != null) {
                iE += gl5.a.j(19, str31);
            }
            String str32 = this.f239564z;
            if (str32 != null) {
                iE += gl5.a.j(20, str32);
            }
            String str33 = this.A;
            if (str33 != null) {
                iE += gl5.a.j(21, str33);
            }
            String str34 = this.B;
            if (str34 != null) {
                iE += gl5.a.j(22, str34);
            }
            int iA = iE + gl5.a.a(23, this.C) + gl5.a.a(24, this.D);
            d7 d7Var2 = this.E;
            return d7Var2 != null ? iA + gl5.a.i(25, d7Var2.computeSize()) : iA;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f239545d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f239546e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f239547f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f239548g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f239549h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f239550i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f239551m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f239552n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f239553o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f239554p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f239555q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f239556r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f239557s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f239558t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f239559u = aVar3.k(iIntValue);
                return 0;
            case 16:
                this.f239560v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f239561w = aVar3.g(iIntValue);
                return 0;
            case 18:
                this.f239562x = aVar3.g(iIntValue);
                return 0;
            case 19:
                this.f239563y = aVar3.k(iIntValue);
                return 0;
            case 20:
                this.f239564z = aVar3.k(iIntValue);
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                this.C = aVar3.c(iIntValue);
                return 0;
            case 24:
                this.D = aVar3.c(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    d7 d7Var3 = new d7();
                    if (bArr != null && bArr.length > 0) {
                        d7Var3.parseFrom(bArr);
                    }
                    this.E = d7Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (e7) super.parseFrom(bArr);
    }
}
