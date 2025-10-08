package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class uu5 extends com.tencent.mm.protobuf.f {
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public String f411966d;

    /* renamed from: e, reason: collision with root package name */
    public String f411967e;

    /* renamed from: f, reason: collision with root package name */
    public String f411968f;

    /* renamed from: g, reason: collision with root package name */
    public String f411969g;

    /* renamed from: h, reason: collision with root package name */
    public int f411970h;

    /* renamed from: i, reason: collision with root package name */
    public int f411971i;

    /* renamed from: m, reason: collision with root package name */
    public int f411972m;

    /* renamed from: n, reason: collision with root package name */
    public String f411973n;

    /* renamed from: o, reason: collision with root package name */
    public int f411974o;

    /* renamed from: p, reason: collision with root package name */
    public int f411975p;

    /* renamed from: q, reason: collision with root package name */
    public int f411976q;

    /* renamed from: r, reason: collision with root package name */
    public long f411977r;

    /* renamed from: s, reason: collision with root package name */
    public long f411978s;

    /* renamed from: t, reason: collision with root package name */
    public nh5 f411979t;

    /* renamed from: u, reason: collision with root package name */
    public int f411980u;

    /* renamed from: v, reason: collision with root package name */
    public kc5 f411981v;

    /* renamed from: x, reason: collision with root package name */
    public int f411983x;

    /* renamed from: y, reason: collision with root package name */
    public int f411984y;

    /* renamed from: z, reason: collision with root package name */
    public int f411985z;

    /* renamed from: w, reason: collision with root package name */
    public LinkedList f411982w = new LinkedList();
    public LinkedList B = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uu5)) {
            return false;
        }
        uu5 uu5Var = (uu5) fVar;
        return oy0.f.a(this.f411966d, uu5Var.f411966d) && oy0.f.a(this.f411967e, uu5Var.f411967e) && oy0.f.a(this.f411968f, uu5Var.f411968f) && oy0.f.a(this.f411969g, uu5Var.f411969g) && oy0.f.a(Integer.valueOf(this.f411970h), Integer.valueOf(uu5Var.f411970h)) && oy0.f.a(Integer.valueOf(this.f411971i), Integer.valueOf(uu5Var.f411971i)) && oy0.f.a(Integer.valueOf(this.f411972m), Integer.valueOf(uu5Var.f411972m)) && oy0.f.a(this.f411973n, uu5Var.f411973n) && oy0.f.a(Integer.valueOf(this.f411974o), Integer.valueOf(uu5Var.f411974o)) && oy0.f.a(Integer.valueOf(this.f411975p), Integer.valueOf(uu5Var.f411975p)) && oy0.f.a(Integer.valueOf(this.f411976q), Integer.valueOf(uu5Var.f411976q)) && oy0.f.a(Long.valueOf(this.f411977r), Long.valueOf(uu5Var.f411977r)) && oy0.f.a(Long.valueOf(this.f411978s), Long.valueOf(uu5Var.f411978s)) && oy0.f.a(this.f411979t, uu5Var.f411979t) && oy0.f.a(Integer.valueOf(this.f411980u), Integer.valueOf(uu5Var.f411980u)) && oy0.f.a(this.f411981v, uu5Var.f411981v) && oy0.f.a(this.f411982w, uu5Var.f411982w) && oy0.f.a(Integer.valueOf(this.f411983x), Integer.valueOf(uu5Var.f411983x)) && oy0.f.a(Integer.valueOf(this.f411984y), Integer.valueOf(uu5Var.f411984y)) && oy0.f.a(Integer.valueOf(this.f411985z), Integer.valueOf(uu5Var.f411985z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(uu5Var.A)) && oy0.f.a(this.B, uu5Var.B);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411966d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411967e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411968f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f411969g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f411970h);
            aVar.e(6, this.f411971i);
            aVar.e(7, this.f411972m);
            String str5 = this.f411973n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f411974o);
            aVar.e(10, this.f411975p);
            aVar.e(11, this.f411976q);
            aVar.h(12, this.f411977r);
            aVar.h(13, this.f411978s);
            nh5 nh5Var = this.f411979t;
            if (nh5Var != null) {
                aVar.i(14, nh5Var.computeSize());
                this.f411979t.writeFields(aVar);
            }
            aVar.e(15, this.f411980u);
            kc5 kc5Var = this.f411981v;
            if (kc5Var != null) {
                aVar.i(16, kc5Var.computeSize());
                this.f411981v.writeFields(aVar);
            }
            aVar.g(17, 8, this.f411982w);
            aVar.e(18, this.f411983x);
            aVar.e(22, this.f411984y);
            aVar.e(23, this.f411985z);
            aVar.e(24, this.A);
            aVar.g(25, 8, this.B);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f411966d;
            int iJ = str6 != null ? gl5.a.j(1, str6) + 0 : 0;
            String str7 = this.f411967e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f411968f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f411969g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f411970h) + gl5.a.e(6, this.f411971i) + gl5.a.e(7, this.f411972m);
            String str10 = this.f411973n;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            int iE2 = iE + gl5.a.e(9, this.f411974o) + gl5.a.e(10, this.f411975p) + gl5.a.e(11, this.f411976q) + gl5.a.h(12, this.f411977r) + gl5.a.h(13, this.f411978s);
            nh5 nh5Var2 = this.f411979t;
            if (nh5Var2 != null) {
                iE2 += gl5.a.i(14, nh5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(15, this.f411980u);
            kc5 kc5Var2 = this.f411981v;
            if (kc5Var2 != null) {
                iE3 += gl5.a.i(16, kc5Var2.computeSize());
            }
            return iE3 + gl5.a.g(17, 8, this.f411982w) + gl5.a.e(18, this.f411983x) + gl5.a.e(22, this.f411984y) + gl5.a.e(23, this.f411985z) + gl5.a.e(24, this.A) + gl5.a.g(25, 8, this.B);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411982w.clear();
            this.B.clear();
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
        uu5 uu5Var = (uu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uu5Var.f411966d = aVar3.k(iIntValue);
                return 0;
            case 2:
                uu5Var.f411967e = aVar3.k(iIntValue);
                return 0;
            case 3:
                uu5Var.f411968f = aVar3.k(iIntValue);
                return 0;
            case 4:
                uu5Var.f411969g = aVar3.k(iIntValue);
                return 0;
            case 5:
                uu5Var.f411970h = aVar3.g(iIntValue);
                return 0;
            case 6:
                uu5Var.f411971i = aVar3.g(iIntValue);
                return 0;
            case 7:
                uu5Var.f411972m = aVar3.g(iIntValue);
                return 0;
            case 8:
                uu5Var.f411973n = aVar3.k(iIntValue);
                return 0;
            case 9:
                uu5Var.f411974o = aVar3.g(iIntValue);
                return 0;
            case 10:
                uu5Var.f411975p = aVar3.g(iIntValue);
                return 0;
            case 11:
                uu5Var.f411976q = aVar3.g(iIntValue);
                return 0;
            case 12:
                uu5Var.f411977r = aVar3.i(iIntValue);
                return 0;
            case 13:
                uu5Var.f411978s = aVar3.i(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    uu5Var.f411979t = nh5Var3;
                }
                return 0;
            case 15:
                uu5Var.f411980u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    kc5 kc5Var3 = new kc5();
                    if (bArr3 != null && bArr3.length > 0) {
                        kc5Var3.parseFrom(bArr3);
                    }
                    uu5Var.f411981v = kc5Var3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    tv5 tv5Var = new tv5();
                    if (bArr4 != null && bArr4.length > 0) {
                        tv5Var.parseFrom(bArr4);
                    }
                    uu5Var.f411982w.add(tv5Var);
                }
                return 0;
            case 18:
                uu5Var.f411983x = aVar3.g(iIntValue);
                return 0;
            case 19:
            case 20:
            case 21:
            default:
                return -1;
            case 22:
                uu5Var.f411984y = aVar3.g(iIntValue);
                return 0;
            case 23:
                uu5Var.f411985z = aVar3.g(iIntValue);
                return 0;
            case 24:
                uu5Var.A = aVar3.g(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    lv5 lv5Var = new lv5();
                    if (bArr5 != null && bArr5.length > 0) {
                        lv5Var.parseFrom(bArr5);
                    }
                    uu5Var.B.add(lv5Var);
                }
                return 0;
        }
    }
}
