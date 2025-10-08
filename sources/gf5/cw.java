package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cw extends com.tencent.mm.protobuf.f {
    public ed0 A;
    public ed0 B;
    public ed0 C;
    public int D;
    public int E;
    public final boolean[] F = new boolean[36];

    /* renamed from: d, reason: collision with root package name */
    public int f239074d;

    /* renamed from: e, reason: collision with root package name */
    public int f239075e;

    /* renamed from: f, reason: collision with root package name */
    public int f239076f;

    /* renamed from: g, reason: collision with root package name */
    public int f239077g;

    /* renamed from: h, reason: collision with root package name */
    public int f239078h;

    /* renamed from: i, reason: collision with root package name */
    public int f239079i;

    /* renamed from: m, reason: collision with root package name */
    public int f239080m;

    /* renamed from: n, reason: collision with root package name */
    public int f239081n;

    /* renamed from: o, reason: collision with root package name */
    public int f239082o;

    /* renamed from: p, reason: collision with root package name */
    public int f239083p;

    /* renamed from: q, reason: collision with root package name */
    public int f239084q;

    /* renamed from: r, reason: collision with root package name */
    public int f239085r;

    /* renamed from: s, reason: collision with root package name */
    public int f239086s;

    /* renamed from: t, reason: collision with root package name */
    public int f239087t;

    /* renamed from: u, reason: collision with root package name */
    public int f239088u;

    /* renamed from: v, reason: collision with root package name */
    public int f239089v;

    /* renamed from: w, reason: collision with root package name */
    public int f239090w;

    /* renamed from: x, reason: collision with root package name */
    public String f239091x;

    /* renamed from: y, reason: collision with root package name */
    public ed0 f239092y;

    /* renamed from: z, reason: collision with root package name */
    public ed0 f239093z;

    static {
        new cw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cw parseFrom(byte[] bArr) {
        return (cw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cw)) {
            return false;
        }
        cw cwVar = (cw) fVar;
        return oy0.f.a(Integer.valueOf(this.f239074d), Integer.valueOf(cwVar.f239074d)) && oy0.f.a(Integer.valueOf(this.f239075e), Integer.valueOf(cwVar.f239075e)) && oy0.f.a(Integer.valueOf(this.f239076f), Integer.valueOf(cwVar.f239076f)) && oy0.f.a(Integer.valueOf(this.f239077g), Integer.valueOf(cwVar.f239077g)) && oy0.f.a(Integer.valueOf(this.f239078h), Integer.valueOf(cwVar.f239078h)) && oy0.f.a(Integer.valueOf(this.f239079i), Integer.valueOf(cwVar.f239079i)) && oy0.f.a(Integer.valueOf(this.f239080m), Integer.valueOf(cwVar.f239080m)) && oy0.f.a(Integer.valueOf(this.f239081n), Integer.valueOf(cwVar.f239081n)) && oy0.f.a(Integer.valueOf(this.f239082o), Integer.valueOf(cwVar.f239082o)) && oy0.f.a(Integer.valueOf(this.f239083p), Integer.valueOf(cwVar.f239083p)) && oy0.f.a(Integer.valueOf(this.f239084q), Integer.valueOf(cwVar.f239084q)) && oy0.f.a(Integer.valueOf(this.f239085r), Integer.valueOf(cwVar.f239085r)) && oy0.f.a(Integer.valueOf(this.f239086s), Integer.valueOf(cwVar.f239086s)) && oy0.f.a(Integer.valueOf(this.f239087t), Integer.valueOf(cwVar.f239087t)) && oy0.f.a(Integer.valueOf(this.f239088u), Integer.valueOf(cwVar.f239088u)) && oy0.f.a(Integer.valueOf(this.f239089v), Integer.valueOf(cwVar.f239089v)) && oy0.f.a(Integer.valueOf(this.f239090w), Integer.valueOf(cwVar.f239090w)) && oy0.f.a(this.f239091x, cwVar.f239091x) && oy0.f.a(this.f239092y, cwVar.f239092y) && oy0.f.a(this.f239093z, cwVar.f239093z) && oy0.f.a(this.A, cwVar.A) && oy0.f.a(this.B, cwVar.B) && oy0.f.a(this.C, cwVar.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(cwVar.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(cwVar.E));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.F;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239074d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239075e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239076f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239077g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239078h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239079i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239080m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f239081n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f239082o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f239083p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f239084q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f239085r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f239086s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f239087t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f239088u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f239089v);
            }
            if (zArr[26]) {
                aVar.e(26, this.f239090w);
            }
            String str = this.f239091x;
            if (str != null && zArr[28]) {
                aVar.j(28, str);
            }
            ed0 ed0Var = this.f239092y;
            if (ed0Var != null && zArr[29]) {
                aVar.i(29, ed0Var.computeSize());
                this.f239092y.writeFields(aVar);
            }
            ed0 ed0Var2 = this.f239093z;
            if (ed0Var2 != null && zArr[30]) {
                aVar.i(30, ed0Var2.computeSize());
                this.f239093z.writeFields(aVar);
            }
            ed0 ed0Var3 = this.A;
            if (ed0Var3 != null && zArr[31]) {
                aVar.i(31, ed0Var3.computeSize());
                this.A.writeFields(aVar);
            }
            ed0 ed0Var4 = this.B;
            if (ed0Var4 != null && zArr[32]) {
                aVar.i(32, ed0Var4.computeSize());
                this.B.writeFields(aVar);
            }
            ed0 ed0Var5 = this.C;
            if (ed0Var5 != null && zArr[33]) {
                aVar.i(33, ed0Var5.computeSize());
                this.C.writeFields(aVar);
            }
            if (zArr[34]) {
                aVar.e(34, this.D);
            }
            if (zArr[35]) {
                aVar.e(35, this.E);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f239074d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239075e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239076f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239077g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239078h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239079i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239080m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f239081n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f239082o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f239083p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f239084q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f239085r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f239086s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f239087t);
            }
            if (zArr[15]) {
                iE += gl5.a.e(15, this.f239088u);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f239089v);
            }
            if (zArr[26]) {
                iE += gl5.a.e(26, this.f239090w);
            }
            String str2 = this.f239091x;
            if (str2 != null && zArr[28]) {
                iE += gl5.a.j(28, str2);
            }
            ed0 ed0Var6 = this.f239092y;
            if (ed0Var6 != null && zArr[29]) {
                iE += gl5.a.i(29, ed0Var6.computeSize());
            }
            ed0 ed0Var7 = this.f239093z;
            if (ed0Var7 != null && zArr[30]) {
                iE += gl5.a.i(30, ed0Var7.computeSize());
            }
            ed0 ed0Var8 = this.A;
            if (ed0Var8 != null && zArr[31]) {
                iE += gl5.a.i(31, ed0Var8.computeSize());
            }
            ed0 ed0Var9 = this.B;
            if (ed0Var9 != null && zArr[32]) {
                iE += gl5.a.i(32, ed0Var9.computeSize());
            }
            ed0 ed0Var10 = this.C;
            if (ed0Var10 != null && zArr[33]) {
                iE += gl5.a.i(33, ed0Var10.computeSize());
            }
            if (zArr[34]) {
                iE += gl5.a.e(34, this.D);
            }
            return zArr[35] ? iE + gl5.a.e(35, this.E) : iE;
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
        if (iIntValue == 26) {
            this.f239090w = aVar3.g(iIntValue);
            zArr[26] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f239074d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239075e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239076f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239077g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239078h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239079i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239080m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239081n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239082o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239083p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239084q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239085r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239086s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f239087t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f239088u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f239089v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 28:
                        this.f239091x = aVar3.k(iIntValue);
                        zArr[28] = true;
                        return 0;
                    case 29:
                        LinkedList linkedListJ = aVar3.j(iIntValue);
                        int size = linkedListJ.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            byte[] bArr = (byte[]) linkedListJ.get(i17);
                            ed0 ed0Var11 = new ed0();
                            if (bArr != null && bArr.length > 0) {
                                ed0Var11.parseFrom(bArr);
                            }
                            this.f239092y = ed0Var11;
                        }
                        zArr[29] = true;
                        return 0;
                    case 30:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                            ed0 ed0Var12 = new ed0();
                            if (bArr2 != null && bArr2.length > 0) {
                                ed0Var12.parseFrom(bArr2);
                            }
                            this.f239093z = ed0Var12;
                        }
                        zArr[30] = true;
                        return 0;
                    case 31:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                            ed0 ed0Var13 = new ed0();
                            if (bArr3 != null && bArr3.length > 0) {
                                ed0Var13.parseFrom(bArr3);
                            }
                            this.A = ed0Var13;
                        }
                        zArr[31] = true;
                        return 0;
                    case 32:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i26 = 0; i26 < size4; i26++) {
                            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                            ed0 ed0Var14 = new ed0();
                            if (bArr4 != null && bArr4.length > 0) {
                                ed0Var14.parseFrom(bArr4);
                            }
                            this.B = ed0Var14;
                        }
                        zArr[32] = true;
                        return 0;
                    case 33:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i27 = 0; i27 < size5; i27++) {
                            byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                            ed0 ed0Var15 = new ed0();
                            if (bArr5 != null && bArr5.length > 0) {
                                ed0Var15.parseFrom(bArr5);
                            }
                            this.C = ed0Var15;
                        }
                        zArr[33] = true;
                        return 0;
                    case 34:
                        this.D = aVar3.g(iIntValue);
                        zArr[34] = true;
                        return 0;
                    case 35:
                        this.E = aVar3.g(iIntValue);
                        zArr[35] = true;
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
