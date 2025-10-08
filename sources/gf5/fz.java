package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class fz extends com.tencent.mm.protobuf.f {
    public int A;
    public gz B;
    public wz C;
    public d10 D;
    public lw E;
    public sy F;
    public boolean G;
    public String H;
    public uz I;

    /* renamed from: J */
    public ex f240144J;
    public yw K;
    public vz L;
    public f30 M;
    public final ArrayMap N = new ArrayMap();

    /* renamed from: d */
    public String f240145d;

    /* renamed from: e */
    public int f240146e;

    /* renamed from: f */
    public a20 f240147f;

    /* renamed from: g */
    public ux f240148g;

    /* renamed from: h */
    public String f240149h;

    /* renamed from: i */
    public int f240150i;

    /* renamed from: m */
    public String f240151m;

    /* renamed from: n */
    public lz f240152n;

    /* renamed from: o */
    public String f240153o;

    /* renamed from: p */
    public boolean f240154p;

    /* renamed from: q */
    public xy f240155q;

    /* renamed from: r */
    public boolean f240156r;

    /* renamed from: s */
    public String f240157s;

    /* renamed from: t */
    public String f240158t;

    /* renamed from: u */
    public String f240159u;

    /* renamed from: v */
    public int f240160v;

    /* renamed from: w */
    public long f240161w;

    /* renamed from: x */
    public boolean f240162x;

    /* renamed from: y */
    public boolean f240163y;

    /* renamed from: z */
    public e30 f240164z;

    static {
        new fz();
    }

    public fz A(int i16) {
        this.f240146e = i16;
        this.N.put(2, Boolean.TRUE);
        return this;
    }

    public lw b() {
        return hasFieldNumber(102) ? this.E : new lw();
    }

    public String c() {
        return hasFieldNumber(14) ? this.f240158t : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fz)) {
            return false;
        }
        fz fzVar = (fz) fVar;
        return oy0.f.a(this.f240145d, fzVar.f240145d) && oy0.f.a(Integer.valueOf(this.f240146e), Integer.valueOf(fzVar.f240146e)) && oy0.f.a(this.f240147f, fzVar.f240147f) && oy0.f.a(this.f240148g, fzVar.f240148g) && oy0.f.a(this.f240149h, fzVar.f240149h) && oy0.f.a(Integer.valueOf(this.f240150i), Integer.valueOf(fzVar.f240150i)) && oy0.f.a(this.f240151m, fzVar.f240151m) && oy0.f.a(this.f240152n, fzVar.f240152n) && oy0.f.a(this.f240153o, fzVar.f240153o) && oy0.f.a(Boolean.valueOf(this.f240154p), Boolean.valueOf(fzVar.f240154p)) && oy0.f.a(this.f240155q, fzVar.f240155q) && oy0.f.a(Boolean.valueOf(this.f240156r), Boolean.valueOf(fzVar.f240156r)) && oy0.f.a(this.f240157s, fzVar.f240157s) && oy0.f.a(this.f240158t, fzVar.f240158t) && oy0.f.a(this.f240159u, fzVar.f240159u) && oy0.f.a(Integer.valueOf(this.f240160v), Integer.valueOf(fzVar.f240160v)) && oy0.f.a(Long.valueOf(this.f240161w), Long.valueOf(fzVar.f240161w)) && oy0.f.a(Boolean.valueOf(this.f240162x), Boolean.valueOf(fzVar.f240162x)) && oy0.f.a(Boolean.valueOf(this.f240163y), Boolean.valueOf(fzVar.f240163y)) && oy0.f.a(this.f240164z, fzVar.f240164z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(fzVar.A)) && oy0.f.a(this.B, fzVar.B) && oy0.f.a(this.C, fzVar.C) && oy0.f.a(this.D, fzVar.D) && oy0.f.a(this.E, fzVar.E) && oy0.f.a(this.F, fzVar.F) && oy0.f.a(Boolean.valueOf(this.G), Boolean.valueOf(fzVar.G)) && oy0.f.a(this.H, fzVar.H) && oy0.f.a(this.I, fzVar.I) && oy0.f.a(this.f240144J, fzVar.f240144J) && oy0.f.a(this.K, fzVar.K) && oy0.f.a(this.L, fzVar.L) && oy0.f.a(this.M, fzVar.M);
    }

    public e30 d() {
        return hasFieldNumber(20) ? this.f240164z : new e30();
    }

    public String e() {
        return hasFieldNumber(7) ? this.f240151m : "";
    }

    public String f() {
        return hasFieldNumber(15) ? this.f240159u : "";
    }

    public sy g() {
        return hasFieldNumber(103) ? this.F : new sy();
    }

    public String getListenId() {
        return hasFieldNumber(1) ? this.f240145d : "";
    }

    public String getTitle() {
        return hasFieldNumber(13) ? this.f240157s : "";
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.N.get(Integer.valueOf(i16)));
    }

    public vz i() {
        return hasFieldNumber(1000) ? this.L : new vz();
    }

    public d10 j() {
        return hasFieldNumber(106) ? this.D : new d10();
    }

    public a20 k() {
        return hasFieldNumber(3) ? this.f240147f : new a20();
    }

    public f30 m() {
        return hasFieldNumber(1001) ? this.M : new f30();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: o */
    public fz parseFrom(byte[] bArr) {
        return (fz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f240145d != null && hasFieldNumber(1)) {
                aVar.j(1, this.f240145d);
            }
            if (hasFieldNumber(2)) {
                aVar.e(2, this.f240146e);
            }
            if (this.f240147f != null && hasFieldNumber(3)) {
                aVar.i(3, this.f240147f.computeSize());
                this.f240147f.writeFields(aVar);
            }
            if (this.f240148g != null && hasFieldNumber(4)) {
                aVar.i(4, this.f240148g.computeSize());
                this.f240148g.writeFields(aVar);
            }
            if (this.f240149h != null && hasFieldNumber(5)) {
                aVar.j(5, this.f240149h);
            }
            if (hasFieldNumber(6)) {
                aVar.e(6, this.f240150i);
            }
            if (this.f240151m != null && hasFieldNumber(7)) {
                aVar.j(7, this.f240151m);
            }
            if (this.f240152n != null && hasFieldNumber(8)) {
                aVar.i(8, this.f240152n.computeSize());
                this.f240152n.writeFields(aVar);
            }
            if (this.f240153o != null && hasFieldNumber(9)) {
                aVar.j(9, this.f240153o);
            }
            if (hasFieldNumber(10)) {
                aVar.a(10, this.f240154p);
            }
            if (this.f240155q != null && hasFieldNumber(11)) {
                aVar.i(11, this.f240155q.computeSize());
                this.f240155q.writeFields(aVar);
            }
            if (hasFieldNumber(12)) {
                aVar.a(12, this.f240156r);
            }
            if (this.f240157s != null && hasFieldNumber(13)) {
                aVar.j(13, this.f240157s);
            }
            if (this.f240158t != null && hasFieldNumber(14)) {
                aVar.j(14, this.f240158t);
            }
            if (this.f240159u != null && hasFieldNumber(15)) {
                aVar.j(15, this.f240159u);
            }
            if (hasFieldNumber(16)) {
                aVar.e(16, this.f240160v);
            }
            if (hasFieldNumber(17)) {
                aVar.h(17, this.f240161w);
            }
            if (hasFieldNumber(18)) {
                aVar.a(18, this.f240162x);
            }
            if (hasFieldNumber(19)) {
                aVar.a(19, this.f240163y);
            }
            if (this.f240164z != null && hasFieldNumber(20)) {
                aVar.i(20, this.f240164z.computeSize());
                this.f240164z.writeFields(aVar);
            }
            if (hasFieldNumber(21)) {
                aVar.e(21, this.A);
            }
            if (this.B != null && hasFieldNumber(22)) {
                aVar.i(22, this.B.computeSize());
                this.B.writeFields(aVar);
            }
            if (this.C != null && hasFieldNumber(101)) {
                aVar.i(101, this.C.computeSize());
                this.C.writeFields(aVar);
            }
            if (this.D != null && hasFieldNumber(106)) {
                aVar.i(106, this.D.computeSize());
                this.D.writeFields(aVar);
            }
            if (this.E != null && hasFieldNumber(102)) {
                aVar.i(102, this.E.computeSize());
                this.E.writeFields(aVar);
            }
            if (this.F != null && hasFieldNumber(103)) {
                aVar.i(103, this.F.computeSize());
                this.F.writeFields(aVar);
            }
            if (hasFieldNumber(107)) {
                aVar.a(107, this.G);
            }
            if (this.H != null && hasFieldNumber(108)) {
                aVar.j(108, this.H);
            }
            if (this.I != null && hasFieldNumber(104)) {
                aVar.i(104, this.I.computeSize());
                this.I.writeFields(aVar);
            }
            if (this.f240144J != null && hasFieldNumber(105)) {
                aVar.i(105, this.f240144J.computeSize());
                this.f240144J.writeFields(aVar);
            }
            if (this.K != null && hasFieldNumber(109)) {
                aVar.i(109, this.K.computeSize());
                this.K.writeFields(aVar);
            }
            if (this.L != null && hasFieldNumber(1000)) {
                aVar.i(1000, this.L.computeSize());
                this.L.writeFields(aVar);
            }
            if (this.M != null && hasFieldNumber(1001)) {
                aVar.i(1001, this.M.computeSize());
                this.M.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            if (this.f240145d != null && hasFieldNumber(1)) {
                i17 = gl5.a.j(1, this.f240145d) + 0;
            }
            if (hasFieldNumber(2)) {
                i17 += gl5.a.e(2, this.f240146e);
            }
            if (this.f240147f != null && hasFieldNumber(3)) {
                i17 += gl5.a.i(3, this.f240147f.computeSize());
            }
            if (this.f240148g != null && hasFieldNumber(4)) {
                i17 += gl5.a.i(4, this.f240148g.computeSize());
            }
            if (this.f240149h != null && hasFieldNumber(5)) {
                i17 += gl5.a.j(5, this.f240149h);
            }
            if (hasFieldNumber(6)) {
                i17 += gl5.a.e(6, this.f240150i);
            }
            if (this.f240151m != null && hasFieldNumber(7)) {
                i17 += gl5.a.j(7, this.f240151m);
            }
            if (this.f240152n != null && hasFieldNumber(8)) {
                i17 += gl5.a.i(8, this.f240152n.computeSize());
            }
            if (this.f240153o != null && hasFieldNumber(9)) {
                i17 += gl5.a.j(9, this.f240153o);
            }
            if (hasFieldNumber(10)) {
                i17 += gl5.a.a(10, this.f240154p);
            }
            if (this.f240155q != null && hasFieldNumber(11)) {
                i17 += gl5.a.i(11, this.f240155q.computeSize());
            }
            if (hasFieldNumber(12)) {
                i17 += gl5.a.a(12, this.f240156r);
            }
            if (this.f240157s != null && hasFieldNumber(13)) {
                i17 += gl5.a.j(13, this.f240157s);
            }
            if (this.f240158t != null && hasFieldNumber(14)) {
                i17 += gl5.a.j(14, this.f240158t);
            }
            if (this.f240159u != null && hasFieldNumber(15)) {
                i17 += gl5.a.j(15, this.f240159u);
            }
            if (hasFieldNumber(16)) {
                i17 += gl5.a.e(16, this.f240160v);
            }
            if (hasFieldNumber(17)) {
                i17 += gl5.a.h(17, this.f240161w);
            }
            if (hasFieldNumber(18)) {
                i17 += gl5.a.a(18, this.f240162x);
            }
            if (hasFieldNumber(19)) {
                i17 += gl5.a.a(19, this.f240163y);
            }
            if (this.f240164z != null && hasFieldNumber(20)) {
                i17 += gl5.a.i(20, this.f240164z.computeSize());
            }
            if (hasFieldNumber(21)) {
                i17 += gl5.a.e(21, this.A);
            }
            if (this.B != null && hasFieldNumber(22)) {
                i17 += gl5.a.i(22, this.B.computeSize());
            }
            if (this.C != null && hasFieldNumber(101)) {
                i17 += gl5.a.i(101, this.C.computeSize());
            }
            if (this.D != null && hasFieldNumber(106)) {
                i17 += gl5.a.i(106, this.D.computeSize());
            }
            if (this.E != null && hasFieldNumber(102)) {
                i17 += gl5.a.i(102, this.E.computeSize());
            }
            if (this.F != null && hasFieldNumber(103)) {
                i17 += gl5.a.i(103, this.F.computeSize());
            }
            if (hasFieldNumber(107)) {
                i17 += gl5.a.a(107, this.G);
            }
            if (this.H != null && hasFieldNumber(108)) {
                i17 += gl5.a.j(108, this.H);
            }
            if (this.I != null && hasFieldNumber(104)) {
                i17 += gl5.a.i(104, this.I.computeSize());
            }
            if (this.f240144J != null && hasFieldNumber(105)) {
                i17 += gl5.a.i(105, this.f240144J.computeSize());
            }
            if (this.K != null && hasFieldNumber(109)) {
                i17 += gl5.a.i(109, this.K.computeSize());
            }
            if (this.L != null && hasFieldNumber(1000)) {
                i17 += gl5.a.i(1000, this.L.computeSize());
            }
            return (this.M == null || !hasFieldNumber(1001)) ? i17 : i17 + gl5.a.i(1001, this.M.computeSize());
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
        ArrayMap arrayMap = this.N;
        if (iIntValue == 1000) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                vz vzVar = new vz();
                if (bArr != null && bArr.length > 0) {
                    vzVar.parseFrom(bArr);
                }
                this.L = vzVar;
            }
            arrayMap.put(1000, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 1001) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                f30 f30Var = new f30();
                if (bArr2 != null && bArr2.length > 0) {
                    f30Var.parseFrom(bArr2);
                }
                this.M = f30Var;
            }
            arrayMap.put(1001, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f240145d = aVar3.k(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f240146e = aVar3.g(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    a20 a20Var = new a20();
                    if (bArr3 != null && bArr3.length > 0) {
                        a20Var.parseFrom(bArr3);
                    }
                    this.f240147f = a20Var;
                }
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ux uxVar = new ux();
                    if (bArr4 != null && bArr4.length > 0) {
                        uxVar.parseFrom(bArr4);
                    }
                    this.f240148g = uxVar;
                }
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                this.f240149h = aVar3.k(iIntValue);
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                this.f240150i = aVar3.g(iIntValue);
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f240151m = aVar3.k(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    lz lzVar = new lz();
                    if (bArr5 != null && bArr5.length > 0) {
                        lzVar.parseFrom(bArr5);
                    }
                    this.f240152n = lzVar;
                }
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            case 9:
                this.f240153o = aVar3.k(iIntValue);
                arrayMap.put(9, Boolean.TRUE);
                return 0;
            case 10:
                this.f240154p = aVar3.c(iIntValue);
                arrayMap.put(10, Boolean.TRUE);
                return 0;
            case 11:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    xy xyVar = new xy();
                    if (bArr6 != null && bArr6.length > 0) {
                        xyVar.parseFrom(bArr6);
                    }
                    this.f240155q = xyVar;
                }
                arrayMap.put(11, Boolean.TRUE);
                return 0;
            case 12:
                this.f240156r = aVar3.c(iIntValue);
                arrayMap.put(12, Boolean.TRUE);
                return 0;
            case 13:
                this.f240157s = aVar3.k(iIntValue);
                arrayMap.put(13, Boolean.TRUE);
                return 0;
            case 14:
                this.f240158t = aVar3.k(iIntValue);
                arrayMap.put(14, Boolean.TRUE);
                return 0;
            case 15:
                this.f240159u = aVar3.k(iIntValue);
                arrayMap.put(15, Boolean.TRUE);
                return 0;
            case 16:
                this.f240160v = aVar3.g(iIntValue);
                arrayMap.put(16, Boolean.TRUE);
                return 0;
            case 17:
                this.f240161w = aVar3.i(iIntValue);
                arrayMap.put(17, Boolean.TRUE);
                return 0;
            case 18:
                this.f240162x = aVar3.c(iIntValue);
                arrayMap.put(18, Boolean.TRUE);
                return 0;
            case 19:
                this.f240163y = aVar3.c(iIntValue);
                arrayMap.put(19, Boolean.TRUE);
                return 0;
            case 20:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    e30 e30Var = new e30();
                    if (bArr7 != null && bArr7.length > 0) {
                        e30Var.parseFrom(bArr7);
                    }
                    this.f240164z = e30Var;
                }
                arrayMap.put(20, Boolean.TRUE);
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                arrayMap.put(21, Boolean.TRUE);
                return 0;
            case 22:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    gz gzVar = new gz();
                    if (bArr8 != null && bArr8.length > 0) {
                        gzVar.parseFrom(bArr8);
                    }
                    this.B = gzVar;
                }
                arrayMap.put(22, Boolean.TRUE);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        LinkedList linkedListJ9 = aVar3.j(iIntValue);
                        int size9 = linkedListJ9.size();
                        for (int i38 = 0; i38 < size9; i38++) {
                            byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                            wz wzVar = new wz();
                            if (bArr9 != null && bArr9.length > 0) {
                                wzVar.parseFrom(bArr9);
                            }
                            this.C = wzVar;
                        }
                        arrayMap.put(101, Boolean.TRUE);
                        return 0;
                    case 102:
                        LinkedList linkedListJ10 = aVar3.j(iIntValue);
                        int size10 = linkedListJ10.size();
                        for (int i39 = 0; i39 < size10; i39++) {
                            byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                            lw lwVar = new lw();
                            if (bArr10 != null && bArr10.length > 0) {
                                lwVar.parseFrom(bArr10);
                            }
                            this.E = lwVar;
                        }
                        arrayMap.put(102, Boolean.TRUE);
                        return 0;
                    case 103:
                        LinkedList linkedListJ11 = aVar3.j(iIntValue);
                        int size11 = linkedListJ11.size();
                        for (int i46 = 0; i46 < size11; i46++) {
                            byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                            sy syVar = new sy();
                            if (bArr11 != null && bArr11.length > 0) {
                                syVar.parseFrom(bArr11);
                            }
                            this.F = syVar;
                        }
                        arrayMap.put(103, Boolean.TRUE);
                        return 0;
                    case 104:
                        LinkedList linkedListJ12 = aVar3.j(iIntValue);
                        int size12 = linkedListJ12.size();
                        for (int i47 = 0; i47 < size12; i47++) {
                            byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                            uz uzVar = new uz();
                            if (bArr12 != null && bArr12.length > 0) {
                                uzVar.parseFrom(bArr12);
                            }
                            this.I = uzVar;
                        }
                        arrayMap.put(104, Boolean.TRUE);
                        return 0;
                    case 105:
                        LinkedList linkedListJ13 = aVar3.j(iIntValue);
                        int size13 = linkedListJ13.size();
                        for (int i48 = 0; i48 < size13; i48++) {
                            byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                            ex exVar = new ex();
                            if (bArr13 != null && bArr13.length > 0) {
                                exVar.parseFrom(bArr13);
                            }
                            this.f240144J = exVar;
                        }
                        arrayMap.put(105, Boolean.TRUE);
                        return 0;
                    case 106:
                        LinkedList linkedListJ14 = aVar3.j(iIntValue);
                        int size14 = linkedListJ14.size();
                        for (int i49 = 0; i49 < size14; i49++) {
                            byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                            d10 d10Var = new d10();
                            if (bArr14 != null && bArr14.length > 0) {
                                d10Var.parseFrom(bArr14);
                            }
                            this.D = d10Var;
                        }
                        arrayMap.put(106, Boolean.TRUE);
                        return 0;
                    case 107:
                        this.G = aVar3.c(iIntValue);
                        arrayMap.put(107, Boolean.TRUE);
                        return 0;
                    case 108:
                        this.H = aVar3.k(iIntValue);
                        arrayMap.put(108, Boolean.TRUE);
                        return 0;
                    case 109:
                        LinkedList linkedListJ15 = aVar3.j(iIntValue);
                        int size15 = linkedListJ15.size();
                        for (int i56 = 0; i56 < size15; i56++) {
                            byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                            yw ywVar = new yw();
                            if (bArr15 != null && bArr15.length > 0) {
                                ywVar.parseFrom(bArr15);
                            }
                            this.K = ywVar;
                        }
                        arrayMap.put(109, Boolean.TRUE);
                        return 0;
                    default:
                        return -1;
                }
        }
    }

    public fz p(lw lwVar) {
        this.E = lwVar;
        this.N.put(102, Boolean.TRUE);
        return this;
    }

    public fz r(String str) {
        this.f240158t = str;
        this.N.put(14, Boolean.TRUE);
        return this;
    }

    public fz s(String str) {
        this.f240159u = str;
        this.N.put(15, Boolean.TRUE);
        return this;
    }

    public fz t(int i16) {
        this.f240160v = i16;
        this.N.put(16, Boolean.TRUE);
        return this;
    }

    public fz u(sy syVar) {
        this.F = syVar;
        this.N.put(103, Boolean.TRUE);
        return this;
    }

    public fz w(boolean z16) {
        this.f240156r = z16;
        this.N.put(12, Boolean.TRUE);
        return this;
    }

    public fz x(String str) {
        this.f240145d = str;
        this.N.put(1, Boolean.TRUE);
        return this;
    }

    public fz y(d10 d10Var) {
        this.D = d10Var;
        this.N.put(106, Boolean.TRUE);
        return this;
    }

    public fz z(String str) {
        this.f240157s = str;
        this.N.put(13, Boolean.TRUE);
        return this;
    }
}
