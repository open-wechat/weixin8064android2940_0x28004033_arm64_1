package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class up6 extends yf5 {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public nh5 f411848J;
    public long K;
    public nh5 L;
    public String M;

    /* renamed from: d, reason: collision with root package name */
    public int f411849d;

    /* renamed from: e, reason: collision with root package name */
    public int f411850e;

    /* renamed from: g, reason: collision with root package name */
    public long f411852g;

    /* renamed from: h, reason: collision with root package name */
    public int f411853h;

    /* renamed from: i, reason: collision with root package name */
    public bq6 f411854i;

    /* renamed from: m, reason: collision with root package name */
    public int f411855m;

    /* renamed from: o, reason: collision with root package name */
    public int f411857o;

    /* renamed from: p, reason: collision with root package name */
    public int f411858p;

    /* renamed from: q, reason: collision with root package name */
    public int f411859q;

    /* renamed from: r, reason: collision with root package name */
    public int f411860r;

    /* renamed from: s, reason: collision with root package name */
    public int f411861s;

    /* renamed from: t, reason: collision with root package name */
    public int f411862t;

    /* renamed from: u, reason: collision with root package name */
    public int f411863u;

    /* renamed from: v, reason: collision with root package name */
    public int f411864v;

    /* renamed from: w, reason: collision with root package name */
    public int f411865w;

    /* renamed from: x, reason: collision with root package name */
    public int f411866x;

    /* renamed from: y, reason: collision with root package name */
    public int f411867y;

    /* renamed from: z, reason: collision with root package name */
    public int f411868z;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f411851f = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f411856n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof up6)) {
            return false;
        }
        up6 up6Var = (up6) fVar;
        return oy0.f.a(this.BaseResponse, up6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411849d), Integer.valueOf(up6Var.f411849d)) && oy0.f.a(Integer.valueOf(this.f411850e), Integer.valueOf(up6Var.f411850e)) && oy0.f.a(this.f411851f, up6Var.f411851f) && oy0.f.a(Long.valueOf(this.f411852g), Long.valueOf(up6Var.f411852g)) && oy0.f.a(Integer.valueOf(this.f411853h), Integer.valueOf(up6Var.f411853h)) && oy0.f.a(this.f411854i, up6Var.f411854i) && oy0.f.a(Integer.valueOf(this.f411855m), Integer.valueOf(up6Var.f411855m)) && oy0.f.a(this.f411856n, up6Var.f411856n) && oy0.f.a(Integer.valueOf(this.f411857o), Integer.valueOf(up6Var.f411857o)) && oy0.f.a(Integer.valueOf(this.f411858p), Integer.valueOf(up6Var.f411858p)) && oy0.f.a(Integer.valueOf(this.f411859q), Integer.valueOf(up6Var.f411859q)) && oy0.f.a(Integer.valueOf(this.f411860r), Integer.valueOf(up6Var.f411860r)) && oy0.f.a(Integer.valueOf(this.f411861s), Integer.valueOf(up6Var.f411861s)) && oy0.f.a(Integer.valueOf(this.f411862t), Integer.valueOf(up6Var.f411862t)) && oy0.f.a(Integer.valueOf(this.f411863u), Integer.valueOf(up6Var.f411863u)) && oy0.f.a(Integer.valueOf(this.f411864v), Integer.valueOf(up6Var.f411864v)) && oy0.f.a(Integer.valueOf(this.f411865w), Integer.valueOf(up6Var.f411865w)) && oy0.f.a(Integer.valueOf(this.f411866x), Integer.valueOf(up6Var.f411866x)) && oy0.f.a(Integer.valueOf(this.f411867y), Integer.valueOf(up6Var.f411867y)) && oy0.f.a(Integer.valueOf(this.f411868z), Integer.valueOf(up6Var.f411868z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(up6Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(up6Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(up6Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(up6Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(up6Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(up6Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(up6Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(up6Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(up6Var.I)) && oy0.f.a(this.f411848J, up6Var.f411848J) && oy0.f.a(Long.valueOf(this.K), Long.valueOf(up6Var.K)) && oy0.f.a(this.L, up6Var.L) && oy0.f.a(this.M, up6Var.M);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411856n;
        LinkedList linkedList2 = this.f411851f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f411849d);
            aVar.e(3, this.f411850e);
            aVar.g(4, 8, linkedList2);
            aVar.h(5, this.f411852g);
            aVar.e(6, this.f411853h);
            bq6 bq6Var = this.f411854i;
            if (bq6Var != null) {
                aVar.i(7, bq6Var.computeSize());
                this.f411854i.writeFields(aVar);
            }
            aVar.e(8, this.f411855m);
            aVar.g(9, 8, linkedList);
            aVar.e(10, this.f411857o);
            aVar.e(11, this.f411858p);
            aVar.e(12, this.f411859q);
            aVar.e(13, this.f411860r);
            aVar.e(14, this.f411861s);
            aVar.e(15, this.f411862t);
            aVar.e(16, this.f411863u);
            aVar.e(17, this.f411864v);
            aVar.e(18, this.f411865w);
            aVar.e(19, this.f411866x);
            aVar.e(20, this.f411867y);
            aVar.e(21, this.f411868z);
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            aVar.e(24, this.C);
            aVar.e(25, this.D);
            aVar.e(26, this.E);
            aVar.e(27, this.F);
            aVar.e(28, this.G);
            aVar.e(29, this.H);
            aVar.e(30, this.I);
            nh5 nh5Var = this.f411848J;
            if (nh5Var != null) {
                aVar.i(31, nh5Var.computeSize());
                this.f411848J.writeFields(aVar);
            }
            aVar.h(32, this.K);
            nh5 nh5Var2 = this.L;
            if (nh5Var2 != null) {
                aVar.i(33, nh5Var2.computeSize());
                this.L.writeFields(aVar);
            }
            String str = this.M;
            if (str != null) {
                aVar.j(34, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f411849d) + gl5.a.e(3, this.f411850e) + gl5.a.g(4, 8, linkedList2) + gl5.a.h(5, this.f411852g) + gl5.a.e(6, this.f411853h);
            bq6 bq6Var2 = this.f411854i;
            if (bq6Var2 != null) {
                i17 += gl5.a.i(7, bq6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(8, this.f411855m) + gl5.a.g(9, 8, linkedList) + gl5.a.e(10, this.f411857o) + gl5.a.e(11, this.f411858p) + gl5.a.e(12, this.f411859q) + gl5.a.e(13, this.f411860r) + gl5.a.e(14, this.f411861s) + gl5.a.e(15, this.f411862t) + gl5.a.e(16, this.f411863u) + gl5.a.e(17, this.f411864v) + gl5.a.e(18, this.f411865w) + gl5.a.e(19, this.f411866x) + gl5.a.e(20, this.f411867y) + gl5.a.e(21, this.f411868z) + gl5.a.e(22, this.A) + gl5.a.e(23, this.B) + gl5.a.e(24, this.C) + gl5.a.e(25, this.D) + gl5.a.e(26, this.E) + gl5.a.e(27, this.F) + gl5.a.e(28, this.G) + gl5.a.e(29, this.H) + gl5.a.e(30, this.I);
            nh5 nh5Var3 = this.f411848J;
            if (nh5Var3 != null) {
                iE += gl5.a.i(31, nh5Var3.computeSize());
            }
            int iH = iE + gl5.a.h(32, this.K);
            nh5 nh5Var4 = this.L;
            if (nh5Var4 != null) {
                iH += gl5.a.i(33, nh5Var4.computeSize());
            }
            String str2 = this.M;
            return str2 != null ? iH + gl5.a.j(34, str2) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        up6 up6Var = (up6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    up6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                up6Var.f411849d = aVar3.g(iIntValue);
                return 0;
            case 3:
                up6Var.f411850e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ko6 ko6Var = new ko6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ko6Var.parseFrom(bArr3);
                    }
                    up6Var.f411851f.add(ko6Var);
                }
                return 0;
            case 5:
                up6Var.f411852g = aVar3.i(iIntValue);
                return 0;
            case 6:
                up6Var.f411853h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    bq6 bq6Var3 = new bq6();
                    if (bArr4 != null && bArr4.length > 0) {
                        bq6Var3.parseFrom(bArr4);
                    }
                    up6Var.f411854i = bq6Var3;
                }
                return 0;
            case 8:
                up6Var.f411855m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    dq6 dq6Var = new dq6();
                    if (bArr5 != null && bArr5.length > 0) {
                        dq6Var.parseFrom(bArr5);
                    }
                    up6Var.f411856n.add(dq6Var);
                }
                return 0;
            case 10:
                up6Var.f411857o = aVar3.g(iIntValue);
                return 0;
            case 11:
                up6Var.f411858p = aVar3.g(iIntValue);
                return 0;
            case 12:
                up6Var.f411859q = aVar3.g(iIntValue);
                return 0;
            case 13:
                up6Var.f411860r = aVar3.g(iIntValue);
                return 0;
            case 14:
                up6Var.f411861s = aVar3.g(iIntValue);
                return 0;
            case 15:
                up6Var.f411862t = aVar3.g(iIntValue);
                return 0;
            case 16:
                up6Var.f411863u = aVar3.g(iIntValue);
                return 0;
            case 17:
                up6Var.f411864v = aVar3.g(iIntValue);
                return 0;
            case 18:
                up6Var.f411865w = aVar3.g(iIntValue);
                return 0;
            case 19:
                up6Var.f411866x = aVar3.g(iIntValue);
                return 0;
            case 20:
                up6Var.f411867y = aVar3.g(iIntValue);
                return 0;
            case 21:
                up6Var.f411868z = aVar3.g(iIntValue);
                return 0;
            case 22:
                up6Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                up6Var.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                up6Var.C = aVar3.g(iIntValue);
                return 0;
            case 25:
                up6Var.D = aVar3.g(iIntValue);
                return 0;
            case 26:
                up6Var.E = aVar3.g(iIntValue);
                return 0;
            case 27:
                up6Var.F = aVar3.g(iIntValue);
                return 0;
            case 28:
                up6Var.G = aVar3.g(iIntValue);
                return 0;
            case 29:
                up6Var.H = aVar3.g(iIntValue);
                return 0;
            case 30:
                up6Var.I = aVar3.g(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var5 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var5.b(bArr6);
                    }
                    up6Var.f411848J = nh5Var5;
                }
                return 0;
            case 32:
                up6Var.K = aVar3.i(iIntValue);
                return 0;
            case 33:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var6 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var6.b(bArr7);
                    }
                    up6Var.L = nh5Var6;
                }
                return 0;
            case 34:
                up6Var.M = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
