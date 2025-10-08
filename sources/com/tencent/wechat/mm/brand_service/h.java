package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public class h extends com.tencent.mm.protobuf.f {
    public static final h I = new h();

    /* renamed from: d, reason: collision with root package name */
    public long f203800d = 0;

    /* renamed from: e, reason: collision with root package name */
    public k f203801e = new k();

    /* renamed from: f, reason: collision with root package name */
    public String f203802f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f203803g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f203804h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f203805i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f203806m = 0;

    /* renamed from: n, reason: collision with root package name */
    public boolean f203807n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f203808o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f203809p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f203810q = false;

    /* renamed from: r, reason: collision with root package name */
    public String f203811r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f203812s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f203813t = "";

    /* renamed from: u, reason: collision with root package name */
    public int f203814u = 0;

    /* renamed from: v, reason: collision with root package name */
    public String f203815v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f203816w = "";

    /* renamed from: x, reason: collision with root package name */
    public int f203817x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int f203818y = 0;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203819z = com.tencent.mm.protobuf.g.f181695b;
    public long A = 0;
    public int B = 0;
    public int C = 0;
    public String D = "";
    public int E = 0;
    public long F = 0;
    public int G = 0;
    public String H = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h parseFrom(byte[] bArr) {
        return (h) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(Long.valueOf(this.f203800d), Long.valueOf(hVar.f203800d)) && oy0.f.a(this.f203801e, hVar.f203801e) && oy0.f.a(this.f203802f, hVar.f203802f) && oy0.f.a(Long.valueOf(this.f203803g), Long.valueOf(hVar.f203803g)) && oy0.f.a(Long.valueOf(this.f203804h), Long.valueOf(hVar.f203804h)) && oy0.f.a(Integer.valueOf(this.f203805i), Integer.valueOf(hVar.f203805i)) && oy0.f.a(Integer.valueOf(this.f203806m), Integer.valueOf(hVar.f203806m)) && oy0.f.a(Boolean.valueOf(this.f203807n), Boolean.valueOf(hVar.f203807n)) && oy0.f.a(Boolean.valueOf(this.f203808o), Boolean.valueOf(hVar.f203808o)) && oy0.f.a(Boolean.valueOf(this.f203809p), Boolean.valueOf(hVar.f203809p)) && oy0.f.a(Boolean.valueOf(this.f203810q), Boolean.valueOf(hVar.f203810q)) && oy0.f.a(this.f203811r, hVar.f203811r) && oy0.f.a(this.f203812s, hVar.f203812s) && oy0.f.a(this.f203813t, hVar.f203813t) && oy0.f.a(Integer.valueOf(this.f203814u), Integer.valueOf(hVar.f203814u)) && oy0.f.a(this.f203815v, hVar.f203815v) && oy0.f.a(this.f203816w, hVar.f203816w) && oy0.f.a(Integer.valueOf(this.f203817x), Integer.valueOf(hVar.f203817x)) && oy0.f.a(Integer.valueOf(this.f203818y), Integer.valueOf(hVar.f203818y)) && oy0.f.a(this.f203819z, hVar.f203819z) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(hVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(hVar.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(hVar.C)) && oy0.f.a(this.D, hVar.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(hVar.E)) && oy0.f.a(Long.valueOf(this.F), Long.valueOf(hVar.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(hVar.G)) && oy0.f.a(this.H, hVar.H);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203800d);
            k kVar = this.f203801e;
            if (kVar != null) {
                aVar.i(2, kVar.computeSize());
                this.f203801e.writeFields(aVar);
            }
            String str = this.f203802f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f203803g);
            aVar.h(5, this.f203804h);
            aVar.e(6, this.f203805i);
            aVar.e(7, this.f203806m);
            aVar.a(8, this.f203807n);
            aVar.a(9, this.f203808o);
            aVar.a(10, this.f203809p);
            aVar.a(11, this.f203810q);
            String str2 = this.f203811r;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            String str3 = this.f203812s;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            String str4 = this.f203813t;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            aVar.e(15, this.f203814u);
            String str5 = this.f203815v;
            if (str5 != null) {
                aVar.j(16, str5);
            }
            String str6 = this.f203816w;
            if (str6 != null) {
                aVar.j(17, str6);
            }
            aVar.e(19, this.f203817x);
            aVar.e(20, this.f203818y);
            com.tencent.mm.protobuf.g gVar = this.f203819z;
            if (gVar != null) {
                aVar.b(21, gVar);
            }
            aVar.h(22, this.A);
            aVar.e(23, this.B);
            aVar.e(24, this.C);
            String str7 = this.D;
            if (str7 != null) {
                aVar.j(25, str7);
            }
            aVar.e(26, this.E);
            aVar.h(27, this.F);
            aVar.e(28, this.G);
            String str8 = this.H;
            if (str8 != null) {
                aVar.j(29, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f203800d) + 0;
            k kVar2 = this.f203801e;
            if (kVar2 != null) {
                iH += gl5.a.i(2, kVar2.computeSize());
            }
            String str9 = this.f203802f;
            if (str9 != null) {
                iH += gl5.a.j(3, str9);
            }
            int iH2 = iH + gl5.a.h(4, this.f203803g) + gl5.a.h(5, this.f203804h) + gl5.a.e(6, this.f203805i) + gl5.a.e(7, this.f203806m) + gl5.a.a(8, this.f203807n) + gl5.a.a(9, this.f203808o) + gl5.a.a(10, this.f203809p) + gl5.a.a(11, this.f203810q);
            String str10 = this.f203811r;
            if (str10 != null) {
                iH2 += gl5.a.j(12, str10);
            }
            String str11 = this.f203812s;
            if (str11 != null) {
                iH2 += gl5.a.j(13, str11);
            }
            String str12 = this.f203813t;
            if (str12 != null) {
                iH2 += gl5.a.j(14, str12);
            }
            int iE = iH2 + gl5.a.e(15, this.f203814u);
            String str13 = this.f203815v;
            if (str13 != null) {
                iE += gl5.a.j(16, str13);
            }
            String str14 = this.f203816w;
            if (str14 != null) {
                iE += gl5.a.j(17, str14);
            }
            int iE2 = iE + gl5.a.e(19, this.f203817x) + gl5.a.e(20, this.f203818y);
            com.tencent.mm.protobuf.g gVar2 = this.f203819z;
            if (gVar2 != null) {
                iE2 += gl5.a.b(21, gVar2);
            }
            int iH3 = iE2 + gl5.a.h(22, this.A) + gl5.a.e(23, this.B) + gl5.a.e(24, this.C);
            String str15 = this.D;
            if (str15 != null) {
                iH3 += gl5.a.j(25, str15);
            }
            int iE3 = iH3 + gl5.a.e(26, this.E) + gl5.a.h(27, this.F) + gl5.a.e(28, this.G);
            String str16 = this.H;
            return str16 != null ? iE3 + gl5.a.j(29, str16) : iE3;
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
                this.f203800d = aVar3.i(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    k kVar3 = new k();
                    if (bArr != null && bArr.length > 0) {
                        kVar3.parseFrom(bArr);
                    }
                    this.f203801e = kVar3;
                }
                return 0;
            case 3:
                this.f203802f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203803g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f203804h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f203805i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203806m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203807n = aVar3.c(iIntValue);
                return 0;
            case 9:
                this.f203808o = aVar3.c(iIntValue);
                return 0;
            case 10:
                this.f203809p = aVar3.c(iIntValue);
                return 0;
            case 11:
                this.f203810q = aVar3.c(iIntValue);
                return 0;
            case 12:
                this.f203811r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f203812s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203813t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f203814u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203815v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f203816w = aVar3.k(iIntValue);
                return 0;
            case 18:
            default:
                return -1;
            case 19:
                this.f203817x = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f203818y = aVar3.g(iIntValue);
                return 0;
            case 21:
                this.f203819z = aVar3.d(iIntValue);
                return 0;
            case 22:
                this.A = aVar3.i(iIntValue);
                return 0;
            case 23:
                this.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                this.C = aVar3.g(iIntValue);
                return 0;
            case 25:
                this.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                this.E = aVar3.g(iIntValue);
                return 0;
            case 27:
                this.F = aVar3.i(iIntValue);
                return 0;
            case 28:
                this.G = aVar3.g(iIntValue);
                return 0;
            case 29:
                this.H = aVar3.k(iIntValue);
                return 0;
        }
    }
}
