package gf5;

import java.util.LinkedList;
import wq4.af0;
import wq4.ag0;
import wq4.eg0;
import wq4.tr4;
import wq4.zv4;

/* loaded from: classes9.dex */
public class f7 extends com.tencent.mm.protobuf.f {
    public static final f7 T = new f7();

    /* renamed from: d */
    public String f239852d = "";

    /* renamed from: e */
    public String f239853e = "";

    /* renamed from: f */
    public String f239854f = "";

    /* renamed from: g */
    public String f239855g = "";

    /* renamed from: h */
    public int f239856h = 0;

    /* renamed from: i */
    public int f239857i = 0;

    /* renamed from: m */
    public String f239858m = "";

    /* renamed from: n */
    public int f239859n = 0;

    /* renamed from: o */
    public String f239860o = "";

    /* renamed from: p */
    public int f239861p = 0;

    /* renamed from: q */
    public String f239862q = "";

    /* renamed from: r */
    public String f239863r = "";

    /* renamed from: s */
    public String f239864s = "";

    /* renamed from: t */
    public String f239865t = "";

    /* renamed from: u */
    public int f239866u = 0;

    /* renamed from: v */
    public String f239867v = "";

    /* renamed from: w */
    public int f239868w = 0;

    /* renamed from: x */
    public String f239869x = "";

    /* renamed from: y */
    public String f239870y = "";

    /* renamed from: z */
    public String f239871z = "";
    public tr4 A = new tr4();
    public zv4 B = new zv4();
    public ag0 C = new ag0();
    public ag0 D = new ag0();
    public int E = 0;
    public final LinkedList F = new LinkedList();
    public final LinkedList G = new LinkedList();
    public String H = "";
    public String I = "";

