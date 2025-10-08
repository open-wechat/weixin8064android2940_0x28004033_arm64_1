package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public class x0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203611d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203612e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f203613f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203614g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203615h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203616i = "";

    /* renamed from: m, reason: collision with root package name */
    public int f203617m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f203618n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f203619o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f203620p = "";

    /* renamed from: q, reason: collision with root package name */
    public int f203621q = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f203622r = false;

    /* renamed from: s, reason: collision with root package name */
    public String f203623s = "";

    /* renamed from: t, reason: collision with root package name */
    public int f203624t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f203625u = 0;

    /* renamed from: v, reason: collision with root package name */
    public String f203626v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f203627w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f203628x = "";

    /* renamed from: y, reason: collision with root package name */
    public int f203629y = 0;

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f203630z = new LinkedList();
    public int A = 0;
    public String B = "";
    public boolean C = false;
    public boolean D = false;
    public k3 E = k3.f203283e;
    public int F = 0;
    public int G = 0;

    static {
        new x0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x0 parseFrom(byte[] bArr) {
        return (x0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) fVar;
        return oy0.f.a(this.f203611d, x0Var.f203611d) && oy0.f.a(this.f203612e, x0Var.f203612e) && oy0.f.a(Long.valueOf(this.f203613f), Long.valueOf(x0Var.f203613f)) && oy0.f.a(this.f203614g, x0Var.f203614g) && oy0.f.a(this.f203615h, x0Var.f203615h) && oy0.f.a(this.f203616i, x0Var.f203616i) && oy0.f.a(Integer.valueOf(this.f203617m), Integer.valueOf(x0Var.f203617m)) && oy0.f.a(Integer.valueOf(this.f203618n), Integer.valueOf(x0Var.f203618n)) && oy0.f.a(this.f203619o, x0Var.f203619o) && oy0.f.a(this.f203620p, x0Var.f203620p) && oy0.f.a(Integer.valueOf(this.f203621q), Integer.valueOf(x0Var.f203621q)) && oy0.f.a(Boolean.valueOf(this.f203622r), Boolean.valueOf(x0Var.f203622r)) && oy0.f.a(this.f203623s, x0Var.f203623s) && oy0.f.a(Integer.valueOf(this.f203624t), Integer.valueOf(x0Var.f203624t)) && oy0.f.a(Integer.valueOf(this.f203625u), Integer.valueOf(x0Var.f203625u)) && oy0.f.a(this.f203626v, x0Var.f203626v) && oy0.f.a(this.f203627w, x0Var.f203627w) && oy0.f.a(this.f203628x, x0Var.f203628x) && oy0.f.a(Integer.valueOf(this.f203629y), Integer.valueOf(x0Var.f203629y)) && oy0.f.a(this.f203630z, x0Var.f203630z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(x0Var.A)) && oy0.f.a(this.B, x0Var.B) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(x0Var.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(x0Var.D)) && oy0.f.a(this.E, x0Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(x0Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(x0Var.G));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203630z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203611d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203612e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f203613f);
            String str3 = this.f203614g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f203615h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f203616i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f203617m);
            aVar.e(8, this.f203618n);
            String str6 = this.f203619o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f203620p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f203621q);
            aVar.a(12, this.f203622r);
            String str8 = this.f203623s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.e(14, this.f203624t);
            aVar.e(15, this.f203625u);
            String str9 = this.f203626v;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f203627w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            String str11 = this.f203628x;
            if (str11 != null) {
                aVar.j(18, str11);
            }
            aVar.e(19, this.f203629y);
            aVar.g(20, 1, linkedList);
            aVar.e(21, this.A);
            String str12 = this.B;
            if (str12 != null) {
                aVar.j(22, str12);
            }
            aVar.a(23, this.C);
            aVar.a(24, this.D);
            k3 k3Var = this.E;
            if (k3Var != null) {
                aVar.i(25, k3Var.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.e(26, this.F);
            aVar.e(27, this.G);
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f203611d;
            int iJ = str13 != null ? gl5.a.j(1, str13) + 0 : 0;
            String str14 = this.f203612e;
            if (str14 != null) {
                iJ += gl5.a.j(2, str14);
            }
            int iH = iJ + gl5.a.h(3, this.f203613f);
            String str15 = this.f203614g;
            if (str15 != null) {
                iH += gl5.a.j(4, str15);
            }
            String str16 = this.f203615h;
            if (str16 != null) {
                iH += gl5.a.j(5, str16);
            }
            String str17 = this.f203616i;
            if (str17 != null) {
                iH += gl5.a.j(6, str17);
            }
            int iE = iH + gl5.a.e(7, this.f203617m) + gl5.a.e(8, this.f203618n);
            String str18 = this.f203619o;
            if (str18 != null) {
                iE += gl5.a.j(9, str18);
            }
            String str19 = this.f203620p;
            if (str19 != null) {
                iE += gl5.a.j(10, str19);
            }
            int iE2 = iE + gl5.a.e(11, this.f203621q) + gl5.a.a(12, this.f203622r);
            String str20 = this.f203623s;
            if (str20 != null) {
                iE2 += gl5.a.j(13, str20);
            }
            int iE3 = iE2 + gl5.a.e(14, this.f203624t) + gl5.a.e(15, this.f203625u);
            String str21 = this.f203626v;
            if (str21 != null) {
                iE3 += gl5.a.j(16, str21);
            }
            String str22 = this.f203627w;
            if (str22 != null) {
                iE3 += gl5.a.j(17, str22);
            }
            String str23 = this.f203628x;
            if (str23 != null) {
                iE3 += gl5.a.j(18, str23);
            }
            int iE4 = iE3 + gl5.a.e(19, this.f203629y) + gl5.a.g(20, 1, linkedList) + gl5.a.e(21, this.A);
            String str24 = this.B;
            if (str24 != null) {
                iE4 += gl5.a.j(22, str24);
            }
            int iA = iE4 + gl5.a.a(23, this.C) + gl5.a.a(24, this.D);
            k3 k3Var2 = this.E;
            if (k3Var2 != null) {
                iA += gl5.a.i(25, k3Var2.computeSize());
            }
            return iA + gl5.a.e(26, this.F) + gl5.a.e(27, this.G);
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
                this.f203611d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203612e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203613f = aVar3.i(iIntValue);
                return 0;
            case 4:
                this.f203614g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203615h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203616i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203617m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203618n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203619o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203620p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203621q = aVar3.g(iIntValue);
                return 0;
            case 12:
                this.f203622r = aVar3.c(iIntValue);
                return 0;
            case 13:
                this.f203623s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203624t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203625u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203626v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f203627w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f203628x = aVar3.k(iIntValue);
                return 0;
            case 19:
                this.f203629y = aVar3.g(iIntValue);
                return 0;
            case 20:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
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
                    k3 k3Var3 = new k3();
                    if (bArr != null && bArr.length > 0) {
                        k3Var3.parseFrom(bArr);
                    }
                    this.E = k3Var3;
                }
                return 0;
            case 26:
                this.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                this.G = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
