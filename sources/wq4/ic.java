package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ic extends com.tencent.mm.protobuf.f {
    public jc A;
    public d25 B;

    /* renamed from: d, reason: collision with root package name */
    public String f401455d;

    /* renamed from: e, reason: collision with root package name */
    public String f401456e;

    /* renamed from: f, reason: collision with root package name */
    public String f401457f;

    /* renamed from: g, reason: collision with root package name */
    public String f401458g;

    /* renamed from: h, reason: collision with root package name */
    public String f401459h;

    /* renamed from: i, reason: collision with root package name */
    public String f401460i;

    /* renamed from: m, reason: collision with root package name */
    public String f401461m;

    /* renamed from: n, reason: collision with root package name */
    public String f401462n;

    /* renamed from: o, reason: collision with root package name */
    public String f401463o;

    /* renamed from: p, reason: collision with root package name */
    public String f401464p;

    /* renamed from: q, reason: collision with root package name */
    public String f401465q;

    /* renamed from: r, reason: collision with root package name */
    public String f401466r;

    /* renamed from: s, reason: collision with root package name */
    public String f401467s;

    /* renamed from: t, reason: collision with root package name */
    public long f401468t;

    /* renamed from: u, reason: collision with root package name */
    public int f401469u;

    /* renamed from: v, reason: collision with root package name */
    public String f401470v;

    /* renamed from: w, reason: collision with root package name */
    public String f401471w;

    /* renamed from: x, reason: collision with root package name */
    public String f401472x;

    /* renamed from: y, reason: collision with root package name */
    public String f401473y;

    /* renamed from: z, reason: collision with root package name */
    public String f401474z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ic)) {
            return false;
        }
        ic icVar = (ic) fVar;
        return oy0.f.a(this.f401455d, icVar.f401455d) && oy0.f.a(this.f401456e, icVar.f401456e) && oy0.f.a(this.f401457f, icVar.f401457f) && oy0.f.a(this.f401458g, icVar.f401458g) && oy0.f.a(this.f401459h, icVar.f401459h) && oy0.f.a(this.f401460i, icVar.f401460i) && oy0.f.a(this.f401461m, icVar.f401461m) && oy0.f.a(this.f401462n, icVar.f401462n) && oy0.f.a(this.f401463o, icVar.f401463o) && oy0.f.a(this.f401464p, icVar.f401464p) && oy0.f.a(this.f401465q, icVar.f401465q) && oy0.f.a(this.f401466r, icVar.f401466r) && oy0.f.a(this.f401467s, icVar.f401467s) && oy0.f.a(Long.valueOf(this.f401468t), Long.valueOf(icVar.f401468t)) && oy0.f.a(Integer.valueOf(this.f401469u), Integer.valueOf(icVar.f401469u)) && oy0.f.a(this.f401470v, icVar.f401470v) && oy0.f.a(this.f401471w, icVar.f401471w) && oy0.f.a(this.f401472x, icVar.f401472x) && oy0.f.a(this.f401473y, icVar.f401473y) && oy0.f.a(this.f401474z, icVar.f401474z) && oy0.f.a(this.A, icVar.A) && oy0.f.a(this.B, icVar.B);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401455d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401456e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401457f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401458g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f401459h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f401460i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f401461m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f401462n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f401463o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            String str10 = this.f401464p;
            if (str10 != null) {
                aVar.j(10, str10);
            }
            String str11 = this.f401465q;
            if (str11 != null) {
                aVar.j(11, str11);
            }
            String str12 = this.f401466r;
            if (str12 != null) {
                aVar.j(12, str12);
            }
            String str13 = this.f401467s;
            if (str13 != null) {
                aVar.j(13, str13);
            }
            aVar.h(14, this.f401468t);
            aVar.e(15, this.f401469u);
            String str14 = this.f401470v;
            if (str14 != null) {
                aVar.j(16, str14);
            }
            String str15 = this.f401471w;
            if (str15 != null) {
                aVar.j(17, str15);
            }
            String str16 = this.f401472x;
            if (str16 != null) {
                aVar.j(18, str16);
            }
            String str17 = this.f401473y;
            if (str17 != null) {
                aVar.j(19, str17);
            }
            String str18 = this.f401474z;
            if (str18 != null) {
                aVar.j(20, str18);
            }
            jc jcVar = this.A;
            if (jcVar != null) {
                aVar.i(21, jcVar.computeSize());
                this.A.writeFields(aVar);
            }
            d25 d25Var = this.B;
            if (d25Var != null) {
                aVar.i(23, d25Var.computeSize());
                this.B.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str19 = this.f401455d;
            int iJ = str19 != null ? gl5.a.j(1, str19) + 0 : 0;
            String str20 = this.f401456e;
            if (str20 != null) {
                iJ += gl5.a.j(2, str20);
            }
            String str21 = this.f401457f;
            if (str21 != null) {
                iJ += gl5.a.j(3, str21);
            }
            String str22 = this.f401458g;
            if (str22 != null) {
                iJ += gl5.a.j(4, str22);
            }
            String str23 = this.f401459h;
            if (str23 != null) {
                iJ += gl5.a.j(5, str23);
            }
            String str24 = this.f401460i;
            if (str24 != null) {
                iJ += gl5.a.j(6, str24);
            }
            String str25 = this.f401461m;
            if (str25 != null) {
                iJ += gl5.a.j(7, str25);
            }
            String str26 = this.f401462n;
            if (str26 != null) {
                iJ += gl5.a.j(8, str26);
            }
            String str27 = this.f401463o;
            if (str27 != null) {
                iJ += gl5.a.j(9, str27);
            }
            String str28 = this.f401464p;
            if (str28 != null) {
                iJ += gl5.a.j(10, str28);
            }
            String str29 = this.f401465q;
            if (str29 != null) {
                iJ += gl5.a.j(11, str29);
            }
            String str30 = this.f401466r;
            if (str30 != null) {
                iJ += gl5.a.j(12, str30);
            }
            String str31 = this.f401467s;
            if (str31 != null) {
                iJ += gl5.a.j(13, str31);
            }
            int iH = iJ + gl5.a.h(14, this.f401468t) + gl5.a.e(15, this.f401469u);
            String str32 = this.f401470v;
            if (str32 != null) {
                iH += gl5.a.j(16, str32);
            }
            String str33 = this.f401471w;
            if (str33 != null) {
                iH += gl5.a.j(17, str33);
            }
            String str34 = this.f401472x;
            if (str34 != null) {
                iH += gl5.a.j(18, str34);
            }
            String str35 = this.f401473y;
            if (str35 != null) {
                iH += gl5.a.j(19, str35);
            }
            String str36 = this.f401474z;
            if (str36 != null) {
                iH += gl5.a.j(20, str36);
            }
            jc jcVar2 = this.A;
            if (jcVar2 != null) {
                iH += gl5.a.i(21, jcVar2.computeSize());
            }
            d25 d25Var2 = this.B;
            return d25Var2 != null ? iH + gl5.a.i(23, d25Var2.computeSize()) : iH;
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
        ic icVar = (ic) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                icVar.f401455d = aVar3.k(iIntValue);
                return 0;
            case 2:
                icVar.f401456e = aVar3.k(iIntValue);
                return 0;
            case 3:
                icVar.f401457f = aVar3.k(iIntValue);
                return 0;
            case 4:
                icVar.f401458g = aVar3.k(iIntValue);
                return 0;
            case 5:
                icVar.f401459h = aVar3.k(iIntValue);
                return 0;
            case 6:
                icVar.f401460i = aVar3.k(iIntValue);
                return 0;
            case 7:
                icVar.f401461m = aVar3.k(iIntValue);
                return 0;
            case 8:
                icVar.f401462n = aVar3.k(iIntValue);
                return 0;
            case 9:
                icVar.f401463o = aVar3.k(iIntValue);
                return 0;
            case 10:
                icVar.f401464p = aVar3.k(iIntValue);
                return 0;
            case 11:
                icVar.f401465q = aVar3.k(iIntValue);
                return 0;
            case 12:
                icVar.f401466r = aVar3.k(iIntValue);
                return 0;
            case 13:
                icVar.f401467s = aVar3.k(iIntValue);
                return 0;
            case 14:
                icVar.f401468t = aVar3.i(iIntValue);
                return 0;
            case 15:
                icVar.f401469u = aVar3.g(iIntValue);
                return 0;
            case 16:
                icVar.f401470v = aVar3.k(iIntValue);
                return 0;
            case 17:
                icVar.f401471w = aVar3.k(iIntValue);
                return 0;
            case 18:
                icVar.f401472x = aVar3.k(iIntValue);
                return 0;
            case 19:
                icVar.f401473y = aVar3.k(iIntValue);
                return 0;
            case 20:
                icVar.f401474z = aVar3.k(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jc jcVar3 = new jc();
                    if (bArr != null && bArr.length > 0) {
                        jcVar3.parseFrom(bArr);
                    }
                    icVar.A = jcVar3;
                }
                return 0;
            case 22:
            default:
                return -1;
            case 23:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    d25 d25Var3 = new d25();
                    if (bArr2 != null && bArr2.length > 0) {
                        d25Var3.parseFrom(bArr2);
                    }
                    icVar.B = d25Var3;
                }
                return 0;
        }
    }
}