    /* renamed from: J */
    public String f239851J = "";
    public String K = "";
    public String L = "";
    public String M = "";
    public long N = 0;
    public boolean P = false;
    public boolean Q = false;
    public String R = "";
    public eg0 S = new eg0();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f7)) {
            return false;
        }
        f7 f7Var = (f7) fVar;
        return oy0.f.a(this.f239852d, f7Var.f239852d) && oy0.f.a(this.f239853e, f7Var.f239853e) && oy0.f.a(this.f239854f, f7Var.f239854f) && oy0.f.a(this.f239855g, f7Var.f239855g) && oy0.f.a(Integer.valueOf(this.f239856h), Integer.valueOf(f7Var.f239856h)) && oy0.f.a(Integer.valueOf(this.f239857i), Integer.valueOf(f7Var.f239857i)) && oy0.f.a(this.f239858m, f7Var.f239858m) && oy0.f.a(Integer.valueOf(this.f239859n), Integer.valueOf(f7Var.f239859n)) && oy0.f.a(this.f239860o, f7Var.f239860o) && oy0.f.a(Integer.valueOf(this.f239861p), Integer.valueOf(f7Var.f239861p)) && oy0.f.a(this.f239862q, f7Var.f239862q) && oy0.f.a(this.f239863r, f7Var.f239863r) && oy0.f.a(this.f239864s, f7Var.f239864s) && oy0.f.a(this.f239865t, f7Var.f239865t) && oy0.f.a(Integer.valueOf(this.f239866u), Integer.valueOf(f7Var.f239866u)) && oy0.f.a(this.f239867v, f7Var.f239867v) && oy0.f.a(Integer.valueOf(this.f239868w), Integer.valueOf(f7Var.f239868w)) && oy0.f.a(this.f239869x, f7Var.f239869x) && oy0.f.a(this.f239870y, f7Var.f239870y) && oy0.f.a(this.f239871z, f7Var.f239871z) && oy0.f.a(this.A, f7Var.A) && oy0.f.a(this.B, f7Var.B) && oy0.f.a(this.C, f7Var.C) && oy0.f.a(this.D, f7Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(f7Var.E)) && oy0.f.a(this.F, f7Var.F) && oy0.f.a(this.G, f7Var.G) && oy0.f.a(this.H, f7Var.H) && oy0.f.a(this.I, f7Var.I) && oy0.f.a(this.f239851J, f7Var.f239851J) && oy0.f.a(this.K, f7Var.K) && oy0.f.a(this.L, f7Var.L) && oy0.f.a(this.M, f7Var.M) && oy0.f.a(Long.valueOf(this.N), Long.valueOf(f7Var.N)) && oy0.f.a(Boolean.valueOf(this.P), Boolean.valueOf(f7Var.P)) && oy0.f.a(Boolean.valueOf(this.Q), Boolean.valueOf(f7Var.Q)) && oy0.f.a(this.R, f7Var.R) && oy0.f.a(this.S, f7Var.S);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.G;
        LinkedList linkedList2 = this.F;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239852d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f239853e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f239854f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f239855g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f239856h);
            aVar.e(6, this.f239857i);
            String str5 = this.f239858m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f239859n);
            String str6 = this.f239860o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.e(10, this.f239861p);
            String str7 = this.f239862q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f239863r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            String str9 = this.f239864s;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            String str10 = this.f239865t;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            aVar.e(15, this.f239866u);
            String str11 = this.f239867v;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            aVar.e(17, this.f239868w);
            String str12 = this.f239869x;
            if (str12 != null) {
                aVar.j(18, str12);
            }
            String str13 = this.f239870y;
            if (str13 != null) {
                aVar.j(19, str13);
            }
            String str14 = this.f239871z;
            if (str14 != null) {
                aVar.j(20, str14);
            }
            tr4 tr4Var = this.A;
            if (tr4Var != null) {
                aVar.i(21, tr4Var.computeSize());
                this.A.writeFields(aVar);
            }
            zv4 zv4Var = this.B;
            if (zv4Var != null) {
                aVar.i(22, zv4Var.computeSize());
                this.B.writeFields(aVar);
            }
            ag0 ag0Var = this.C;
            if (ag0Var != null) {
                aVar.i(23, ag0Var.computeSize());
                this.C.writeFields(aVar);
            }
            ag0 ag0Var2 = this.D;
            if (ag0Var2 != null) {
                aVar.i(24, ag0Var2.computeSize());
                this.D.writeFields(aVar);
            }
            aVar.e(25, this.E);
            aVar.g(26, 8, linkedList2);
            aVar.g(27, 8, linkedList);
            String str15 = this.H;
            if (str15 != null) {
                aVar.j(37, str15);
            }
            String str16 = this.I;
            if (str16 != null) {
                aVar.j(38, str16);
            }
            String str17 = this.f239851J;
            if (str17 != null) {
                aVar.j(28, str17);
            }
            String str18 = this.K;
            if (str18 != null) {
                aVar.j(29, str18);
            }
            String str19 = this.L;
            if (str19 != null) {
                aVar.j(30, str19);
            }
            String str20 = this.M;
            if (str20 != null) {
                aVar.j(31, str20);
            }
            aVar.h(32, this.N);
            aVar.a(33, this.P);
            aVar.a(34, this.Q);
            String str21 = this.R;
            if (str21 != null) {
                aVar.j(35, str21);
            }
            eg0 eg0Var = this.S;
            if (eg0Var != null) {
                aVar.i(36, eg0Var.computeSize());
                this.S.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str22 = this.f239852d;
            int iJ = str22 != null ? gl5.a.j(1, str22) + 0 : 0;
            String str23 = this.f239853e;
            if (str23 != null) {
                iJ += gl5.a.j(2, str23);
            }
            String str24 = this.f239854f;
            if (str24 != null) {
                iJ += gl5.a.j(3, str24);
            }
            String str25 = this.f239855g;
            if (str25 != null) {
                iJ += gl5.a.j(4, str25);
            }
            int iE = iJ + gl5.a.e(5, this.f239856h) + gl5.a.e(6, this.f239857i);
            String str26 = this.f239858m;
            if (str26 != null) {
                iE += gl5.a.j(7, str26);
            }
            int iE2 = iE + gl5.a.e(8, this.f239859n);
            String str27 = this.f239860o;
            if (str27 != null) {
                iE2 += gl5.a.j(9, str27);
            }
            int iE3 = iE2 + gl5.a.e(10, this.f239861p);
            String str28 = this.f239862q;
            if (str28 != null) {
                iE3 += gl5.a.j(11, str28);
            }
            String str29 = this.f239863r;
            if (str29 != null) {
                iE3 += gl5.a.j(12, str29);
            }
            String str30 = this.f239864s;
            if (str30 != null) {
                iE3 += gl5.a.j(13, str30);
            }
            String str31 = this.f239865t;
            if (str31 != null) {
                iE3 += gl5.a.j(14, str31);
            }
            int iE4 = iE3 + gl5.a.e(15, this.f239866u);
            String str32 = this.f239867v;
            if (str32 != null) {
                iE4 += gl5.a.j(16, str32);
            }
            int iE5 = iE4 + gl5.a.e(17, this.f239868w);
            String str33 = this.f239869x;
            if (str33 != null) {
                iE5 += gl5.a.j(18, str33);
            }
            String str34 = this.f239870y;
            if (str34 != null) {
                iE5 += gl5.a.j(19, str34);
            }
            String str35 = this.f239871z;
            if (str35 != null) {
                iE5 += gl5.a.j(20, str35);
            }
            tr4 tr4Var2 = this.A;
            if (tr4Var2 != null) {
                iE5 += gl5.a.i(21, tr4Var2.computeSize());
            }
            zv4 zv4Var2 = this.B;
            if (zv4Var2 != null) {
                iE5 += gl5.a.i(22, zv4Var2.computeSize());
            }
            ag0 ag0Var3 = this.C;
            if (ag0Var3 != null) {
                iE5 += gl5.a.i(23, ag0Var3.computeSize());
            }
            ag0 ag0Var4 = this.D;
            if (ag0Var4 != null) {
                iE5 += gl5.a.i(24, ag0Var4.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(25, this.E) + gl5.a.g(26, 8, linkedList2) + gl5.a.g(27, 8, linkedList);
            String str36 = this.H;
            if (str36 != null) {
                iE6 += gl5.a.j(37, str36);
            }
            String str37 = this.I;
            if (str37 != null) {
                iE6 += gl5.a.j(38, str37);
            }
            String str38 = this.f239851J;
            if (str38 != null) {
                iE6 += gl5.a.j(28, str38);
            }
            String str39 = this.K;
            if (str39 != null) {
                iE6 += gl5.a.j(29, str39);
            }
            String str40 = this.L;
            if (str40 != null) {
                iE6 += gl5.a.j(30, str40);
            }
            String str41 = this.M;
            if (str41 != null) {
                iE6 += gl5.a.j(31, str41);
            }
            int iH = iE6 + gl5.a.h(32, this.N) + gl5.a.a(33, this.P) + gl5.a.a(34, this.Q);
            String str42 = this.R;
            if (str42 != null) {
                iH += gl5.a.j(35, str42);
            }
            eg0 eg0Var2 = this.S;
            return eg0Var2 != null ? iH + gl5.a.i(36, eg0Var2.computeSize()) : iH;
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
                this.f239852d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f239853e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f239854f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f239855g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f239856h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f239857i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f239858m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f239859n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f239860o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f239861p = aVar3.g(iIntValue);
                return 0;
            case 11:
                this.f239862q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f239863r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f239864s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f239865t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f239866u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f239867v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f239868w = aVar3.g(iIntValue);
                return 0;
            case 18:
                this.f239869x = aVar3.k(iIntValue);
                return 0;
            case 19:
                this.f239870y = aVar3.k(iIntValue);
                return 0;
            case 20:
                this.f239871z = aVar3.k(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    tr4 tr4Var3 = new tr4();
                    if (bArr != null && bArr.length > 0) {
                        tr4Var3.parseFrom(bArr);
                    }
                    this.A = tr4Var3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    zv4 zv4Var3 = new zv4();
                    if (bArr2 != null && bArr2.length > 0) {
                        zv4Var3.parseFrom(bArr2);
                    }
                    this.B = zv4Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ag0 ag0Var5 = new ag0();
                    if (bArr3 != null && bArr3.length > 0) {
                        ag0Var5.parseFrom(bArr3);
                    }
                    this.C = ag0Var5;
                }
                return 0;
            case 24:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ag0 ag0Var6 = new ag0();
                    if (bArr4 != null && bArr4.length > 0) {
                        ag0Var6.parseFrom(bArr4);
                    }
                    this.D = ag0Var6;
                }
                return 0;
            case 25:
                this.E = aVar3.g(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    af0 af0Var = new af0();
                    if (bArr5 != null && bArr5.length > 0) {
                        af0Var.parseFrom(bArr5);
                    }
                    linkedList2.add(af0Var);
                }
                return 0;
            case 27:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    af0 af0Var2 = new af0();
                    if (bArr6 != null && bArr6.length > 0) {
                        af0Var2.parseFrom(bArr6);
                    }
                    linkedList.add(af0Var2);
                }
                return 0;
            case 28:
                this.f239851J = aVar3.k(iIntValue);
                return 0;
            case 29:
                this.K = aVar3.k(iIntValue);
                return 0;
            case 30:
                this.L = aVar3.k(iIntValue);
                return 0;
            case 31:
                this.M = aVar3.k(iIntValue);
                return 0;
            case 32:
                this.N = aVar3.i(iIntValue);
                return 0;
            case 33:
                this.P = aVar3.c(iIntValue);
                return 0;
            case 34:
                this.Q = aVar3.c(iIntValue);
                return 0;
            case 35:
                this.R = aVar3.k(iIntValue);
                return 0;
            case 36:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    eg0 eg0Var3 = new eg0();
                    if (bArr7 != null && bArr7.length > 0) {
                        eg0Var3.parseFrom(bArr7);
                    }
                    this.S = eg0Var3;
                }
                return 0;
            case 37:
                this.H = aVar3.k(iIntValue);
                return 0;
            case 38:
                this.I = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (f7) super.parseFrom(bArr);
    }
}
