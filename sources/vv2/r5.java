package vv2;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class r5 extends com.tencent.mm.protobuf.f {
    public o5 A;
    public boolean B;

    /* renamed from: d */
    public String f386727d;

    /* renamed from: e */
    public String f386728e;

    /* renamed from: f */
    public String f386729f;

    /* renamed from: g */
    public String f386730g;

    /* renamed from: h */
    public String f386731h;

    /* renamed from: i */
    public String f386732i;

    /* renamed from: m */
    public String f386733m;

    /* renamed from: n */
    public String f386734n;

    /* renamed from: o */
    public String f386735o;

    /* renamed from: p */
    public String f386736p;

    /* renamed from: q */
    public int f386737q;

    /* renamed from: r */
    public String f386738r;

    /* renamed from: s */
    public p5 f386739s;

    /* renamed from: t */
    public q5 f386740t;

    /* renamed from: u */
    public boolean f386741u;

    /* renamed from: v */
    public int f386742v;

    /* renamed from: w */
    public boolean f386743w;

    /* renamed from: x */
    public final LinkedList f386744x = new LinkedList();

    /* renamed from: y */
    public boolean f386745y;

    /* renamed from: z */
    public int f386746z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r5)) {
            return false;
        }
        r5 r5Var = (r5) fVar;
        return oy0.f.a(this.f386727d, r5Var.f386727d) && oy0.f.a(this.f386728e, r5Var.f386728e) && oy0.f.a(this.f386729f, r5Var.f386729f) && oy0.f.a(this.f386730g, r5Var.f386730g) && oy0.f.a(this.f386731h, r5Var.f386731h) && oy0.f.a(this.f386732i, r5Var.f386732i) && oy0.f.a(this.f386733m, r5Var.f386733m) && oy0.f.a(this.f386734n, r5Var.f386734n) && oy0.f.a(this.f386735o, r5Var.f386735o) && oy0.f.a(this.f386736p, r5Var.f386736p) && oy0.f.a(Integer.valueOf(this.f386737q), Integer.valueOf(r5Var.f386737q)) && oy0.f.a(this.f386738r, r5Var.f386738r) && oy0.f.a(this.f386739s, r5Var.f386739s) && oy0.f.a(this.f386740t, r5Var.f386740t) && oy0.f.a(Boolean.valueOf(this.f386741u), Boolean.valueOf(r5Var.f386741u)) && oy0.f.a(Integer.valueOf(this.f386742v), Integer.valueOf(r5Var.f386742v)) && oy0.f.a(Boolean.valueOf(this.f386743w), Boolean.valueOf(r5Var.f386743w)) && oy0.f.a(this.f386744x, r5Var.f386744x) && oy0.f.a(Boolean.valueOf(this.f386745y), Boolean.valueOf(r5Var.f386745y)) && oy0.f.a(Integer.valueOf(this.f386746z), Integer.valueOf(r5Var.f386746z)) && oy0.f.a(this.A, r5Var.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(r5Var.B));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386744x;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386727d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386728e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386729f;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f386730g;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f386731h;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f386732i;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            String str7 = this.f386733m;
            if (str7 != null) {
                aVar.j(3, str7);
            }
            String str8 = this.f386734n;
            if (str8 != null) {
                aVar.j(4, str8);
            }
            String str9 = this.f386735o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            String str10 = this.f386736p;
            if (str10 != null) {
                aVar.j(10, str10);
            }
            aVar.e(5, this.f386737q);
            String str11 = this.f386738r;
            if (str11 != null) {
                aVar.j(6, str11);
            }
            p5 p5Var = this.f386739s;
            if (p5Var != null) {
                aVar.i(7, p5Var.computeSize());
                this.f386739s.writeFields(aVar);
            }
            q5 q5Var = this.f386740t;
            if (q5Var != null) {
                aVar.i(8, q5Var.computeSize());
                this.f386740t.writeFields(aVar);
            }
            aVar.a(15, this.f386741u);
            aVar.e(16, this.f386742v);
            aVar.a(17, this.f386743w);
            aVar.g(18, 8, linkedList);
            aVar.a(19, this.f386745y);
            aVar.e(20, this.f386746z);
            o5 o5Var = this.A;
            if (o5Var != null) {
                aVar.i(21, o5Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.a(22, this.B);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f386727d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f386728e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f386729f;
            if (str14 != null) {
                iJ += gl5.a.j(11, str14);
            }
            String str15 = this.f386730g;
            if (str15 != null) {
                iJ += gl5.a.j(12, str15);
            }
            String str16 = this.f386731h;
            if (str16 != null) {
                iJ += gl5.a.j(13, str16);
            }
            String str17 = this.f386732i;
            if (str17 != null) {
                iJ += gl5.a.j(14, str17);
            }
            String str18 = this.f386733m;
            if (str18 != null) {
                iJ += gl5.a.j(3, str18);
            }
            String str19 = this.f386734n;
            if (str19 != null) {
                iJ += gl5.a.j(4, str19);
            }
            String str20 = this.f386735o;
            if (str20 != null) {
                iJ += gl5.a.j(9, str20);
            }
            String str21 = this.f386736p;
            if (str21 != null) {
                iJ += gl5.a.j(10, str21);
            }
            int iE = iJ + gl5.a.e(5, this.f386737q);
            String str22 = this.f386738r;
            if (str22 != null) {
                iE += gl5.a.j(6, str22);
            }
            p5 p5Var2 = this.f386739s;
            if (p5Var2 != null) {
                iE += gl5.a.i(7, p5Var2.computeSize());
            }
            q5 q5Var2 = this.f386740t;
            if (q5Var2 != null) {
                iE += gl5.a.i(8, q5Var2.computeSize());
            }
            int iA = iE + gl5.a.a(15, this.f386741u) + gl5.a.e(16, this.f386742v) + gl5.a.a(17, this.f386743w) + gl5.a.g(18, 8, linkedList) + gl5.a.a(19, this.f386745y) + gl5.a.e(20, this.f386746z);
            o5 o5Var2 = this.A;
            if (o5Var2 != null) {
                iA += gl5.a.i(21, o5Var2.computeSize());
            }
            return iA + gl5.a.a(22, this.B);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        r5 r5Var = (r5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r5Var.f386727d = aVar3.k(iIntValue);
                return 0;
            case 2:
                r5Var.f386728e = aVar3.k(iIntValue);
                return 0;
            case 3:
                r5Var.f386733m = aVar3.k(iIntValue);
                return 0;
            case 4:
                r5Var.f386734n = aVar3.k(iIntValue);
                return 0;
            case 5:
                r5Var.f386737q = aVar3.g(iIntValue);
                return 0;
            case 6:
                r5Var.f386738r = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    p5 p5Var3 = new p5();
                    if (bArr2 != null && bArr2.length > 0) {
                        p5Var3.parseFrom(bArr2);
                    }
                    r5Var.f386739s = p5Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    q5 q5Var3 = new q5();
                    if (bArr3 != null && bArr3.length > 0) {
                        q5Var3.parseFrom(bArr3);
                    }
                    r5Var.f386740t = q5Var3;
                }
                return 0;
            case 9:
                r5Var.f386735o = aVar3.k(iIntValue);
                return 0;
            case 10:
                r5Var.f386736p = aVar3.k(iIntValue);
                return 0;
            case 11:
                r5Var.f386729f = aVar3.k(iIntValue);
                return 0;
            case 12:
                r5Var.f386730g = aVar3.k(iIntValue);
                return 0;
            case 13:
                r5Var.f386731h = aVar3.k(iIntValue);
                return 0;
            case 14:
                r5Var.f386732i = aVar3.k(iIntValue);
                return 0;
            case 15:
                r5Var.f386741u = aVar3.c(iIntValue);
                return 0;
            case 16:
                r5Var.f386742v = aVar3.g(iIntValue);
                return 0;
            case 17:
                r5Var.f386743w = aVar3.c(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    m5 m5Var = new m5();
                    if (bArr4 != null && bArr4.length > 0) {
                        m5Var.parseFrom(bArr4);
                    }
                    r5Var.f386744x.add(m5Var);
                }
                return 0;
            case 19:
                r5Var.f386745y = aVar3.c(iIntValue);
                return 0;
            case 20:
                r5Var.f386746z = aVar3.g(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    o5 o5Var3 = new o5();
                    if (bArr5 != null && bArr5.length > 0) {
                        o5Var3.parseFrom(bArr5);
                    }
                    r5Var.A = o5Var3;
                }
                return 0;
            case 22:
                r5Var.B = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
