package gf5;

import android.util.ArrayMap;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class m4 extends com.tencent.mm.protobuf.f {
    public boolean B;
    public int C;
    public String D;
    public int E;
    public l4 F;
    public String G;
    public int I;

    /* renamed from: J */
    public int f242182J;
    public int K;
    public int L;
    public String M;
    public zu N;
    public int P;
    public String Q;
    public boolean R;
    public String S;
    public String T;
    public String U;
    public String W;
    public int X;
    public int Y;
    public String Z;

    /* renamed from: d */
    public long f242183d;

    /* renamed from: e */
    public String f242184e;

    /* renamed from: g */
    public int f242186g;

    /* renamed from: h */
    public int f242187h;

    /* renamed from: i */
    public int f242188i;

    /* renamed from: l1 */
    public f4 f242189l1;

    /* renamed from: m */
    public int f242190m;

    /* renamed from: n */
    public String f242191n;

    /* renamed from: o */
    public e4 f242192o;

    /* renamed from: p */
    public e4 f242193p;

    /* renamed from: p0 */
    public j4 f242194p0;

    /* renamed from: p1 */
    public x5 f242195p1;

    /* renamed from: q */
    public int f242196q;

    /* renamed from: q1 */
    public x5 f242197q1;

    /* renamed from: r */
    public String f242198r;

    /* renamed from: s */
    public String f242200s;

    /* renamed from: t */
    public String f242201t;

    /* renamed from: u */
    public int f242202u;

    /* renamed from: w */
    public int f242204w;

    /* renamed from: x */
    public String f242205x;

    /* renamed from: x0 */
    public String f242206x0;

    /* renamed from: y */
    public String f242207y;

    /* renamed from: y0 */
    public int f242208y0;

    /* renamed from: z */
    public boolean f242209z;

    /* renamed from: f */
    public final LinkedList f242185f = new LinkedList();

    /* renamed from: v */
    public final LinkedList f242203v = new LinkedList();
    public final LinkedList A = new LinkedList();
    public final LinkedList H = new LinkedList();
    public final LinkedList V = new LinkedList();

    /* renamed from: r1 */
    public final ArrayMap f242199r1 = new ArrayMap();

    static {
        new m4();
    }

    public x5 b() {
        return hasFieldNumber(202) ? this.f242195p1 : new x5();
    }

    public e4 c() {
        return hasFieldNumber(10) ? this.f242193p : new e4();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) fVar;
        return oy0.f.a(Long.valueOf(this.f242183d), Long.valueOf(m4Var.f242183d)) && oy0.f.a(this.f242184e, m4Var.f242184e) && oy0.f.a(this.f242185f, m4Var.f242185f) && oy0.f.a(Integer.valueOf(this.f242186g), Integer.valueOf(m4Var.f242186g)) && oy0.f.a(Integer.valueOf(this.f242187h), Integer.valueOf(m4Var.f242187h)) && oy0.f.a(Integer.valueOf(this.f242188i), Integer.valueOf(m4Var.f242188i)) && oy0.f.a(Integer.valueOf(this.f242190m), Integer.valueOf(m4Var.f242190m)) && oy0.f.a(this.f242191n, m4Var.f242191n) && oy0.f.a(this.f242192o, m4Var.f242192o) && oy0.f.a(this.f242193p, m4Var.f242193p) && oy0.f.a(Integer.valueOf(this.f242196q), Integer.valueOf(m4Var.f242196q)) && oy0.f.a(this.f242198r, m4Var.f242198r) && oy0.f.a(this.f242200s, m4Var.f242200s) && oy0.f.a(this.f242201t, m4Var.f242201t) && oy0.f.a(Integer.valueOf(this.f242202u), Integer.valueOf(m4Var.f242202u)) && oy0.f.a(this.f242203v, m4Var.f242203v) && oy0.f.a(Integer.valueOf(this.f242204w), Integer.valueOf(m4Var.f242204w)) && oy0.f.a(this.f242205x, m4Var.f242205x) && oy0.f.a(this.f242207y, m4Var.f242207y) && oy0.f.a(Boolean.valueOf(this.f242209z), Boolean.valueOf(m4Var.f242209z)) && oy0.f.a(this.A, m4Var.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(m4Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(m4Var.C)) && oy0.f.a(this.D, m4Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(m4Var.E)) && oy0.f.a(this.F, m4Var.F) && oy0.f.a(this.G, m4Var.G) && oy0.f.a(this.H, m4Var.H) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(m4Var.I)) && oy0.f.a(Integer.valueOf(this.f242182J), Integer.valueOf(m4Var.f242182J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(m4Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(m4Var.L)) && oy0.f.a(this.M, m4Var.M) && oy0.f.a(this.N, m4Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(m4Var.P)) && oy0.f.a(this.Q, m4Var.Q) && oy0.f.a(Boolean.valueOf(this.R), Boolean.valueOf(m4Var.R)) && oy0.f.a(this.S, m4Var.S) && oy0.f.a(this.T, m4Var.T) && oy0.f.a(this.U, m4Var.U) && oy0.f.a(this.V, m4Var.V) && oy0.f.a(this.W, m4Var.W) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(m4Var.X)) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(m4Var.Y)) && oy0.f.a(this.Z, m4Var.Z) && oy0.f.a(this.f242194p0, m4Var.f242194p0) && oy0.f.a(this.f242206x0, m4Var.f242206x0) && oy0.f.a(Integer.valueOf(this.f242208y0), Integer.valueOf(m4Var.f242208y0)) && oy0.f.a(this.f242189l1, m4Var.f242189l1) && oy0.f.a(this.f242195p1, m4Var.f242195p1) && oy0.f.a(this.f242197q1, m4Var.f242197q1);
    }

    public j4 d() {
        return hasFieldNumber(56) ? this.f242194p0 : new j4();
    }

    public String e() {
        return hasFieldNumber(24) ? this.D : "";
    }

    public l4 f() {
        return hasFieldNumber(26) ? this.F : new l4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: g */
    public m4 parseFrom(byte[] bArr) {
        return (m4) super.parseFrom(bArr);
    }

    public String getTitle() {
        return hasFieldNumber(2) ? this.f242184e : "";
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f242199r1.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.h(1, this.f242183d);
            }
            if (this.f242184e != null && hasFieldNumber(2)) {
                aVar.j(2, this.f242184e);
            }
            aVar.g(3, 1, this.f242185f);
            if (hasFieldNumber(4)) {
                aVar.f(4, this.f242186g);
            }
            if (hasFieldNumber(5)) {
                aVar.f(5, this.f242187h);
            }
            if (hasFieldNumber(6)) {
                aVar.f(6, this.f242188i);
            }
            if (hasFieldNumber(7)) {
                aVar.f(7, this.f242190m);
            }
            if (this.f242191n != null && hasFieldNumber(8)) {
                aVar.j(8, this.f242191n);
            }
            if (this.f242192o != null && hasFieldNumber(9)) {
                aVar.i(9, this.f242192o.computeSize());
                this.f242192o.writeFields(aVar);
            }
            if (this.f242193p != null && hasFieldNumber(10)) {
                aVar.i(10, this.f242193p.computeSize());
                this.f242193p.writeFields(aVar);
            }
            if (hasFieldNumber(11)) {
                aVar.f(11, this.f242196q);
            }
            if (this.f242198r != null && hasFieldNumber(12)) {
                aVar.j(12, this.f242198r);
            }
            if (this.f242200s != null && hasFieldNumber(13)) {
                aVar.j(13, this.f242200s);
            }
            if (this.f242201t != null && hasFieldNumber(14)) {
                aVar.j(14, this.f242201t);
            }
            if (hasFieldNumber(15)) {
                aVar.f(15, this.f242202u);
            }
            aVar.g(16, 8, this.f242203v);
            if (hasFieldNumber(17)) {
                aVar.f(17, this.f242204w);
            }
            if (this.f242205x != null && hasFieldNumber(18)) {
                aVar.j(18, this.f242205x);
            }
            if (this.f242207y != null && hasFieldNumber(19)) {
                aVar.j(19, this.f242207y);
            }
            if (hasFieldNumber(20)) {
                aVar.a(20, this.f242209z);
            }
            aVar.g(21, 8, this.A);
            if (hasFieldNumber(22)) {
                aVar.a(22, this.B);
            }
            if (hasFieldNumber(23)) {
                aVar.f(23, this.C);
            }
            if (this.D != null && hasFieldNumber(24)) {
                aVar.j(24, this.D);
            }
            if (hasFieldNumber(25)) {
                aVar.f(25, this.E);
            }
            if (this.F != null && hasFieldNumber(26)) {
                aVar.i(26, this.F.computeSize());
                this.F.writeFields(aVar);
            }
            if (this.G != null && hasFieldNumber(27)) {
                aVar.j(27, this.G);
            }
            aVar.g(28, 1, this.H);
            if (hasFieldNumber(29)) {
                aVar.f(29, this.I);
            }
            if (hasFieldNumber(30)) {
                aVar.f(30, this.f242182J);
            }
            if (hasFieldNumber(31)) {
                aVar.f(31, this.K);
            }
            if (hasFieldNumber(32)) {
                aVar.f(32, this.L);
            }
            if (this.M != null && hasFieldNumber(33)) {
                aVar.j(33, this.M);
            }
            if (this.N != null && hasFieldNumber(34)) {
                aVar.i(34, this.N.computeSize());
                this.N.writeFields(aVar);
            }
            if (hasFieldNumber(35)) {
                aVar.f(35, this.P);
            }
            if (this.Q != null && hasFieldNumber(36)) {
                aVar.j(36, this.Q);
            }
            if (hasFieldNumber(37)) {
                aVar.a(37, this.R);
            }
            if (this.S != null && hasFieldNumber(38)) {
                aVar.j(38, this.S);
            }
            if (this.T != null && hasFieldNumber(39)) {
                aVar.j(39, this.T);
            }
            if (this.U != null && hasFieldNumber(41)) {
                aVar.j(41, this.U);
            }
            aVar.g(46, 8, this.V);
            if (this.W != null && hasFieldNumber(47)) {
                aVar.j(47, this.W);
            }
            if (hasFieldNumber(48)) {
                aVar.f(48, this.X);
            }
            if (hasFieldNumber(49)) {
                aVar.f(49, this.Y);
            }
            if (this.Z != null && hasFieldNumber(50)) {
                aVar.j(50, this.Z);
            }
            if (this.f242194p0 != null && hasFieldNumber(56)) {
                aVar.i(56, this.f242194p0.computeSize());
                this.f242194p0.writeFields(aVar);
            }
            if (this.f242206x0 != null && hasFieldNumber(69)) {
                aVar.j(69, this.f242206x0);
            }
            if (hasFieldNumber(200)) {
                aVar.f(200, this.f242208y0);
            }
            if (this.f242189l1 != null && hasFieldNumber(201)) {
                aVar.i(201, this.f242189l1.computeSize());
                this.f242189l1.writeFields(aVar);
            }
            if (this.f242195p1 != null && hasFieldNumber(202)) {
                aVar.i(202, this.f242195p1.computeSize());
                this.f242195p1.writeFields(aVar);
            }
            if (this.f242197q1 != null && hasFieldNumber(203)) {
                aVar.i(203, this.f242197q1.computeSize());
                this.f242197q1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = hasFieldNumber(1) ? gl5.a.h(1, this.f242183d) + 0 : 0;
            if (this.f242184e != null && hasFieldNumber(2)) {
                iH += gl5.a.j(2, this.f242184e);
            }
            int iG = iH + gl5.a.g(3, 1, this.f242185f);
            if (hasFieldNumber(4)) {
                iG += gl5.a.f(4, this.f242186g);
            }
            if (hasFieldNumber(5)) {
                iG += gl5.a.f(5, this.f242187h);
            }
            if (hasFieldNumber(6)) {
                iG += gl5.a.f(6, this.f242188i);
            }
            if (hasFieldNumber(7)) {
                iG += gl5.a.f(7, this.f242190m);
            }
            if (this.f242191n != null && hasFieldNumber(8)) {
                iG += gl5.a.j(8, this.f242191n);
            }
            if (this.f242192o != null && hasFieldNumber(9)) {
                iG += gl5.a.i(9, this.f242192o.computeSize());
            }
            if (this.f242193p != null && hasFieldNumber(10)) {
                iG += gl5.a.i(10, this.f242193p.computeSize());
            }
            if (hasFieldNumber(11)) {
                iG += gl5.a.f(11, this.f242196q);
            }
            if (this.f242198r != null && hasFieldNumber(12)) {
                iG += gl5.a.j(12, this.f242198r);
            }
            if (this.f242200s != null && hasFieldNumber(13)) {
                iG += gl5.a.j(13, this.f242200s);
            }
            if (this.f242201t != null && hasFieldNumber(14)) {
                iG += gl5.a.j(14, this.f242201t);
            }
            if (hasFieldNumber(15)) {
                iG += gl5.a.f(15, this.f242202u);
            }
            int iG2 = iG + gl5.a.g(16, 8, this.f242203v);
            if (hasFieldNumber(17)) {
                iG2 += gl5.a.f(17, this.f242204w);
            }
            if (this.f242205x != null && hasFieldNumber(18)) {
                iG2 += gl5.a.j(18, this.f242205x);
            }
            if (this.f242207y != null && hasFieldNumber(19)) {
                iG2 += gl5.a.j(19, this.f242207y);
            }
            if (hasFieldNumber(20)) {
                iG2 += gl5.a.a(20, this.f242209z);
            }
            int iG3 = iG2 + gl5.a.g(21, 8, this.A);
            if (hasFieldNumber(22)) {
                iG3 += gl5.a.a(22, this.B);
            }
            if (hasFieldNumber(23)) {
                iG3 += gl5.a.f(23, this.C);
            }
            if (this.D != null && hasFieldNumber(24)) {
                iG3 += gl5.a.j(24, this.D);
            }
            if (hasFieldNumber(25)) {
                iG3 += gl5.a.f(25, this.E);
            }
            if (this.F != null && hasFieldNumber(26)) {
                iG3 += gl5.a.i(26, this.F.computeSize());
            }
            if (this.G != null && hasFieldNumber(27)) {
                iG3 += gl5.a.j(27, this.G);
            }
            int iG4 = iG3 + gl5.a.g(28, 1, this.H);
            if (hasFieldNumber(29)) {
                iG4 += gl5.a.f(29, this.I);
            }
            if (hasFieldNumber(30)) {
                iG4 += gl5.a.f(30, this.f242182J);
            }
            if (hasFieldNumber(31)) {
                iG4 += gl5.a.f(31, this.K);
            }
            if (hasFieldNumber(32)) {
                iG4 += gl5.a.f(32, this.L);
            }
            if (this.M != null && hasFieldNumber(33)) {
                iG4 += gl5.a.j(33, this.M);
            }
            if (this.N != null && hasFieldNumber(34)) {
                iG4 += gl5.a.i(34, this.N.computeSize());
            }
            if (hasFieldNumber(35)) {
                iG4 += gl5.a.f(35, this.P);
            }
            if (this.Q != null && hasFieldNumber(36)) {
                iG4 += gl5.a.j(36, this.Q);
            }
            if (hasFieldNumber(37)) {
                iG4 += gl5.a.a(37, this.R);
            }
            if (this.S != null && hasFieldNumber(38)) {
                iG4 += gl5.a.j(38, this.S);
            }
            if (this.T != null && hasFieldNumber(39)) {
                iG4 += gl5.a.j(39, this.T);
            }
            if (this.U != null && hasFieldNumber(41)) {
                iG4 += gl5.a.j(41, this.U);
            }
            int iG5 = iG4 + gl5.a.g(46, 8, this.V);
            if (this.W != null && hasFieldNumber(47)) {
                iG5 += gl5.a.j(47, this.W);
            }
            if (hasFieldNumber(48)) {
                iG5 += gl5.a.f(48, this.X);
            }
            if (hasFieldNumber(49)) {
                iG5 += gl5.a.f(49, this.Y);
            }
            if (this.Z != null && hasFieldNumber(50)) {
                iG5 += gl5.a.j(50, this.Z);
            }
            if (this.f242194p0 != null && hasFieldNumber(56)) {
                iG5 += gl5.a.i(56, this.f242194p0.computeSize());
            }
            if (this.f242206x0 != null && hasFieldNumber(69)) {
                iG5 += gl5.a.j(69, this.f242206x0);
            }
            if (hasFieldNumber(200)) {
                iG5 += gl5.a.f(200, this.f242208y0);
            }
            if (this.f242189l1 != null && hasFieldNumber(201)) {
                iG5 += gl5.a.i(201, this.f242189l1.computeSize());
            }
            if (this.f242195p1 != null && hasFieldNumber(202)) {
                iG5 += gl5.a.i(202, this.f242195p1.computeSize());
            }
            return (this.f242197q1 == null || !hasFieldNumber(203)) ? iG5 : iG5 + gl5.a.i(203, this.f242197q1.computeSize());
        }
        if (i16 == 2) {
            this.f242185f.clear();
            this.f242203v.clear();
            this.A.clear();
            this.H.clear();
            this.V.clear();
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
        ArrayMap arrayMap = this.f242199r1;
        if (iIntValue == 41) {
            this.U = aVar3.k(iIntValue);
            arrayMap.put(41, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 56) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                j4 j4Var = new j4();
                if (bArr != null && bArr.length > 0) {
                    j4Var.parseFrom(bArr);
                }
                this.f242194p0 = j4Var;
            }
            arrayMap.put(56, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 69) {
            this.f242206x0 = aVar3.k(iIntValue);
            arrayMap.put(69, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f242183d = aVar3.i(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f242184e = aVar3.k(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f242185f.add(aVar3.k(iIntValue));
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f242186g = aVar3.h(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                this.f242187h = aVar3.h(iIntValue);
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                this.f242188i = aVar3.h(iIntValue);
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f242190m = aVar3.h(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                this.f242191n = aVar3.k(iIntValue);
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    e4 e4Var = new e4();
                    if (bArr2 != null && bArr2.length > 0) {
                        e4Var.parseFrom(bArr2);
                    }
                    this.f242192o = e4Var;
                }
                arrayMap.put(9, Boolean.TRUE);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    e4 e4Var2 = new e4();
                    if (bArr3 != null && bArr3.length > 0) {
                        e4Var2.parseFrom(bArr3);
                    }
                    this.f242193p = e4Var2;
                }
                arrayMap.put(10, Boolean.TRUE);
                return 0;
            case 11:
                this.f242196q = aVar3.h(iIntValue);
                arrayMap.put(11, Boolean.TRUE);
                return 0;
            case 12:
                this.f242198r = aVar3.k(iIntValue);
                arrayMap.put(12, Boolean.TRUE);
                return 0;
            case 13:
                this.f242200s = aVar3.k(iIntValue);
                arrayMap.put(13, Boolean.TRUE);
                return 0;
            case 14:
                this.f242201t = aVar3.k(iIntValue);
                arrayMap.put(14, Boolean.TRUE);
                return 0;
            case 15:
                this.f242202u = aVar3.h(iIntValue);
                arrayMap.put(15, Boolean.TRUE);
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    d4 d4Var = new d4();
                    if (bArr4 != null && bArr4.length > 0) {
                        d4Var.parseFrom(bArr4);
                    }
                    this.f242203v.add(d4Var);
                }
                arrayMap.put(16, Boolean.TRUE);
                return 0;
            case 17:
                this.f242204w = aVar3.h(iIntValue);
                arrayMap.put(17, Boolean.TRUE);
                return 0;
            case 18:
                this.f242205x = aVar3.k(iIntValue);
                arrayMap.put(18, Boolean.TRUE);
                return 0;
            case 19:
                this.f242207y = aVar3.k(iIntValue);
                arrayMap.put(19, Boolean.TRUE);
                return 0;
            case 20:
                this.f242209z = aVar3.c(iIntValue);
                arrayMap.put(20, Boolean.TRUE);
                return 0;
            case 21:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    k4 k4Var = new k4();
                    if (bArr5 != null && bArr5.length > 0) {
                        k4Var.parseFrom(bArr5);
                    }
                    this.A.add(k4Var);
                }
                arrayMap.put(21, Boolean.TRUE);
                return 0;
            case 22:
                this.B = aVar3.c(iIntValue);
                arrayMap.put(22, Boolean.TRUE);
                return 0;
            case 23:
                this.C = aVar3.h(iIntValue);
                arrayMap.put(23, Boolean.TRUE);
                return 0;
            case 24:
                this.D = aVar3.k(iIntValue);
                arrayMap.put(24, Boolean.TRUE);
                return 0;
            case 25:
                this.E = aVar3.h(iIntValue);
                arrayMap.put(25, Boolean.TRUE);
                return 0;
            case 26:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    l4 l4Var = new l4();
                    if (bArr6 != null && bArr6.length > 0) {
                        l4Var.parseFrom(bArr6);
                    }
                    this.F = l4Var;
                }
                arrayMap.put(26, Boolean.TRUE);
                return 0;
            case 27:
                this.G = aVar3.k(iIntValue);
                arrayMap.put(27, Boolean.TRUE);
                return 0;
            case 28:
                this.H.add(aVar3.k(iIntValue));
                arrayMap.put(28, Boolean.TRUE);
                return 0;
            case 29:
                this.I = aVar3.h(iIntValue);
                arrayMap.put(29, Boolean.TRUE);
                return 0;
            case 30:
                this.f242182J = aVar3.h(iIntValue);
                arrayMap.put(30, Boolean.TRUE);
                return 0;
            case 31:
                this.K = aVar3.h(iIntValue);
                arrayMap.put(31, Boolean.TRUE);
                return 0;
            case 32:
                this.L = aVar3.h(iIntValue);
                arrayMap.put(32, Boolean.TRUE);
                return 0;
            case 33:
                this.M = aVar3.k(iIntValue);
                arrayMap.put(33, Boolean.TRUE);
                return 0;
            case 34:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    zu zuVar = new zu();
                    if (bArr7 != null && bArr7.length > 0) {
                        zuVar.parseFrom(bArr7);
                    }
                    this.N = zuVar;
                }
                arrayMap.put(34, Boolean.TRUE);
                return 0;
            case 35:
                this.P = aVar3.h(iIntValue);
                arrayMap.put(35, Boolean.TRUE);
                return 0;
            case 36:
                this.Q = aVar3.k(iIntValue);
                arrayMap.put(36, Boolean.TRUE);
                return 0;
            case 37:
                this.R = aVar3.c(iIntValue);
                arrayMap.put(37, Boolean.TRUE);
                return 0;
            case 38:
                this.S = aVar3.k(iIntValue);
                arrayMap.put(38, Boolean.TRUE);
                return 0;
            case 39:
                this.T = aVar3.k(iIntValue);
                arrayMap.put(39, Boolean.TRUE);
                return 0;
            default:
                switch (iIntValue) {
                    case 46:
                        LinkedList linkedListJ8 = aVar3.j(iIntValue);
                        int size8 = linkedListJ8.size();
                        for (int i36 = 0; i36 < size8; i36++) {
                            byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                            h4 h4Var = new h4();
                            if (bArr8 != null && bArr8.length > 0) {
                                h4Var.parseFrom(bArr8);
                            }
                            this.V.add(h4Var);
                        }
                        arrayMap.put(46, Boolean.TRUE);
                        return 0;
                    case 47:
                        this.W = aVar3.k(iIntValue);
                        arrayMap.put(47, Boolean.TRUE);
                        return 0;
                    case 48:
                        this.X = aVar3.h(iIntValue);
                        arrayMap.put(48, Boolean.TRUE);
                        return 0;
                    case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                        this.Y = aVar3.h(iIntValue);
                        arrayMap.put(49, Boolean.TRUE);
                        return 0;
                    case 50:
                        this.Z = aVar3.k(iIntValue);
                        arrayMap.put(50, Boolean.TRUE);
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 200:
                                this.f242208y0 = aVar3.h(iIntValue);
                                arrayMap.put(200, Boolean.TRUE);
                                return 0;
                            case 201:
                                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                                int size9 = linkedListJ9.size();
                                for (int i37 = 0; i37 < size9; i37++) {
                                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                                    f4 f4Var = new f4();
                                    if (bArr9 != null && bArr9.length > 0) {
                                        f4Var.parseFrom(bArr9);
                                    }
                                    this.f242189l1 = f4Var;
                                }
                                arrayMap.put(201, Boolean.TRUE);
                                return 0;
                            case 202:
                                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                                int size10 = linkedListJ10.size();
                                for (int i38 = 0; i38 < size10; i38++) {
                                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                                    x5 x5Var = new x5();
                                    if (bArr10 != null && bArr10.length > 0) {
                                        x5Var.parseFrom(bArr10);
                                    }
                                    this.f242195p1 = x5Var;
                                }
                                arrayMap.put(202, Boolean.TRUE);
                                return 0;
                            case 203:
                                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                                int size11 = linkedListJ11.size();
                                for (int i39 = 0; i39 < size11; i39++) {
                                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                                    x5 x5Var2 = new x5();
                                    if (bArr11 != null && bArr11.length > 0) {
                                        x5Var2.parseFrom(bArr11);
                                    }
                                    this.f242197q1 = x5Var2;
                                }
                                arrayMap.put(203, Boolean.TRUE);
                                return 0;
                            default:
                                return -1;
                        }
                }
        }
    }
}
