package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class s20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f409521d;

    /* renamed from: e */
    public String f409522e;

    /* renamed from: f */
    public String f409523f;

    /* renamed from: g */
    public String f409524g;

    /* renamed from: h */
    public long f409525h;

    /* renamed from: i */
    public String f409526i;

    /* renamed from: m */
    public String f409527m;

    /* renamed from: n */
    public String f409528n;

    /* renamed from: o */
    public xj3 f409529o;

    /* renamed from: p */
    public String f409530p;

    /* renamed from: q */
    public String f409531q;

    /* renamed from: r */
    public String f409532r;

    /* renamed from: s */
    public String f409533s;

    /* renamed from: t */
    public String f409534t;

    /* renamed from: u */
    public String f409535u;

    /* renamed from: v */
    public String f409536v;

    /* renamed from: w */
    public String f409537w;

    /* renamed from: x */
    public String f409538x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s20)) {
            return false;
        }
        s20 s20Var = (s20) fVar;
        return oy0.f.a(this.f409521d, s20Var.f409521d) && oy0.f.a(this.f409522e, s20Var.f409522e) && oy0.f.a(this.f409523f, s20Var.f409523f) && oy0.f.a(this.f409524g, s20Var.f409524g) && oy0.f.a(Long.valueOf(this.f409525h), Long.valueOf(s20Var.f409525h)) && oy0.f.a(this.f409526i, s20Var.f409526i) && oy0.f.a(this.f409527m, s20Var.f409527m) && oy0.f.a(this.f409528n, s20Var.f409528n) && oy0.f.a(this.f409529o, s20Var.f409529o) && oy0.f.a(this.f409530p, s20Var.f409530p) && oy0.f.a(this.f409531q, s20Var.f409531q) && oy0.f.a(this.f409532r, s20Var.f409532r) && oy0.f.a(this.f409533s, s20Var.f409533s) && oy0.f.a(this.f409534t, s20Var.f409534t) && oy0.f.a(this.f409535u, s20Var.f409535u) && oy0.f.a(this.f409536v, s20Var.f409536v) && oy0.f.a(this.f409537w, s20Var.f409537w) && oy0.f.a(this.f409538x, s20Var.f409538x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409521d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409522e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409523f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f409524g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.h(5, this.f409525h);
            String str5 = this.f409526i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f409527m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f409528n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            xj3 xj3Var = this.f409529o;
            if (xj3Var != null) {
                aVar.i(9, xj3Var.computeSize());
                this.f409529o.writeFields(aVar);
            }
            String str8 = this.f409530p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f409531q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f409532r;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f409533s;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f409534t;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            String str13 = this.f409535u;
            if (str13 != null) {
                aVar.j(16, str13);
            }
            String str14 = this.f409536v;
            if (str14 != null) {
                aVar.j(17, str14);
            }
            String str15 = this.f409537w;
            if (str15 != null) {
                aVar.j(18, str15);
            }
            String str16 = this.f409538x;
            if (str16 != null) {
                aVar.j(19, str16);
            }
            return 0;
        }
        if (i16 == 1) {
            String str17 = this.f409521d;
            int iJ = str17 != null ? gl5.a.j(1, str17) + 0 : 0;
            String str18 = this.f409522e;
            if (str18 != null) {
                iJ += gl5.a.j(2, str18);
            }
            String str19 = this.f409523f;
            if (str19 != null) {
                iJ += gl5.a.j(3, str19);
            }
            String str20 = this.f409524g;
            if (str20 != null) {
                iJ += gl5.a.j(4, str20);
            }
            int iH = iJ + gl5.a.h(5, this.f409525h);
            String str21 = this.f409526i;
            if (str21 != null) {
                iH += gl5.a.j(6, str21);
            }
            String str22 = this.f409527m;
            if (str22 != null) {
                iH += gl5.a.j(7, str22);
            }
            String str23 = this.f409528n;
            if (str23 != null) {
                iH += gl5.a.j(8, str23);
            }
            xj3 xj3Var2 = this.f409529o;
            if (xj3Var2 != null) {
                iH += gl5.a.i(9, xj3Var2.computeSize());
            }
            String str24 = this.f409530p;
            if (str24 != null) {
                iH += gl5.a.j(10, str24);
            }
            String str25 = this.f409531q;
            if (str25 != null) {
                iH += gl5.a.j(11, str25);
            }
            String str26 = this.f409532r;
            if (str26 != null) {
                iH += gl5.a.j(13, str26);
            }
            String str27 = this.f409533s;
            if (str27 != null) {
                iH += gl5.a.j(14, str27);
            }
            String str28 = this.f409534t;
            if (str28 != null) {
                iH += gl5.a.j(15, str28);
            }
            String str29 = this.f409535u;
            if (str29 != null) {
                iH += gl5.a.j(16, str29);
            }
            String str30 = this.f409536v;
            if (str30 != null) {
                iH += gl5.a.j(17, str30);
            }
            String str31 = this.f409537w;
            if (str31 != null) {
                iH += gl5.a.j(18, str31);
            }
            String str32 = this.f409538x;
            return str32 != null ? iH + gl5.a.j(19, str32) : iH;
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
        s20 s20Var = (s20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s20Var.f409521d = aVar3.k(iIntValue);
                return 0;
            case 2:
                s20Var.f409522e = aVar3.k(iIntValue);
                return 0;
            case 3:
                s20Var.f409523f = aVar3.k(iIntValue);
                return 0;
            case 4:
                s20Var.f409524g = aVar3.k(iIntValue);
                return 0;
            case 5:
                s20Var.f409525h = aVar3.i(iIntValue);
                return 0;
            case 6:
                s20Var.f409526i = aVar3.k(iIntValue);
                return 0;
            case 7:
                s20Var.f409527m = aVar3.k(iIntValue);
                return 0;
            case 8:
                s20Var.f409528n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xj3 xj3Var3 = new xj3();
                    if (bArr != null && bArr.length > 0) {
                        xj3Var3.parseFrom(bArr);
                    }
                    s20Var.f409529o = xj3Var3;
                }
                return 0;
            case 10:
                s20Var.f409530p = aVar3.k(iIntValue);
                return 0;
            case 11:
                s20Var.f409531q = aVar3.k(iIntValue);
                return 0;
            case 12:
            default:
                return -1;
            case 13:
                s20Var.f409532r = aVar3.k(iIntValue);
                return 0;
            case 14:
                s20Var.f409533s = aVar3.k(iIntValue);
                return 0;
            case 15:
                s20Var.f409534t = aVar3.k(iIntValue);
                return 0;
            case 16:
                s20Var.f409535u = aVar3.k(iIntValue);
                return 0;
            case 17:
                s20Var.f409536v = aVar3.k(iIntValue);
                return 0;
            case 18:
                s20Var.f409537w = aVar3.k(iIntValue);
                return 0;
            case 19:
                s20Var.f409538x = aVar3.k(iIntValue);
                return 0;
        }
    }
}
