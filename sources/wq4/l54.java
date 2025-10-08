package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l54 extends com.tencent.mm.protobuf.f {
    public a54 A;
    public h54 B;
    public boolean C;
    public String D;
    public n54 E;
    public c54 F;

    /* renamed from: d, reason: collision with root package name */
    public String f403761d;

    /* renamed from: e, reason: collision with root package name */
    public int f403762e;

    /* renamed from: f, reason: collision with root package name */
    public r54 f403763f;

    /* renamed from: g, reason: collision with root package name */
    public f54 f403764g;

    /* renamed from: h, reason: collision with root package name */
    public String f403765h;

    /* renamed from: i, reason: collision with root package name */
    public int f403766i;

    /* renamed from: m, reason: collision with root package name */
    public String f403767m;

    /* renamed from: n, reason: collision with root package name */
    public m54 f403768n;

    /* renamed from: o, reason: collision with root package name */
    public String f403769o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f403770p;

    /* renamed from: q, reason: collision with root package name */
    public i54 f403771q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f403772r;

    /* renamed from: s, reason: collision with root package name */
    public String f403773s;

    /* renamed from: t, reason: collision with root package name */
    public String f403774t;

    /* renamed from: u, reason: collision with root package name */
    public String f403775u;

    /* renamed from: v, reason: collision with root package name */
    public int f403776v;

    /* renamed from: w, reason: collision with root package name */
    public long f403777w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f403778x;

    /* renamed from: y, reason: collision with root package name */
    public o54 f403779y;

    /* renamed from: z, reason: collision with root package name */
    public p54 f403780z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l54)) {
            return false;
        }
        l54 l54Var = (l54) fVar;
        return oy0.f.a(this.f403761d, l54Var.f403761d) && oy0.f.a(Integer.valueOf(this.f403762e), Integer.valueOf(l54Var.f403762e)) && oy0.f.a(this.f403763f, l54Var.f403763f) && oy0.f.a(this.f403764g, l54Var.f403764g) && oy0.f.a(this.f403765h, l54Var.f403765h) && oy0.f.a(Integer.valueOf(this.f403766i), Integer.valueOf(l54Var.f403766i)) && oy0.f.a(this.f403767m, l54Var.f403767m) && oy0.f.a(this.f403768n, l54Var.f403768n) && oy0.f.a(this.f403769o, l54Var.f403769o) && oy0.f.a(Boolean.valueOf(this.f403770p), Boolean.valueOf(l54Var.f403770p)) && oy0.f.a(this.f403771q, l54Var.f403771q) && oy0.f.a(Boolean.valueOf(this.f403772r), Boolean.valueOf(l54Var.f403772r)) && oy0.f.a(this.f403773s, l54Var.f403773s) && oy0.f.a(this.f403774t, l54Var.f403774t) && oy0.f.a(this.f403775u, l54Var.f403775u) && oy0.f.a(Integer.valueOf(this.f403776v), Integer.valueOf(l54Var.f403776v)) && oy0.f.a(Long.valueOf(this.f403777w), Long.valueOf(l54Var.f403777w)) && oy0.f.a(Boolean.valueOf(this.f403778x), Boolean.valueOf(l54Var.f403778x)) && oy0.f.a(this.f403779y, l54Var.f403779y) && oy0.f.a(this.f403780z, l54Var.f403780z) && oy0.f.a(this.A, l54Var.A) && oy0.f.a(this.B, l54Var.B) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(l54Var.C)) && oy0.f.a(this.D, l54Var.D) && oy0.f.a(this.E, l54Var.E) && oy0.f.a(this.F, l54Var.F);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403761d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403762e);
            r54 r54Var = this.f403763f;
            if (r54Var != null) {
                aVar.i(3, r54Var.computeSize());
                this.f403763f.writeFields(aVar);
            }
            f54 f54Var = this.f403764g;
            if (f54Var != null) {
                aVar.i(4, f54Var.computeSize());
                this.f403764g.writeFields(aVar);
            }
            String str2 = this.f403765h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f403766i);
            String str3 = this.f403767m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            m54 m54Var = this.f403768n;
            if (m54Var != null) {
                aVar.i(8, m54Var.computeSize());
                this.f403768n.writeFields(aVar);
            }
            String str4 = this.f403769o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.a(10, this.f403770p);
            i54 i54Var = this.f403771q;
            if (i54Var != null) {
                aVar.i(11, i54Var.computeSize());
                this.f403771q.writeFields(aVar);
            }
            aVar.a(12, this.f403772r);
            String str5 = this.f403773s;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f403774t;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            String str7 = this.f403775u;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            aVar.e(16, this.f403776v);
            aVar.h(17, this.f403777w);
            aVar.a(18, this.f403778x);
            o54 o54Var = this.f403779y;
            if (o54Var != null) {
                aVar.i(101, o54Var.computeSize());
                this.f403779y.writeFields(aVar);
            }
            p54 p54Var = this.f403780z;
            if (p54Var != null) {
                aVar.i(106, p54Var.computeSize());
                this.f403780z.writeFields(aVar);
            }
            a54 a54Var = this.A;
            if (a54Var != null) {
                aVar.i(102, a54Var.computeSize());
                this.A.writeFields(aVar);
            }
            h54 h54Var = this.B;
            if (h54Var != null) {
                aVar.i(103, h54Var.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.a(107, this.C);
            String str8 = this.D;
            if (str8 != null) {
                aVar.j(108, str8);
            }
            n54 n54Var = this.E;
            if (n54Var != null) {
                aVar.i(104, n54Var.computeSize());
                this.E.writeFields(aVar);
            }
            c54 c54Var = this.F;
            if (c54Var != null) {
                aVar.i(105, c54Var.computeSize());
                this.F.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f403761d;
            int iJ = (str9 != null ? gl5.a.j(1, str9) + 0 : 0) + gl5.a.e(2, this.f403762e);
            r54 r54Var2 = this.f403763f;
            if (r54Var2 != null) {
                iJ += gl5.a.i(3, r54Var2.computeSize());
            }
            f54 f54Var2 = this.f403764g;
            if (f54Var2 != null) {
                iJ += gl5.a.i(4, f54Var2.computeSize());
            }
            String str10 = this.f403765h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            int iE = iJ + gl5.a.e(6, this.f403766i);
            String str11 = this.f403767m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            m54 m54Var2 = this.f403768n;
            if (m54Var2 != null) {
                iE += gl5.a.i(8, m54Var2.computeSize());
            }
            String str12 = this.f403769o;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            int iA = iE + gl5.a.a(10, this.f403770p);
            i54 i54Var2 = this.f403771q;
            if (i54Var2 != null) {
                iA += gl5.a.i(11, i54Var2.computeSize());
            }
            int iA2 = iA + gl5.a.a(12, this.f403772r);
            String str13 = this.f403773s;
            if (str13 != null) {
                iA2 += gl5.a.j(13, str13);
            }
            String str14 = this.f403774t;
            if (str14 != null) {
                iA2 += gl5.a.j(14, str14);
            }
            String str15 = this.f403775u;
            if (str15 != null) {
                iA2 += gl5.a.j(15, str15);
            }
            int iE2 = iA2 + gl5.a.e(16, this.f403776v) + gl5.a.h(17, this.f403777w) + gl5.a.a(18, this.f403778x);
            o54 o54Var2 = this.f403779y;
            if (o54Var2 != null) {
                iE2 += gl5.a.i(101, o54Var2.computeSize());
            }
            p54 p54Var2 = this.f403780z;
            if (p54Var2 != null) {
                iE2 += gl5.a.i(106, p54Var2.computeSize());
            }
            a54 a54Var2 = this.A;
            if (a54Var2 != null) {
                iE2 += gl5.a.i(102, a54Var2.computeSize());
            }
            h54 h54Var2 = this.B;
            if (h54Var2 != null) {
                iE2 += gl5.a.i(103, h54Var2.computeSize());
            }
            int iA3 = iE2 + gl5.a.a(107, this.C);
            String str16 = this.D;
            if (str16 != null) {
                iA3 += gl5.a.j(108, str16);
            }
            n54 n54Var2 = this.E;
            if (n54Var2 != null) {
                iA3 += gl5.a.i(104, n54Var2.computeSize());
            }
            c54 c54Var2 = this.F;
            return c54Var2 != null ? iA3 + gl5.a.i(105, c54Var2.computeSize()) : iA3;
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
        l54 l54Var = (l54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l54Var.f403761d = aVar3.k(iIntValue);
                return 0;
            case 2:
                l54Var.f403762e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    r54 r54Var3 = new r54();
                    if (bArr != null && bArr.length > 0) {
                        r54Var3.parseFrom(bArr);
                    }
                    l54Var.f403763f = r54Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    f54 f54Var3 = new f54();
                    if (bArr2 != null && bArr2.length > 0) {
                        f54Var3.parseFrom(bArr2);
                    }
                    l54Var.f403764g = f54Var3;
                }
                return 0;
            case 5:
                l54Var.f403765h = aVar3.k(iIntValue);
                return 0;
            case 6:
                l54Var.f403766i = aVar3.g(iIntValue);
                return 0;
            case 7:
                l54Var.f403767m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    m54 m54Var3 = new m54();
                    if (bArr3 != null && bArr3.length > 0) {
                        m54Var3.parseFrom(bArr3);
                    }
                    l54Var.f403768n = m54Var3;
                }
                return 0;
            case 9:
                l54Var.f403769o = aVar3.k(iIntValue);
                return 0;
            case 10:
                l54Var.f403770p = aVar3.c(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    i54 i54Var3 = new i54();
                    if (bArr4 != null && bArr4.length > 0) {
                        i54Var3.parseFrom(bArr4);
                    }
                    l54Var.f403771q = i54Var3;
                }
                return 0;
            case 12:
                l54Var.f403772r = aVar3.c(iIntValue);
                return 0;
            case 13:
                l54Var.f403773s = aVar3.k(iIntValue);
                return 0;
            case 14:
                l54Var.f403774t = aVar3.k(iIntValue);
                return 0;
            case 15:
                l54Var.f403775u = aVar3.k(iIntValue);
                return 0;
            case 16:
                l54Var.f403776v = aVar3.g(iIntValue);
                return 0;
            case 17:
                l54Var.f403777w = aVar3.i(iIntValue);
                return 0;
            case 18:
                l54Var.f403778x = aVar3.c(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i27 = 0; i27 < size5; i27++) {
                            byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                            o54 o54Var3 = new o54();
                            if (bArr5 != null && bArr5.length > 0) {
                                o54Var3.parseFrom(bArr5);
                            }
                            l54Var.f403779y = o54Var3;
                        }
                        return 0;
                    case 102:
                        LinkedList linkedListJ6 = aVar3.j(iIntValue);
                        int size6 = linkedListJ6.size();
                        for (int i28 = 0; i28 < size6; i28++) {
                            byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                            a54 a54Var3 = new a54();
                            if (bArr6 != null && bArr6.length > 0) {
                                a54Var3.parseFrom(bArr6);
                            }
                            l54Var.A = a54Var3;
                        }
                        return 0;
                    case 103:
                        LinkedList linkedListJ7 = aVar3.j(iIntValue);
                        int size7 = linkedListJ7.size();
                        for (int i29 = 0; i29 < size7; i29++) {
                            byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                            h54 h54Var3 = new h54();
                            if (bArr7 != null && bArr7.length > 0) {
                                h54Var3.parseFrom(bArr7);
                            }
                            l54Var.B = h54Var3;
                        }
                        return 0;
                    case 104:
                        LinkedList linkedListJ8 = aVar3.j(iIntValue);
                        int size8 = linkedListJ8.size();
                        for (int i36 = 0; i36 < size8; i36++) {
                            byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                            n54 n54Var3 = new n54();
                            if (bArr8 != null && bArr8.length > 0) {
                                n54Var3.parseFrom(bArr8);
                            }
                            l54Var.E = n54Var3;
                        }
                        return 0;
                    case 105:
                        LinkedList linkedListJ9 = aVar3.j(iIntValue);
                        int size9 = linkedListJ9.size();
                        for (int i37 = 0; i37 < size9; i37++) {
                            byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                            c54 c54Var3 = new c54();
                            if (bArr9 != null && bArr9.length > 0) {
                                c54Var3.parseFrom(bArr9);
                            }
                            l54Var.F = c54Var3;
                        }
                        return 0;
                    case 106:
                        LinkedList linkedListJ10 = aVar3.j(iIntValue);
                        int size10 = linkedListJ10.size();
                        for (int i38 = 0; i38 < size10; i38++) {
                            byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                            p54 p54Var3 = new p54();
                            if (bArr10 != null && bArr10.length > 0) {
                                p54Var3.parseFrom(bArr10);
                            }
                            l54Var.f403780z = p54Var3;
                        }
                        return 0;
                    case 107:
                        l54Var.C = aVar3.c(iIntValue);
                        return 0;
                    case 108:
                        l54Var.D = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
