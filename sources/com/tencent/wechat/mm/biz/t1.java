package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t1 extends com.tencent.mm.protobuf.f {
    public static final t1 B = new t1();

    /* renamed from: d */
    public String f203496d = "";

    /* renamed from: e */
    public int f203497e = 0;

    /* renamed from: f */
    public int f203498f = 0;

    /* renamed from: g */
    public long f203499g = 0;

    /* renamed from: h */
    public int f203500h = 0;

    /* renamed from: i */
    public int f203501i = 0;

    /* renamed from: m */
    public String f203502m = "";

    /* renamed from: n */
    public String f203503n = "";

    /* renamed from: o */
    public String f203504o = "";

    /* renamed from: p */
    public String f203505p = "";

    /* renamed from: q */
    public String f203506q = "";

    /* renamed from: r */
    public int f203507r = 0;

    /* renamed from: s */
    public String f203508s = "";

    /* renamed from: t */
    public String f203509t = "";

    /* renamed from: u */
    public int f203510u = 0;

    /* renamed from: v */
    public int f203511v = 0;

    /* renamed from: w */
    public r1 f203512w = r1.f203463f;

    /* renamed from: x */
    public String f203513x = "";

    /* renamed from: y */
    public int f203514y = 0;

    /* renamed from: z */
    public boolean f203515z = false;
    public m3 A = m3.f203328e;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public t1 parseFrom(byte[] bArr) {
        return (t1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) fVar;
        return oy0.f.a(this.f203496d, t1Var.f203496d) && oy0.f.a(Integer.valueOf(this.f203497e), Integer.valueOf(t1Var.f203497e)) && oy0.f.a(Integer.valueOf(this.f203498f), Integer.valueOf(t1Var.f203498f)) && oy0.f.a(Long.valueOf(this.f203499g), Long.valueOf(t1Var.f203499g)) && oy0.f.a(Integer.valueOf(this.f203500h), Integer.valueOf(t1Var.f203500h)) && oy0.f.a(Integer.valueOf(this.f203501i), Integer.valueOf(t1Var.f203501i)) && oy0.f.a(this.f203502m, t1Var.f203502m) && oy0.f.a(this.f203503n, t1Var.f203503n) && oy0.f.a(this.f203504o, t1Var.f203504o) && oy0.f.a(this.f203505p, t1Var.f203505p) && oy0.f.a(this.f203506q, t1Var.f203506q) && oy0.f.a(Integer.valueOf(this.f203507r), Integer.valueOf(t1Var.f203507r)) && oy0.f.a(this.f203508s, t1Var.f203508s) && oy0.f.a(this.f203509t, t1Var.f203509t) && oy0.f.a(Integer.valueOf(this.f203510u), Integer.valueOf(t1Var.f203510u)) && oy0.f.a(Integer.valueOf(this.f203511v), Integer.valueOf(t1Var.f203511v)) && oy0.f.a(this.f203512w, t1Var.f203512w) && oy0.f.a(this.f203513x, t1Var.f203513x) && oy0.f.a(Integer.valueOf(this.f203514y), Integer.valueOf(t1Var.f203514y)) && oy0.f.a(Boolean.valueOf(this.f203515z), Boolean.valueOf(t1Var.f203515z)) && oy0.f.a(this.A, t1Var.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203496d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f203497e);
            aVar.e(3, this.f203498f);
            aVar.h(4, this.f203499g);
            aVar.e(5, this.f203500h);
            aVar.e(6, this.f203501i);
            String str2 = this.f203502m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f203503n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f203504o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f203505p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f203506q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f203507r);
            String str7 = this.f203508s;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f203509t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            aVar.e(15, this.f203510u);
            aVar.e(16, this.f203511v);
            r1 r1Var = this.f203512w;
            if (r1Var != null) {
                aVar.i(17, r1Var.computeSize());
                this.f203512w.writeFields(aVar);
            }
            String str9 = this.f203513x;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            aVar.e(19, this.f203514y);
            aVar.a(20, this.f203515z);
            m3 m3Var = this.A;
            if (m3Var != null) {
                aVar.i(21, m3Var.computeSize());
                this.A.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f203496d;
            int iJ = (str10 != null ? gl5.a.j(1, str10) + 0 : 0) + gl5.a.e(2, this.f203497e) + gl5.a.e(3, this.f203498f) + gl5.a.h(4, this.f203499g) + gl5.a.e(5, this.f203500h) + gl5.a.e(6, this.f203501i);
            String str11 = this.f203502m;
            if (str11 != null) {
                iJ += gl5.a.j(7, str11);
            }
            String str12 = this.f203503n;
            if (str12 != null) {
                iJ += gl5.a.j(8, str12);
            }
            String str13 = this.f203504o;
            if (str13 != null) {
                iJ += gl5.a.j(9, str13);
            }
            String str14 = this.f203505p;
            if (str14 != null) {
                iJ += gl5.a.j(10, str14);
            }
            String str15 = this.f203506q;
            if (str15 != null) {
                iJ += gl5.a.j(11, str15);
            }
            int iE = iJ + gl5.a.e(12, this.f203507r);
            String str16 = this.f203508s;
            if (str16 != null) {
                iE += gl5.a.j(13, str16);
            }
            String str17 = this.f203509t;
            if (str17 != null) {
                iE += gl5.a.j(14, str17);
            }
            int iE2 = iE + gl5.a.e(15, this.f203510u) + gl5.a.e(16, this.f203511v);
            r1 r1Var2 = this.f203512w;
            if (r1Var2 != null) {
                iE2 += gl5.a.i(17, r1Var2.computeSize());
            }
            String str18 = this.f203513x;
            if (str18 != null) {
                iE2 += gl5.a.j(18, str18);
            }
            int iE3 = iE2 + gl5.a.e(19, this.f203514y) + gl5.a.a(20, this.f203515z);
            m3 m3Var2 = this.A;
            return m3Var2 != null ? iE3 + gl5.a.i(21, m3Var2.computeSize()) : iE3;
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
                this.f203496d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203497e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203498f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203499g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f203500h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203501i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203502m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203503n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203504o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203505p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203506q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f203507r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f203508s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203509t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f203510u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203511v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    r1 r1Var3 = new r1();
                    if (bArr != null && bArr.length > 0) {
                        r1Var3.parseFrom(bArr);
                    }
                    this.f203512w = r1Var3;
                }
                return 0;
            case 18:
                this.f203513x = aVar3.k(iIntValue);
                return 0;
            case 19:
                this.f203514y = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f203515z = aVar3.c(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    m3 m3Var3 = new m3();
                    if (bArr2 != null && bArr2.length > 0) {
                        m3Var3.parseFrom(bArr2);
                    }
                    this.A = m3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
