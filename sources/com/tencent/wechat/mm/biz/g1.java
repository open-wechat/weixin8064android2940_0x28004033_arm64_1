package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g1 extends com.tencent.mm.protobuf.f {

    /* renamed from: w, reason: collision with root package name */
    public static final g1 f203174w = new g1();

    /* renamed from: d, reason: collision with root package name */
    public String f203175d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203176e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203177f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203178g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203179h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203180i = "";

    /* renamed from: m, reason: collision with root package name */
    public int f203181m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f203182n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f203183o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f203184p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f203185q = "";

    /* renamed from: r, reason: collision with root package name */
    public f1 f203186r = f1.f203153g;

    /* renamed from: s, reason: collision with root package name */
    public String f203187s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f203188t = "";

    /* renamed from: u, reason: collision with root package name */
    public long f203189u = 0;

    /* renamed from: v, reason: collision with root package name */
    public String f203190v = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g1 parseFrom(byte[] bArr) {
        return (g1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) fVar;
        return oy0.f.a(this.f203175d, g1Var.f203175d) && oy0.f.a(this.f203176e, g1Var.f203176e) && oy0.f.a(this.f203177f, g1Var.f203177f) && oy0.f.a(this.f203178g, g1Var.f203178g) && oy0.f.a(this.f203179h, g1Var.f203179h) && oy0.f.a(this.f203180i, g1Var.f203180i) && oy0.f.a(Integer.valueOf(this.f203181m), Integer.valueOf(g1Var.f203181m)) && oy0.f.a(this.f203182n, g1Var.f203182n) && oy0.f.a(Integer.valueOf(this.f203183o), Integer.valueOf(g1Var.f203183o)) && oy0.f.a(this.f203184p, g1Var.f203184p) && oy0.f.a(this.f203185q, g1Var.f203185q) && oy0.f.a(this.f203186r, g1Var.f203186r) && oy0.f.a(this.f203187s, g1Var.f203187s) && oy0.f.a(this.f203188t, g1Var.f203188t) && oy0.f.a(Long.valueOf(this.f203189u), Long.valueOf(g1Var.f203189u)) && oy0.f.a(this.f203190v, g1Var.f203190v);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203175d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203176e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203177f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203178g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f203179h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f203180i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f203181m);
            String str7 = this.f203182n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f203183o);
            String str8 = this.f203184p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f203185q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            f1 f1Var = this.f203186r;
            if (f1Var != null) {
                aVar.i(12, f1Var.computeSize());
                this.f203186r.writeFields(aVar);
            }
            String str10 = this.f203187s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f203188t;
            if (str11 != null) {
                aVar.j(900, str11);
            }
            aVar.h(901, this.f203189u);
            String str12 = this.f203190v;
            if (str12 != null) {
                aVar.j(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, str12);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f203175d;
            int iJ = str13 != null ? gl5.a.j(1, str13) + 0 : 0;
            String str14 = this.f203176e;
            if (str14 != null) {
                iJ += gl5.a.j(2, str14);
            }
            String str15 = this.f203177f;
            if (str15 != null) {
                iJ += gl5.a.j(3, str15);
            }
            String str16 = this.f203178g;
            if (str16 != null) {
                iJ += gl5.a.j(4, str16);
            }
            String str17 = this.f203179h;
            if (str17 != null) {
                iJ += gl5.a.j(5, str17);
            }
            String str18 = this.f203180i;
            if (str18 != null) {
                iJ += gl5.a.j(6, str18);
            }
            int iE = iJ + gl5.a.e(7, this.f203181m);
            String str19 = this.f203182n;
            if (str19 != null) {
                iE += gl5.a.j(8, str19);
            }
            int iE2 = iE + gl5.a.e(9, this.f203183o);
            String str20 = this.f203184p;
            if (str20 != null) {
                iE2 += gl5.a.j(10, str20);
            }
            String str21 = this.f203185q;
            if (str21 != null) {
                iE2 += gl5.a.j(11, str21);
            }
            f1 f1Var2 = this.f203186r;
            if (f1Var2 != null) {
                iE2 += gl5.a.i(12, f1Var2.computeSize());
            }
            String str22 = this.f203187s;
            if (str22 != null) {
                iE2 += gl5.a.j(13, str22);
            }
            String str23 = this.f203188t;
            if (str23 != null) {
                iE2 += gl5.a.j(900, str23);
            }
            int iH = iE2 + gl5.a.h(901, this.f203189u);
            String str24 = this.f203190v;
            return str24 != null ? iH + gl5.a.j(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, str24) : iH;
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
                this.f203175d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203176e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203177f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203178g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203179h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203180i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203181m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203182n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203183o = aVar3.g(iIntValue);
                return 0;
            case 10:
                this.f203184p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203185q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f1 f1Var3 = new f1();
                    if (bArr != null && bArr.length > 0) {
                        f1Var3.parseFrom(bArr);
                    }
                    this.f203186r = f1Var3;
                }
                return 0;
            case 13:
                this.f203187s = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 900:
                        this.f203188t = aVar3.k(iIntValue);
                        return 0;
                    case 901:
                        this.f203189u = aVar3.i(iIntValue);
                        return 0;
                    case com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX /* 902 */:
                        this.f203190v = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
