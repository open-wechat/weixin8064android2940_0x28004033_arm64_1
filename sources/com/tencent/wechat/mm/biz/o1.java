package com.tencent.wechat.mm.biz;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o1 extends com.tencent.mm.protobuf.f {
    public static final o1 T = new o1();

    /* renamed from: d */
    public String f203348d = "";

    /* renamed from: e */
    public final LinkedList f203349e = new LinkedList();

    /* renamed from: f */
    public int f203350f = 0;

    /* renamed from: g */
    public int f203351g = 0;

    /* renamed from: h */
    public long f203352h = 0;

    /* renamed from: i */
    public int f203353i = 0;

    /* renamed from: m */
    public String f203354m = "";

    /* renamed from: n */
    public int f203355n = 0;

    /* renamed from: o */
    public String f203356o = "";

    /* renamed from: p */
    public String f203357p = "";

    /* renamed from: q */
    public String f203358q = "";

    /* renamed from: r */
    public int f203359r = 0;

    /* renamed from: s */
    public final LinkedList f203360s = new LinkedList();

    /* renamed from: t */
    public int f203361t = 0;

    /* renamed from: u */
    public String f203362u = "";

    /* renamed from: v */
    public String f203363v = "";

    /* renamed from: w */
    public String f203364w = "";

    /* renamed from: x */
    public d3 f203365x = d3.f203113i;

    /* renamed from: y */
    public int f203366y = 0;

    /* renamed from: z */
    public int f203367z = 0;
    public t3 A = t3.f203519f;
    public int B = 0;
    public String C = "";
    public String D = "";
    public int E = 0;
    public r1 F = r1.f203463f;
    public int G = 0;
    public int H = 0;
    public String I = "";

    /* renamed from: J */
    public int f203347J = 0;
    public int K = 0;
    public boolean L = false;
    public boolean M = false;
    public String N = "";
    public n1 P = n1.f203335h;
    public boolean Q = false;
    public boolean R = false;
    public m3 S = m3.f203328e;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public o1 parseFrom(byte[] bArr) {
        return (o1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) fVar;
        return oy0.f.a(this.f203348d, o1Var.f203348d) && oy0.f.a(this.f203349e, o1Var.f203349e) && oy0.f.a(Integer.valueOf(this.f203350f), Integer.valueOf(o1Var.f203350f)) && oy0.f.a(Integer.valueOf(this.f203351g), Integer.valueOf(o1Var.f203351g)) && oy0.f.a(Long.valueOf(this.f203352h), Long.valueOf(o1Var.f203352h)) && oy0.f.a(Integer.valueOf(this.f203353i), Integer.valueOf(o1Var.f203353i)) && oy0.f.a(this.f203354m, o1Var.f203354m) && oy0.f.a(Integer.valueOf(this.f203355n), Integer.valueOf(o1Var.f203355n)) && oy0.f.a(this.f203356o, o1Var.f203356o) && oy0.f.a(this.f203357p, o1Var.f203357p) && oy0.f.a(this.f203358q, o1Var.f203358q) && oy0.f.a(Integer.valueOf(this.f203359r), Integer.valueOf(o1Var.f203359r)) && oy0.f.a(this.f203360s, o1Var.f203360s) && oy0.f.a(Integer.valueOf(this.f203361t), Integer.valueOf(o1Var.f203361t)) && oy0.f.a(this.f203362u, o1Var.f203362u) && oy0.f.a(this.f203363v, o1Var.f203363v) && oy0.f.a(this.f203364w, o1Var.f203364w) && oy0.f.a(this.f203365x, o1Var.f203365x) && oy0.f.a(Integer.valueOf(this.f203366y), Integer.valueOf(o1Var.f203366y)) && oy0.f.a(Integer.valueOf(this.f203367z), Integer.valueOf(o1Var.f203367z)) && oy0.f.a(this.A, o1Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(o1Var.B)) && oy0.f.a(this.C, o1Var.C) && oy0.f.a(this.D, o1Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(o1Var.E)) && oy0.f.a(this.F, o1Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(o1Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(o1Var.H)) && oy0.f.a(this.I, o1Var.I) && oy0.f.a(Integer.valueOf(this.f203347J), Integer.valueOf(o1Var.f203347J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(o1Var.K)) && oy0.f.a(Boolean.valueOf(this.L), Boolean.valueOf(o1Var.L)) && oy0.f.a(Boolean.valueOf(this.M), Boolean.valueOf(o1Var.M)) && oy0.f.a(this.N, o1Var.N) && oy0.f.a(this.P, o1Var.P) && oy0.f.a(Boolean.valueOf(this.Q), Boolean.valueOf(o1Var.Q)) && oy0.f.a(Boolean.valueOf(this.R), Boolean.valueOf(o1Var.R)) && oy0.f.a(this.S, o1Var.S);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203360s;
        LinkedList linkedList2 = this.f203349e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203348d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            aVar.e(3, this.f203350f);
            aVar.e(4, this.f203351g);
            aVar.h(5, this.f203352h);
            aVar.e(6, this.f203353i);
            String str2 = this.f203354m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f203355n);
            String str3 = this.f203356o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f203357p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            String str5 = this.f203358q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            aVar.e(12, this.f203359r);
            aVar.g(13, 1, linkedList);
            aVar.e(14, this.f203361t);
            String str6 = this.f203362u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f203363v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            String str8 = this.f203364w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            d3 d3Var = this.f203365x;
            if (d3Var != null) {
                aVar.i(28, d3Var.computeSize());
                this.f203365x.writeFields(aVar);
            }
            aVar.e(29, this.f203366y);
            aVar.e(30, this.f203367z);
            t3 t3Var = this.A;
            if (t3Var != null) {
                aVar.i(31, t3Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.e(32, this.B);
            String str9 = this.C;
            if (str9 != null) {
                aVar.j(33, str9);
            }
            String str10 = this.D;
            if (str10 != null) {
                aVar.j(34, str10);
            }
            aVar.e(35, this.E);
            r1 r1Var = this.F;
            if (r1Var != null) {
                aVar.i(36, r1Var.computeSize());
                this.F.writeFields(aVar);
            }
            aVar.e(37, this.G);
            aVar.e(38, this.H);
            String str11 = this.I;
            if (str11 != null) {
                aVar.j(39, str11);
            }
            aVar.e(40, this.f203347J);
            aVar.e(41, this.K);
            aVar.a(42, this.L);
            aVar.a(43, this.M);
            String str12 = this.N;
            if (str12 != null) {
                aVar.j(47, str12);
            }
            n1 n1Var = this.P;
            if (n1Var != null) {
                aVar.i(48, n1Var.computeSize());
                this.P.writeFields(aVar);
            }
            aVar.a(49, this.Q);
            aVar.a(53, this.R);
            m3 m3Var = this.S;
            if (m3Var != null) {
                aVar.i(54, m3Var.computeSize());
                this.S.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f203348d;
            int iJ = (str13 != null ? gl5.a.j(1, str13) + 0 : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.e(3, this.f203350f) + gl5.a.e(4, this.f203351g) + gl5.a.h(5, this.f203352h) + gl5.a.e(6, this.f203353i);
            String str14 = this.f203354m;
            if (str14 != null) {
                iJ += gl5.a.j(7, str14);
            }
            int iE = iJ + gl5.a.e(8, this.f203355n);
            String str15 = this.f203356o;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            String str16 = this.f203357p;
            if (str16 != null) {
                iE += gl5.a.j(10, str16);
            }
            String str17 = this.f203358q;
            if (str17 != null) {
                iE += gl5.a.j(11, str17);
            }
            int iE2 = iE + gl5.a.e(12, this.f203359r) + gl5.a.g(13, 1, linkedList) + gl5.a.e(14, this.f203361t);
            String str18 = this.f203362u;
            if (str18 != null) {
                iE2 += gl5.a.j(15, str18);
            }
            String str19 = this.f203363v;
            if (str19 != null) {
                iE2 += gl5.a.j(16, str19);
            }
            String str20 = this.f203364w;
            if (str20 != null) {
                iE2 += gl5.a.j(17, str20);
            }
            d3 d3Var2 = this.f203365x;
            if (d3Var2 != null) {
                iE2 += gl5.a.i(28, d3Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(29, this.f203366y) + gl5.a.e(30, this.f203367z);
            t3 t3Var2 = this.A;
            if (t3Var2 != null) {
                iE3 += gl5.a.i(31, t3Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(32, this.B);
            String str21 = this.C;
            if (str21 != null) {
                iE4 += gl5.a.j(33, str21);
            }
            String str22 = this.D;
            if (str22 != null) {
                iE4 += gl5.a.j(34, str22);
            }
            int iE5 = iE4 + gl5.a.e(35, this.E);
            r1 r1Var2 = this.F;
            if (r1Var2 != null) {
                iE5 += gl5.a.i(36, r1Var2.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(37, this.G) + gl5.a.e(38, this.H);
            String str23 = this.I;
            if (str23 != null) {
                iE6 += gl5.a.j(39, str23);
            }
            int iE7 = iE6 + gl5.a.e(40, this.f203347J) + gl5.a.e(41, this.K) + gl5.a.a(42, this.L) + gl5.a.a(43, this.M);
            String str24 = this.N;
            if (str24 != null) {
                iE7 += gl5.a.j(47, str24);
            }
            n1 n1Var2 = this.P;
            if (n1Var2 != null) {
                iE7 += gl5.a.i(48, n1Var2.computeSize());
            }
            int iA = iE7 + gl5.a.a(49, this.Q) + gl5.a.a(53, this.R);
            m3 m3Var2 = this.S;
            return m3Var2 != null ? iA + gl5.a.i(54, m3Var2.computeSize()) : iA;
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
        if (iIntValue == 53) {
            this.R = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 54) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                m3 m3Var3 = new m3();
                if (bArr != null && bArr.length > 0) {
                    m3Var3.parseFrom(bArr);
                }
                this.S = m3Var3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f203348d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    p1 p1Var = new p1();
                    if (bArr2 != null && bArr2.length > 0) {
                        p1Var.parseFrom(bArr2);
                    }
                    linkedList2.add(p1Var);
                }
                return 0;
            case 3:
                this.f203350f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203351g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203352h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f203353i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203354m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203355n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203356o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203357p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203358q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f203359r = aVar3.g(iIntValue);
                return 0;
            case 13:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 14:
                this.f203361t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203362u = aVar3.k(iIntValue);
                return 0;
            case 16:
                this.f203363v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f203364w = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 28:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                            d3 d3Var3 = new d3();
                            if (bArr3 != null && bArr3.length > 0) {
                                d3Var3.parseFrom(bArr3);
                            }
                            this.f203365x = d3Var3;
                        }
                        return 0;
                    case 29:
                        this.f203366y = aVar3.g(iIntValue);
                        return 0;
                    case 30:
                        this.f203367z = aVar3.g(iIntValue);
                        return 0;
                    case 31:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i26 = 0; i26 < size4; i26++) {
                            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                            t3 t3Var3 = new t3();
                            if (bArr4 != null && bArr4.length > 0) {
                                t3Var3.parseFrom(bArr4);
                            }
                            this.A = t3Var3;
                        }
                        return 0;
                    case 32:
                        this.B = aVar3.g(iIntValue);
                        return 0;
                    case 33:
                        this.C = aVar3.k(iIntValue);
                        return 0;
                    case 34:
                        this.D = aVar3.k(iIntValue);
                        return 0;
                    case 35:
                        this.E = aVar3.g(iIntValue);
                        return 0;
                    case 36:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i27 = 0; i27 < size5; i27++) {
                            byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                            r1 r1Var3 = new r1();
                            if (bArr5 != null && bArr5.length > 0) {
                                r1Var3.parseFrom(bArr5);
                            }
                            this.F = r1Var3;
                        }
                        return 0;
                    case 37:
                        this.G = aVar3.g(iIntValue);
                        return 0;
                    case 38:
                        this.H = aVar3.g(iIntValue);
                        return 0;
                    case 39:
                        this.I = aVar3.k(iIntValue);
                        return 0;
                    case 40:
                        this.f203347J = aVar3.g(iIntValue);
                        return 0;
                    case 41:
                        this.K = aVar3.g(iIntValue);
                        return 0;
                    case 42:
                        this.L = aVar3.c(iIntValue);
                        return 0;
                    case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                        this.M = aVar3.c(iIntValue);
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 47:
                                this.N = aVar3.k(iIntValue);
                                return 0;
                            case 48:
                                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                                int size6 = linkedListJ6.size();
                                for (int i28 = 0; i28 < size6; i28++) {
                                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                                    n1 n1Var3 = new n1();
                                    if (bArr6 != null && bArr6.length > 0) {
                                        n1Var3.parseFrom(bArr6);
                                    }
                                    this.P = n1Var3;
                                }
                                return 0;
                            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                                this.Q = aVar3.c(iIntValue);
                                return 0;
                            default:
                                return -1;
                        }
                }
        }
    }
}
