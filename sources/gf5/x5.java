package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f246008d;

    /* renamed from: e */
    public u5 f246009e;

    /* renamed from: f */
    public s5 f246010f;

    /* renamed from: g */
    public r5 f246011g;

    /* renamed from: i */
    public v5 f246013i;

    /* renamed from: n */
    public String f246015n;

    /* renamed from: o */
    public boolean f246016o;

    /* renamed from: p */
    public q5 f246017p;

    /* renamed from: h */
    public LinkedList f246012h = new LinkedList();

    /* renamed from: m */
    public final LinkedList f246014m = new LinkedList();

    /* renamed from: q */
    public final boolean[] f246018q = new boolean[12];

    static {
        new x5();
    }

    public r5 b() {
        return this.f246018q[4] ? this.f246011g : new r5();
    }

    public s5 c() {
        return this.f246018q[3] ? this.f246010f : new s5();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x5)) {
            return false;
        }
        x5 x5Var = (x5) fVar;
        return oy0.f.a(Integer.valueOf(this.f246008d), Integer.valueOf(x5Var.f246008d)) && oy0.f.a(this.f246009e, x5Var.f246009e) && oy0.f.a(this.f246010f, x5Var.f246010f) && oy0.f.a(this.f246011g, x5Var.f246011g) && oy0.f.a(this.f246012h, x5Var.f246012h) && oy0.f.a(this.f246013i, x5Var.f246013i) && oy0.f.a(this.f246014m, x5Var.f246014m) && oy0.f.a(this.f246015n, x5Var.f246015n) && oy0.f.a(Boolean.valueOf(this.f246016o), Boolean.valueOf(x5Var.f246016o)) && oy0.f.a(this.f246017p, x5Var.f246017p);
    }

    public u5 d() {
        return this.f246018q[2] ? this.f246009e : new u5();
    }

    public v5 e() {
        return this.f246018q[6] ? this.f246013i : new v5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: f */
    public x5 parseFrom(byte[] bArr) {
        return (x5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246014m;
        boolean[] zArr = this.f246018q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246008d);
            }
            u5 u5Var = this.f246009e;
            if (u5Var != null && zArr[2]) {
                aVar.i(2, u5Var.computeSize());
                this.f246009e.writeFields(aVar);
            }
            s5 s5Var = this.f246010f;
            if (s5Var != null && zArr[3]) {
                aVar.i(3, s5Var.computeSize());
                this.f246010f.writeFields(aVar);
            }
            r5 r5Var = this.f246011g;
            if (r5Var != null && zArr[4]) {
                aVar.i(4, r5Var.computeSize());
                this.f246011g.writeFields(aVar);
            }
            aVar.g(5, 1, this.f246012h);
            v5 v5Var = this.f246013i;
            if (v5Var != null && zArr[6]) {
                aVar.i(6, v5Var.computeSize());
                this.f246013i.writeFields(aVar);
            }
            aVar.g(7, 8, linkedList);
            String str = this.f246015n;
            if (str != null && zArr[8]) {
                aVar.j(8, str);
            }
            if (zArr[9]) {
                aVar.a(9, this.f246016o);
            }
            q5 q5Var = this.f246017p;
            if (q5Var != null && zArr[11]) {
                aVar.i(11, q5Var.computeSize());
                this.f246017p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246008d) : 0;
            u5 u5Var2 = this.f246009e;
            if (u5Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, u5Var2.computeSize());
            }
            s5 s5Var2 = this.f246010f;
            if (s5Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, s5Var2.computeSize());
            }
            r5 r5Var2 = this.f246011g;
            if (r5Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, r5Var2.computeSize());
            }
            int iG = iE + gl5.a.g(5, 1, this.f246012h);
            v5 v5Var2 = this.f246013i;
            if (v5Var2 != null && zArr[6]) {
                iG += gl5.a.i(6, v5Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(7, 8, linkedList);
            String str2 = this.f246015n;
            if (str2 != null && zArr[8]) {
                iG2 += gl5.a.j(8, str2);
            }
            if (zArr[9]) {
                iG2 += gl5.a.a(9, this.f246016o);
            }
            q5 q5Var2 = this.f246017p;
            return (q5Var2 == null || !zArr[11]) ? iG2 : iG2 + gl5.a.i(11, q5Var2.computeSize());
        }
        if (i16 == 2) {
            this.f246012h.clear();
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
                this.f246008d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    u5 u5Var3 = new u5();
                    if (bArr != null && bArr.length > 0) {
                        u5Var3.parseFrom(bArr);
                    }
                    this.f246009e = u5Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    s5 s5Var3 = new s5();
                    if (bArr2 != null && bArr2.length > 0) {
                        s5Var3.parseFrom(bArr2);
                    }
                    this.f246010f = s5Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    r5 r5Var3 = new r5();
                    if (bArr3 != null && bArr3.length > 0) {
                        r5Var3.parseFrom(bArr3);
                    }
                    this.f246011g = r5Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f246012h.add(aVar3.k(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    v5 v5Var3 = new v5();
                    if (bArr4 != null && bArr4.length > 0) {
                        v5Var3.parseFrom(bArr4);
                    }
                    this.f246013i = v5Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    w5 w5Var = new w5();
                    if (bArr5 != null && bArr5.length > 0) {
                        w5Var.parseFrom(bArr5);
                    }
                    linkedList.add(w5Var);
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f246015n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246016o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
            default:
                return -1;
            case 11:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    q5 q5Var3 = new q5();
                    if (bArr6 != null && bArr6.length > 0) {
                        q5Var3.parseFrom(bArr6);
                    }
                    this.f246017p = q5Var3;
                }
                zArr[11] = true;
                return 0;
        }
    }
}
