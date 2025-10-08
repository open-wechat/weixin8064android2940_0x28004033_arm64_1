package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class xv5 extends com.tencent.mm.protobuf.f {
    public String A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public String G;
    public long I;
    public int L;
    public int M;
    public int N;

    /* renamed from: d */
    public String f414667d;

    /* renamed from: w */
    public int f414683w;

    /* renamed from: x */
    public int f414684x;

    /* renamed from: y */
    public String f414685y;

    /* renamed from: e */
    public int f414668e = -1;

    /* renamed from: f */
    public int f414669f = -1;

    /* renamed from: g */
    public int f414670g = -1;

    /* renamed from: h */
    public int f414671h = 0;

    /* renamed from: i */
    public int f414672i = -1;

    /* renamed from: m */
    public int f414673m = -1;

    /* renamed from: n */
    public int f414674n = 0;

    /* renamed from: o */
    public int f414675o = 0;

    /* renamed from: p */
    public boolean f414676p = false;

    /* renamed from: q */
    public long f414677q = -1;

    /* renamed from: r */
    public long f414678r = -1;

    /* renamed from: s */
    public final LinkedList f414679s = new LinkedList();

    /* renamed from: t */
    public long f414680t = 0;

    /* renamed from: u */
    public double f414681u = 0.0d;

    /* renamed from: v */
    public double f414682v = 0.0d;

    /* renamed from: z */
    public boolean f414686z = false;
    public int H = 1;

    /* renamed from: J */
    public int f414666J = 0;
    public int K = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xv5)) {
            return false;
        }
        xv5 xv5Var = (xv5) fVar;
        return oy0.f.a(this.f414667d, xv5Var.f414667d) && oy0.f.a(Integer.valueOf(this.f414668e), Integer.valueOf(xv5Var.f414668e)) && oy0.f.a(Integer.valueOf(this.f414669f), Integer.valueOf(xv5Var.f414669f)) && oy0.f.a(Integer.valueOf(this.f414670g), Integer.valueOf(xv5Var.f414670g)) && oy0.f.a(Integer.valueOf(this.f414671h), Integer.valueOf(xv5Var.f414671h)) && oy0.f.a(Integer.valueOf(this.f414672i), Integer.valueOf(xv5Var.f414672i)) && oy0.f.a(Integer.valueOf(this.f414673m), Integer.valueOf(xv5Var.f414673m)) && oy0.f.a(Integer.valueOf(this.f414674n), Integer.valueOf(xv5Var.f414674n)) && oy0.f.a(Integer.valueOf(this.f414675o), Integer.valueOf(xv5Var.f414675o)) && oy0.f.a(Boolean.valueOf(this.f414676p), Boolean.valueOf(xv5Var.f414676p)) && oy0.f.a(Long.valueOf(this.f414677q), Long.valueOf(xv5Var.f414677q)) && oy0.f.a(Long.valueOf(this.f414678r), Long.valueOf(xv5Var.f414678r)) && oy0.f.a(this.f414679s, xv5Var.f414679s) && oy0.f.a(Long.valueOf(this.f414680t), Long.valueOf(xv5Var.f414680t)) && oy0.f.a(Double.valueOf(this.f414681u), Double.valueOf(xv5Var.f414681u)) && oy0.f.a(Double.valueOf(this.f414682v), Double.valueOf(xv5Var.f414682v)) && oy0.f.a(Integer.valueOf(this.f414683w), Integer.valueOf(xv5Var.f414683w)) && oy0.f.a(Integer.valueOf(this.f414684x), Integer.valueOf(xv5Var.f414684x)) && oy0.f.a(this.f414685y, xv5Var.f414685y) && oy0.f.a(Boolean.valueOf(this.f414686z), Boolean.valueOf(xv5Var.f414686z)) && oy0.f.a(this.A, xv5Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(xv5Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(xv5Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(xv5Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(xv5Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(xv5Var.F)) && oy0.f.a(this.G, xv5Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(xv5Var.H)) && oy0.f.a(Long.valueOf(this.I), Long.valueOf(xv5Var.I)) && oy0.f.a(Integer.valueOf(this.f414666J), Integer.valueOf(xv5Var.f414666J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(xv5Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(xv5Var.L)) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(xv5Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(xv5Var.N));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414679s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414667d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414668e);
            aVar.e(3, this.f414669f);
            aVar.e(4, this.f414670g);
            aVar.e(5, this.f414671h);
            aVar.e(6, this.f414672i);
            aVar.e(7, this.f414673m);
            aVar.e(8, this.f414674n);
            aVar.e(9, this.f414675o);
            aVar.a(10, this.f414676p);
            aVar.h(11, this.f414677q);
            aVar.h(12, this.f414678r);
            aVar.g(13, 8, linkedList);
            aVar.h(14, this.f414680t);
            aVar.c(15, this.f414681u);
            aVar.c(16, this.f414682v);
            aVar.e(17, this.f414683w);
            aVar.e(18, this.f414684x);
            String str2 = this.f414685y;
            if (str2 != null) {
                aVar.j(19, str2);
            }
            aVar.a(20, this.f414686z);
            String str3 = this.A;
            if (str3 != null) {
                aVar.j(21, str3);
            }
            aVar.e(22, this.B);
            aVar.e(23, this.C);
            aVar.e(24, this.D);
            aVar.e(25, this.E);
            aVar.e(26, this.F);
            String str4 = this.G;
            if (str4 != null) {
                aVar.j(27, str4);
            }
            aVar.e(28, this.H);
            aVar.h(29, this.I);
            aVar.e(30, this.f414666J);
            aVar.e(31, this.K);
            aVar.e(32, this.L);
            aVar.e(33, this.M);
            aVar.e(34, this.N);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f414667d;
            int iJ = (str5 != null ? gl5.a.j(1, str5) + 0 : 0) + gl5.a.e(2, this.f414668e) + gl5.a.e(3, this.f414669f) + gl5.a.e(4, this.f414670g) + gl5.a.e(5, this.f414671h) + gl5.a.e(6, this.f414672i) + gl5.a.e(7, this.f414673m) + gl5.a.e(8, this.f414674n) + gl5.a.e(9, this.f414675o) + gl5.a.a(10, this.f414676p) + gl5.a.h(11, this.f414677q) + gl5.a.h(12, this.f414678r) + gl5.a.g(13, 8, linkedList) + gl5.a.h(14, this.f414680t) + gl5.a.c(15, this.f414681u) + gl5.a.c(16, this.f414682v) + gl5.a.e(17, this.f414683w) + gl5.a.e(18, this.f414684x);
            String str6 = this.f414685y;
            if (str6 != null) {
                iJ += gl5.a.j(19, str6);
            }
            int iA = iJ + gl5.a.a(20, this.f414686z);
            String str7 = this.A;
            if (str7 != null) {
                iA += gl5.a.j(21, str7);
            }
            int iE = iA + gl5.a.e(22, this.B) + gl5.a.e(23, this.C) + gl5.a.e(24, this.D) + gl5.a.e(25, this.E) + gl5.a.e(26, this.F);
            String str8 = this.G;
            if (str8 != null) {
                iE += gl5.a.j(27, str8);
            }
            return iE + gl5.a.e(28, this.H) + gl5.a.h(29, this.I) + gl5.a.e(30, this.f414666J) + gl5.a.e(31, this.K) + gl5.a.e(32, this.L) + gl5.a.e(33, this.M) + gl5.a.e(34, this.N);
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
        xv5 xv5Var = (xv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xv5Var.f414667d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xv5Var.f414668e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xv5Var.f414669f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xv5Var.f414670g = aVar3.g(iIntValue);
                return 0;
            case 5:
                xv5Var.f414671h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xv5Var.f414672i = aVar3.g(iIntValue);
                return 0;
            case 7:
                xv5Var.f414673m = aVar3.g(iIntValue);
                return 0;
            case 8:
                xv5Var.f414674n = aVar3.g(iIntValue);
                return 0;
            case 9:
                xv5Var.f414675o = aVar3.g(iIntValue);
                return 0;
            case 10:
                xv5Var.f414676p = aVar3.c(iIntValue);
                return 0;
            case 11:
                xv5Var.f414677q = aVar3.i(iIntValue);
                return 0;
            case 12:
                xv5Var.f414678r = aVar3.i(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    vm0 vm0Var = new vm0();
                    if (bArr2 != null && bArr2.length > 0) {
                        vm0Var.parseFrom(bArr2);
                    }
                    xv5Var.f414679s.add(vm0Var);
                }
                return 0;
            case 14:
                xv5Var.f414680t = aVar3.i(iIntValue);
                return 0;
            case 15:
                xv5Var.f414681u = aVar3.e(iIntValue);
                return 0;
            case 16:
                xv5Var.f414682v = aVar3.e(iIntValue);
                return 0;
            case 17:
                xv5Var.f414683w = aVar3.g(iIntValue);
                return 0;
            case 18:
                xv5Var.f414684x = aVar3.g(iIntValue);
                return 0;
            case 19:
                xv5Var.f414685y = aVar3.k(iIntValue);
                return 0;
            case 20:
                xv5Var.f414686z = aVar3.c(iIntValue);
                return 0;
            case 21:
                xv5Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                xv5Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                xv5Var.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                xv5Var.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                xv5Var.E = aVar3.g(iIntValue);
                return 0;
            case 26:
                xv5Var.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                xv5Var.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                xv5Var.H = aVar3.g(iIntValue);
                return 0;
            case 29:
                xv5Var.I = aVar3.i(iIntValue);
                return 0;
            case 30:
                xv5Var.f414666J = aVar3.g(iIntValue);
                return 0;
            case 31:
                xv5Var.K = aVar3.g(iIntValue);
                return 0;
            case 32:
                xv5Var.L = aVar3.g(iIntValue);
                return 0;
            case 33:
                xv5Var.M = aVar3.g(iIntValue);
                return 0;
            case 34:
                xv5Var.N = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
