package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m1 extends com.tencent.mm.protobuf.f {
    public static final m1 G = new m1();
    public String A;
    public d4 B;
    public int C;
    public l1 D;
    public l1 E;
    public l1 F;

    /* renamed from: d, reason: collision with root package name */
    public d0 f203301d = d0.f203106f;

    /* renamed from: e, reason: collision with root package name */
    public e0 f203302e = e0.f203128i;

    /* renamed from: f, reason: collision with root package name */
    public k0 f203303f = k0.f203266n;

    /* renamed from: g, reason: collision with root package name */
    public u0 f203304g;

    /* renamed from: h, reason: collision with root package name */
    public m0 f203305h;

    /* renamed from: i, reason: collision with root package name */
    public u0 f203306i;

    /* renamed from: m, reason: collision with root package name */
    public v1 f203307m;

    /* renamed from: n, reason: collision with root package name */
    public int f203308n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f203309o;

    /* renamed from: p, reason: collision with root package name */
    public int f203310p;

    /* renamed from: q, reason: collision with root package name */
    public h3 f203311q;

    /* renamed from: r, reason: collision with root package name */
    public String f203312r;

    /* renamed from: s, reason: collision with root package name */
    public a2 f203313s;

    /* renamed from: t, reason: collision with root package name */
    public c2 f203314t;

    /* renamed from: u, reason: collision with root package name */
    public int f203315u;

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f203316v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f203317w;

    /* renamed from: x, reason: collision with root package name */
    public j3 f203318x;

    /* renamed from: y, reason: collision with root package name */
    public d1 f203319y;

    /* renamed from: z, reason: collision with root package name */
    public j1 f203320z;

    public m1() {
        u0 u0Var = u0.f203522m;
        this.f203304g = u0Var;
        this.f203305h = m0.f203297g;
        this.f203306i = u0Var;
        this.f203307m = v1.f203581g;
        this.f203308n = 0;
        this.f203309o = new LinkedList();
        this.f203310p = 0;
        this.f203311q = h3.f203213m;
        this.f203312r = "";
        this.f203313s = a2.f203026f;
        this.f203314t = c2.f203094f;
        this.f203315u = 0;
        this.f203316v = new LinkedList();
        this.f203317w = false;
        this.f203318x = j3.f203263f;
        this.f203319y = d1.f203109f;
        this.f203320z = j1.f203255g;
        this.A = "";
        this.B = d4.f203119o;
        this.C = 0;
        l1 l1Var = l1.f203288g;
        this.D = l1Var;
        this.E = l1Var;
        this.F = l1Var;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) fVar;
        return oy0.f.a(this.f203301d, m1Var.f203301d) && oy0.f.a(this.f203302e, m1Var.f203302e) && oy0.f.a(this.f203303f, m1Var.f203303f) && oy0.f.a(this.f203304g, m1Var.f203304g) && oy0.f.a(this.f203305h, m1Var.f203305h) && oy0.f.a(this.f203306i, m1Var.f203306i) && oy0.f.a(this.f203307m, m1Var.f203307m) && oy0.f.a(Integer.valueOf(this.f203308n), Integer.valueOf(m1Var.f203308n)) && oy0.f.a(this.f203309o, m1Var.f203309o) && oy0.f.a(Integer.valueOf(this.f203310p), Integer.valueOf(m1Var.f203310p)) && oy0.f.a(this.f203311q, m1Var.f203311q) && oy0.f.a(this.f203312r, m1Var.f203312r) && oy0.f.a(this.f203313s, m1Var.f203313s) && oy0.f.a(this.f203314t, m1Var.f203314t) && oy0.f.a(Integer.valueOf(this.f203315u), Integer.valueOf(m1Var.f203315u)) && oy0.f.a(this.f203316v, m1Var.f203316v) && oy0.f.a(Boolean.valueOf(this.f203317w), Boolean.valueOf(m1Var.f203317w)) && oy0.f.a(this.f203318x, m1Var.f203318x) && oy0.f.a(this.f203319y, m1Var.f203319y) && oy0.f.a(this.f203320z, m1Var.f203320z) && oy0.f.a(this.A, m1Var.A) && oy0.f.a(this.B, m1Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(m1Var.C)) && oy0.f.a(this.D, m1Var.D) && oy0.f.a(this.E, m1Var.E) && oy0.f.a(this.F, m1Var.F);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203316v;
        LinkedList linkedList2 = this.f203309o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            d0 d0Var = this.f203301d;
            if (d0Var != null) {
                aVar.i(1, d0Var.computeSize());
                this.f203301d.writeFields(aVar);
            }
            e0 e0Var = this.f203302e;
            if (e0Var != null) {
                aVar.i(2, e0Var.computeSize());
                this.f203302e.writeFields(aVar);
            }
            k0 k0Var = this.f203303f;
            if (k0Var != null) {
                aVar.i(3, k0Var.computeSize());
                this.f203303f.writeFields(aVar);
            }
            u0 u0Var = this.f203304g;
            if (u0Var != null) {
                aVar.i(4, u0Var.computeSize());
                this.f203304g.writeFields(aVar);
            }
            m0 m0Var = this.f203305h;
            if (m0Var != null) {
                aVar.i(5, m0Var.computeSize());
                this.f203305h.writeFields(aVar);
            }
            u0 u0Var2 = this.f203306i;
            if (u0Var2 != null) {
                aVar.i(6, u0Var2.computeSize());
                this.f203306i.writeFields(aVar);
            }
            v1 v1Var = this.f203307m;
            if (v1Var != null) {
                aVar.i(7, v1Var.computeSize());
                this.f203307m.writeFields(aVar);
            }
            aVar.e(8, this.f203308n);
            aVar.g(9, 8, linkedList2);
            aVar.e(10, this.f203310p);
            h3 h3Var = this.f203311q;
            if (h3Var != null) {
                aVar.i(11, h3Var.computeSize());
                this.f203311q.writeFields(aVar);
            }
            String str = this.f203312r;
            if (str != null) {
                aVar.j(12, str);
            }
            a2 a2Var = this.f203313s;
            if (a2Var != null) {
                aVar.i(13, a2Var.computeSize());
                this.f203313s.writeFields(aVar);
            }
            c2 c2Var = this.f203314t;
            if (c2Var != null) {
                aVar.i(14, c2Var.computeSize());
                this.f203314t.writeFields(aVar);
            }
            aVar.e(17, this.f203315u);
            aVar.g(20, 8, linkedList);
            aVar.a(21, this.f203317w);
            j3 j3Var = this.f203318x;
            if (j3Var != null) {
                aVar.i(22, j3Var.computeSize());
                this.f203318x.writeFields(aVar);
            }
            d1 d1Var = this.f203319y;
            if (d1Var != null) {
                aVar.i(23, d1Var.computeSize());
                this.f203319y.writeFields(aVar);
            }
            j1 j1Var = this.f203320z;
            if (j1Var != null) {
                aVar.i(24, j1Var.computeSize());
                this.f203320z.writeFields(aVar);
            }
            String str2 = this.A;
            if (str2 != null) {
                aVar.j(25, str2);
            }
            d4 d4Var = this.B;
            if (d4Var != null) {
                aVar.i(26, d4Var.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.e(27, this.C);
            l1 l1Var = this.D;
            if (l1Var != null) {
                aVar.i(31, l1Var.computeSize());
                this.D.writeFields(aVar);
            }
            l1 l1Var2 = this.E;
            if (l1Var2 != null) {
                aVar.i(32, l1Var2.computeSize());
                this.E.writeFields(aVar);
            }
            l1 l1Var3 = this.F;
            if (l1Var3 != null) {
                aVar.i(33, l1Var3.computeSize());
                this.F.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            d0 d0Var2 = this.f203301d;
            int i17 = d0Var2 != null ? gl5.a.i(1, d0Var2.computeSize()) + 0 : 0;
            e0 e0Var2 = this.f203302e;
            if (e0Var2 != null) {
                i17 += gl5.a.i(2, e0Var2.computeSize());
            }
            k0 k0Var2 = this.f203303f;
            if (k0Var2 != null) {
                i17 += gl5.a.i(3, k0Var2.computeSize());
            }
            u0 u0Var3 = this.f203304g;
            if (u0Var3 != null) {
                i17 += gl5.a.i(4, u0Var3.computeSize());
            }
            m0 m0Var2 = this.f203305h;
            if (m0Var2 != null) {
                i17 += gl5.a.i(5, m0Var2.computeSize());
            }
            u0 u0Var4 = this.f203306i;
            if (u0Var4 != null) {
                i17 += gl5.a.i(6, u0Var4.computeSize());
            }
            v1 v1Var2 = this.f203307m;
            if (v1Var2 != null) {
                i17 += gl5.a.i(7, v1Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(8, this.f203308n) + gl5.a.g(9, 8, linkedList2) + gl5.a.e(10, this.f203310p);
            h3 h3Var2 = this.f203311q;
            if (h3Var2 != null) {
                iE += gl5.a.i(11, h3Var2.computeSize());
            }
            String str3 = this.f203312r;
            if (str3 != null) {
                iE += gl5.a.j(12, str3);
            }
            a2 a2Var2 = this.f203313s;
            if (a2Var2 != null) {
                iE += gl5.a.i(13, a2Var2.computeSize());
            }
            c2 c2Var2 = this.f203314t;
            if (c2Var2 != null) {
                iE += gl5.a.i(14, c2Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(17, this.f203315u) + gl5.a.g(20, 8, linkedList) + gl5.a.a(21, this.f203317w);
            j3 j3Var2 = this.f203318x;
            if (j3Var2 != null) {
                iE2 += gl5.a.i(22, j3Var2.computeSize());
            }
            d1 d1Var2 = this.f203319y;
            if (d1Var2 != null) {
                iE2 += gl5.a.i(23, d1Var2.computeSize());
            }
            j1 j1Var2 = this.f203320z;
            if (j1Var2 != null) {
                iE2 += gl5.a.i(24, j1Var2.computeSize());
            }
            String str4 = this.A;
            if (str4 != null) {
                iE2 += gl5.a.j(25, str4);
            }
            d4 d4Var2 = this.B;
            if (d4Var2 != null) {
                iE2 += gl5.a.i(26, d4Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(27, this.C);
            l1 l1Var4 = this.D;
            if (l1Var4 != null) {
                iE3 += gl5.a.i(31, l1Var4.computeSize());
            }
            l1 l1Var5 = this.E;
            if (l1Var5 != null) {
                iE3 += gl5.a.i(32, l1Var5.computeSize());
            }
            l1 l1Var6 = this.F;
            return l1Var6 != null ? iE3 + gl5.a.i(33, l1Var6.computeSize()) : iE3;
        }
        if (i16 == 2) {
            linkedList2.clear();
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    d0 d0Var3 = new d0();
                    if (bArr != null && bArr.length > 0) {
                        d0Var3.parseFrom(bArr);
                    }
                    this.f203301d = d0Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    e0 e0Var3 = new e0();
                    if (bArr2 != null && bArr2.length > 0) {
                        e0Var3.parseFrom(bArr2);
                    }
                    this.f203302e = e0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    k0 k0Var3 = new k0();
                    if (bArr3 != null && bArr3.length > 0) {
                        k0Var3.parseFrom(bArr3);
                    }
                    this.f203303f = k0Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    u0 u0Var5 = new u0();
                    if (bArr4 != null && bArr4.length > 0) {
                        u0Var5.parseFrom(bArr4);
                    }
                    this.f203304g = u0Var5;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    m0 m0Var3 = new m0();
                    if (bArr5 != null && bArr5.length > 0) {
                        m0Var3.parseFrom(bArr5);
                    }
                    this.f203305h = m0Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    u0 u0Var6 = new u0();
                    if (bArr6 != null && bArr6.length > 0) {
                        u0Var6.parseFrom(bArr6);
                    }
                    this.f203306i = u0Var6;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    v1 v1Var3 = new v1();
                    if (bArr7 != null && bArr7.length > 0) {
                        v1Var3.parseFrom(bArr7);
                    }
                    this.f203307m = v1Var3;
                }
                return 0;
            case 8:
                this.f203308n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    k1 k1Var = new k1();
                    if (bArr8 != null && bArr8.length > 0) {
                        k1Var.parseFrom(bArr8);
                    }
                    linkedList2.add(k1Var);
                }
                return 0;
            case 10:
                this.f203310p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    h3 h3Var3 = new h3();
                    if (bArr9 != null && bArr9.length > 0) {
                        h3Var3.parseFrom(bArr9);
                    }
                    this.f203311q = h3Var3;
                }
                return 0;
            case 12:
                this.f203312r = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    a2 a2Var3 = new a2();
                    if (bArr10 != null && bArr10.length > 0) {
                        a2Var3.parseFrom(bArr10);
                    }
                    this.f203313s = a2Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    c2 c2Var3 = new c2();
                    if (bArr11 != null && bArr11.length > 0) {
                        c2Var3.parseFrom(bArr11);
                    }
                    this.f203314t = c2Var3;
                }
                return 0;
            case 15:
            case 16:
            case 18:
            case 19:
            case 28:
            case 29:
            case 30:
            default:
                return -1;
            case 17:
                this.f203315u = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    i1 i1Var = new i1();
                    if (bArr12 != null && bArr12.length > 0) {
                        i1Var.parseFrom(bArr12);
                    }
                    linkedList.add(i1Var);
                }
                return 0;
            case 21:
                this.f203317w = aVar3.c(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    j3 j3Var3 = new j3();
                    if (bArr13 != null && bArr13.length > 0) {
                        j3Var3.parseFrom(bArr13);
                    }
                    this.f203318x = j3Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    d1 d1Var3 = new d1();
                    if (bArr14 != null && bArr14.length > 0) {
                        d1Var3.parseFrom(bArr14);
                    }
                    this.f203319y = d1Var3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    j1 j1Var3 = new j1();
                    if (bArr15 != null && bArr15.length > 0) {
                        j1Var3.parseFrom(bArr15);
                    }
                    this.f203320z = j1Var3;
                }
                return 0;
            case 25:
                this.A = aVar3.k(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    d4 d4Var3 = new d4();
                    if (bArr16 != null && bArr16.length > 0) {
                        d4Var3.parseFrom(bArr16);
                    }
                    this.B = d4Var3;
                }
                return 0;
            case 27:
                this.C = aVar3.g(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                    l1 l1Var7 = new l1();
                    if (bArr17 != null && bArr17.length > 0) {
                        l1Var7.parseFrom(bArr17);
                    }
                    this.D = l1Var7;
                }
                return 0;
            case 32:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i59);
                    l1 l1Var8 = new l1();
                    if (bArr18 != null && bArr18.length > 0) {
                        l1Var8.parseFrom(bArr18);
                    }
                    this.E = l1Var8;
                }
                return 0;
            case 33:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i66);
                    l1 l1Var9 = new l1();
                    if (bArr19 != null && bArr19.length > 0) {
                        l1Var9.parseFrom(bArr19);
                    }
                    this.F = l1Var9;
                }
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (m1) super.parseFrom(bArr);
    }
}
