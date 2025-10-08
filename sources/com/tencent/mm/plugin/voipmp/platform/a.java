package com.tencent.mm.plugin.voipmp.platform;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: y */
    public static final a f167241y = new a();

    /* renamed from: d */
    public int f167242d;

    /* renamed from: e */
    public int f167243e;

    /* renamed from: f */
    public int f167244f;

    /* renamed from: g */
    public String f167245g;

    /* renamed from: h */
    public String f167246h;

    /* renamed from: i */
    public String f167247i;

    /* renamed from: m */
    public String f167248m;

    /* renamed from: n */
    public String f167249n;

    /* renamed from: o */
    public String f167250o;

    /* renamed from: p */
    public String f167251p;

    /* renamed from: q */
    public String f167252q;

    /* renamed from: s */
    public String f167254s;

    /* renamed from: t */
    public String f167255t;

    /* renamed from: u */
    public String f167256u;

    /* renamed from: v */
    public int f167257v;

    /* renamed from: w */
    public int f167258w;

    /* renamed from: r */
    public final LinkedList f167253r = new LinkedList();

    /* renamed from: x */
    public final boolean[] f167259x = new boolean[18];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Integer.valueOf(this.f167242d), Integer.valueOf(aVar.f167242d)) && oy0.f.a(Integer.valueOf(this.f167243e), Integer.valueOf(aVar.f167243e)) && oy0.f.a(Integer.valueOf(this.f167244f), Integer.valueOf(aVar.f167244f)) && oy0.f.a(this.f167245g, aVar.f167245g) && oy0.f.a(this.f167246h, aVar.f167246h) && oy0.f.a(this.f167247i, aVar.f167247i) && oy0.f.a(this.f167248m, aVar.f167248m) && oy0.f.a(this.f167249n, aVar.f167249n) && oy0.f.a(this.f167250o, aVar.f167250o) && oy0.f.a(this.f167251p, aVar.f167251p) && oy0.f.a(this.f167252q, aVar.f167252q) && oy0.f.a(this.f167253r, aVar.f167253r) && oy0.f.a(this.f167254s, aVar.f167254s) && oy0.f.a(this.f167255t, aVar.f167255t) && oy0.f.a(this.f167256u, aVar.f167256u) && oy0.f.a(Integer.valueOf(this.f167257v), Integer.valueOf(aVar.f167257v)) && oy0.f.a(Integer.valueOf(this.f167258w), Integer.valueOf(aVar.f167258w));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f167253r;
        boolean[] zArr = this.f167259x;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f167242d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f167243e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f167244f);
            }
            String str = this.f167245g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f167246h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f167247i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f167248m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            String str5 = this.f167249n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            String str6 = this.f167250o;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            String str7 = this.f167251p;
            if (str7 != null && zArr[10]) {
                aVar.j(10, str7);
            }
            String str8 = this.f167252q;
            if (str8 != null && zArr[11]) {
                aVar.j(11, str8);
            }
            aVar.g(12, 2, linkedList);
            String str9 = this.f167254s;
            if (str9 != null && zArr[13]) {
                aVar.j(13, str9);
            }
            String str10 = this.f167255t;
            if (str10 != null && zArr[14]) {
                aVar.j(14, str10);
            }
            String str11 = this.f167256u;
            if (str11 != null && zArr[15]) {
                aVar.j(15, str11);
            }
            if (zArr[16]) {
                aVar.e(16, this.f167257v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f167258w);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f167242d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f167243e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f167244f);
            }
            String str12 = this.f167245g;
            if (str12 != null && zArr[4]) {
                iE += gl5.a.j(4, str12);
            }
            String str13 = this.f167246h;
            if (str13 != null && zArr[5]) {
                iE += gl5.a.j(5, str13);
            }
            String str14 = this.f167247i;
            if (str14 != null && zArr[6]) {
                iE += gl5.a.j(6, str14);
            }
            String str15 = this.f167248m;
            if (str15 != null && zArr[7]) {
                iE += gl5.a.j(7, str15);
            }
            String str16 = this.f167249n;
            if (str16 != null && zArr[8]) {
                iE += gl5.a.j(8, str16);
            }
            String str17 = this.f167250o;
            if (str17 != null && zArr[9]) {
                iE += gl5.a.j(9, str17);
            }
            String str18 = this.f167251p;
            if (str18 != null && zArr[10]) {
                iE += gl5.a.j(10, str18);
            }
            String str19 = this.f167252q;
            if (str19 != null && zArr[11]) {
                iE += gl5.a.j(11, str19);
            }
            int iG = iE + gl5.a.g(12, 2, linkedList);
            String str20 = this.f167254s;
            if (str20 != null && zArr[13]) {
                iG += gl5.a.j(13, str20);
            }
            String str21 = this.f167255t;
            if (str21 != null && zArr[14]) {
                iG += gl5.a.j(14, str21);
            }
            String str22 = this.f167256u;
            if (str22 != null && zArr[15]) {
                iG += gl5.a.j(15, str22);
            }
            if (zArr[16]) {
                iG += gl5.a.e(16, this.f167257v);
            }
            return zArr[17] ? iG + gl5.a.e(17, this.f167258w) : iG;
        }
        if (i16 == 2) {
            linkedList.clear();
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
                this.f167242d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167243e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167244f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f167245g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167246h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167247i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f167248m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f167249n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f167250o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f167251p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f167252q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[12] = true;
                return 0;
            case 13:
                this.f167254s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f167255t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f167256u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f167257v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f167258w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a) super.parseFrom(bArr);
    }
}
