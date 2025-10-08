package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yw4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415575d;

    /* renamed from: e, reason: collision with root package name */
    public String f415576e;

    /* renamed from: f, reason: collision with root package name */
    public hx4 f415577f;

    /* renamed from: g, reason: collision with root package name */
    public mx4 f415578g;

    /* renamed from: h, reason: collision with root package name */
    public String f415579h;

    /* renamed from: i, reason: collision with root package name */
    public String f415580i;

    /* renamed from: n, reason: collision with root package name */
    public float f415582n;

    /* renamed from: o, reason: collision with root package name */
    public String f415583o;

    /* renamed from: p, reason: collision with root package name */
    public String f415584p;

    /* renamed from: q, reason: collision with root package name */
    public String f415585q;

    /* renamed from: r, reason: collision with root package name */
    public String f415586r;

    /* renamed from: s, reason: collision with root package name */
    public int f415587s;

    /* renamed from: t, reason: collision with root package name */
    public String f415588t;

    /* renamed from: v, reason: collision with root package name */
    public String f415590v;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f415581m = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f415589u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yw4)) {
            return false;
        }
        yw4 yw4Var = (yw4) fVar;
        return oy0.f.a(this.f415575d, yw4Var.f415575d) && oy0.f.a(this.f415576e, yw4Var.f415576e) && oy0.f.a(this.f415577f, yw4Var.f415577f) && oy0.f.a(this.f415578g, yw4Var.f415578g) && oy0.f.a(this.f415579h, yw4Var.f415579h) && oy0.f.a(this.f415580i, yw4Var.f415580i) && oy0.f.a(this.f415581m, yw4Var.f415581m) && oy0.f.a(Float.valueOf(this.f415582n), Float.valueOf(yw4Var.f415582n)) && oy0.f.a(this.f415583o, yw4Var.f415583o) && oy0.f.a(this.f415584p, yw4Var.f415584p) && oy0.f.a(this.f415585q, yw4Var.f415585q) && oy0.f.a(this.f415586r, yw4Var.f415586r) && oy0.f.a(Integer.valueOf(this.f415587s), Integer.valueOf(yw4Var.f415587s)) && oy0.f.a(this.f415588t, yw4Var.f415588t) && oy0.f.a(this.f415589u, yw4Var.f415589u) && oy0.f.a(this.f415590v, yw4Var.f415590v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415589u;
        LinkedList linkedList2 = this.f415581m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415575d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415576e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            hx4 hx4Var = this.f415577f;
            if (hx4Var != null) {
                aVar.i(3, hx4Var.computeSize());
                this.f415577f.writeFields(aVar);
            }
            mx4 mx4Var = this.f415578g;
            if (mx4Var != null) {
                aVar.i(4, mx4Var.computeSize());
                this.f415578g.writeFields(aVar);
            }
            String str3 = this.f415579h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f415580i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.g(7, 8, linkedList2);
            aVar.d(8, this.f415582n);
            String str5 = this.f415583o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f415584p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f415585q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f415586r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f415587s);
            String str9 = this.f415588t;
            if (str9 != null) {
                aVar.j(14, str9);
            }
            aVar.g(15, 8, linkedList);
            String str10 = this.f415590v;
            if (str10 != null) {
                aVar.j(101, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f415575d;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.f415576e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            hx4 hx4Var2 = this.f415577f;
            if (hx4Var2 != null) {
                iJ += gl5.a.i(3, hx4Var2.computeSize());
            }
            mx4 mx4Var2 = this.f415578g;
            if (mx4Var2 != null) {
                iJ += gl5.a.i(4, mx4Var2.computeSize());
            }
            String str13 = this.f415579h;
            if (str13 != null) {
                iJ += gl5.a.j(5, str13);
            }
            String str14 = this.f415580i;
            if (str14 != null) {
                iJ += gl5.a.j(6, str14);
            }
            int iG = iJ + gl5.a.g(7, 8, linkedList2) + gl5.a.d(8, this.f415582n);
            String str15 = this.f415583o;
            if (str15 != null) {
                iG += gl5.a.j(9, str15);
            }
            String str16 = this.f415584p;
            if (str16 != null) {
                iG += gl5.a.j(10, str16);
            }
            String str17 = this.f415585q;
            if (str17 != null) {
                iG += gl5.a.j(11, str17);
            }
            String str18 = this.f415586r;
            if (str18 != null) {
                iG += gl5.a.j(12, str18);
            }
            int iE = iG + gl5.a.e(13, this.f415587s);
            String str19 = this.f415588t;
            if (str19 != null) {
                iE += gl5.a.j(14, str19);
            }
            int iG2 = iE + gl5.a.g(15, 8, linkedList);
            String str20 = this.f415590v;
            return str20 != null ? iG2 + gl5.a.j(101, str20) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        yw4 yw4Var = (yw4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 101) {
            yw4Var.f415590v = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                yw4Var.f415575d = aVar3.k(iIntValue);
                return 0;
            case 2:
                yw4Var.f415576e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    hx4 hx4Var3 = new hx4();
                    if (bArr2 != null && bArr2.length > 0) {
                        hx4Var3.parseFrom(bArr2);
                    }
                    yw4Var.f415577f = hx4Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    mx4 mx4Var3 = new mx4();
                    if (bArr3 != null && bArr3.length > 0) {
                        mx4Var3.parseFrom(bArr3);
                    }
                    yw4Var.f415578g = mx4Var3;
                }
                return 0;
            case 5:
                yw4Var.f415579h = aVar3.k(iIntValue);
                return 0;
            case 6:
                yw4Var.f415580i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    bx4 bx4Var = new bx4();
                    if (bArr4 != null && bArr4.length > 0) {
                        bx4Var.parseFrom(bArr4);
                    }
                    yw4Var.f415581m.add(bx4Var);
                }
                return 0;
            case 8:
                yw4Var.f415582n = aVar3.f(iIntValue);
                return 0;
            case 9:
                yw4Var.f415583o = aVar3.k(iIntValue);
                return 0;
            case 10:
                yw4Var.f415584p = aVar3.k(iIntValue);
                return 0;
            case 11:
                yw4Var.f415585q = aVar3.k(iIntValue);
                return 0;
            case 12:
                yw4Var.f415586r = aVar3.k(iIntValue);
                return 0;
            case 13:
                yw4Var.f415587s = aVar3.g(iIntValue);
                return 0;
            case 14:
                yw4Var.f415588t = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    ww4 ww4Var = new ww4();
                    if (bArr5 != null && bArr5.length > 0) {
                        ww4Var.parseFrom(bArr5);
                    }
                    yw4Var.f415589u.add(ww4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
