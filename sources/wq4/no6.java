package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class no6 extends yf5 {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public nh5 G;
    public long H;
    public nh5 I;

    /* renamed from: d, reason: collision with root package name */
    public int f405882d;

    /* renamed from: f, reason: collision with root package name */
    public int f405884f;

    /* renamed from: g, reason: collision with root package name */
    public long f405885g;

    /* renamed from: h, reason: collision with root package name */
    public int f405886h;

    /* renamed from: i, reason: collision with root package name */
    public bq6 f405887i;

    /* renamed from: m, reason: collision with root package name */
    public int f405888m;

    /* renamed from: o, reason: collision with root package name */
    public int f405890o;

    /* renamed from: p, reason: collision with root package name */
    public int f405891p;

    /* renamed from: q, reason: collision with root package name */
    public int f405892q;

    /* renamed from: r, reason: collision with root package name */
    public int f405893r;

    /* renamed from: s, reason: collision with root package name */
    public int f405894s;

    /* renamed from: t, reason: collision with root package name */
    public int f405895t;

    /* renamed from: u, reason: collision with root package name */
    public int f405896u;

    /* renamed from: v, reason: collision with root package name */
    public int f405897v;

    /* renamed from: w, reason: collision with root package name */
    public int f405898w;

    /* renamed from: x, reason: collision with root package name */
    public int f405899x;

    /* renamed from: y, reason: collision with root package name */
    public int f405900y;

    /* renamed from: z, reason: collision with root package name */
    public int f405901z;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f405883e = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f405889n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof no6)) {
            return false;
        }
        no6 no6Var = (no6) fVar;
        return oy0.f.a(this.BaseResponse, no6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405882d), Integer.valueOf(no6Var.f405882d)) && oy0.f.a(this.f405883e, no6Var.f405883e) && oy0.f.a(Integer.valueOf(this.f405884f), Integer.valueOf(no6Var.f405884f)) && oy0.f.a(Long.valueOf(this.f405885g), Long.valueOf(no6Var.f405885g)) && oy0.f.a(Integer.valueOf(this.f405886h), Integer.valueOf(no6Var.f405886h)) && oy0.f.a(this.f405887i, no6Var.f405887i) && oy0.f.a(Integer.valueOf(this.f405888m), Integer.valueOf(no6Var.f405888m)) && oy0.f.a(this.f405889n, no6Var.f405889n) && oy0.f.a(Integer.valueOf(this.f405890o), Integer.valueOf(no6Var.f405890o)) && oy0.f.a(Integer.valueOf(this.f405891p), Integer.valueOf(no6Var.f405891p)) && oy0.f.a(Integer.valueOf(this.f405892q), Integer.valueOf(no6Var.f405892q)) && oy0.f.a(Integer.valueOf(this.f405893r), Integer.valueOf(no6Var.f405893r)) && oy0.f.a(Integer.valueOf(this.f405894s), Integer.valueOf(no6Var.f405894s)) && oy0.f.a(Integer.valueOf(this.f405895t), Integer.valueOf(no6Var.f405895t)) && oy0.f.a(Integer.valueOf(this.f405896u), Integer.valueOf(no6Var.f405896u)) && oy0.f.a(Integer.valueOf(this.f405897v), Integer.valueOf(no6Var.f405897v)) && oy0.f.a(Integer.valueOf(this.f405898w), Integer.valueOf(no6Var.f405898w)) && oy0.f.a(Integer.valueOf(this.f405899x), Integer.valueOf(no6Var.f405899x)) && oy0.f.a(Integer.valueOf(this.f405900y), Integer.valueOf(no6Var.f405900y)) && oy0.f.a(Integer.valueOf(this.f405901z), Integer.valueOf(no6Var.f405901z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(no6Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(no6Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(no6Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(no6Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(no6Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(no6Var.F)) && oy0.f.a(this.G, no6Var.G) && oy0.f.a(Long.valueOf(this.H), Long.valueOf(no6Var.H)) && oy0.f.a(this.I, no6Var.I);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405889n;
        LinkedList linkedList2 = this.f405883e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f405882d);
            aVar.g(3, 8, linkedList2);
            aVar.e(4, this.f405884f);
            aVar.h(5, this.f405885g);
            aVar.e(6, this.f405886h);
            bq6 bq6Var = this.f405887i;
            if (bq6Var != null) {
                aVar.i(7, bq6Var.computeSize());
                this.f405887i.writeFields(aVar);
            }
            aVar.e(8, this.f405888m);
            aVar.g(9, 8, linkedList);
            aVar.e(10, this.f405890o);
            aVar.e(11, this.f405891p);
            aVar.e(12, this.f405892q);
            aVar.e(13, this.f405893r);
            aVar.e(14, this.f405894s);
            aVar.e(15, this.f405895t);
            aVar.e(16, this.f405896u);
            aVar.e(17, this.f405897v);
            aVar.e(18, this.f405898w);
            aVar.e(19, this.f405899x);
            aVar.e(20, this.f405900y);
            aVar.e(21, this.f405901z);
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            aVar.e(24, this.C);
            aVar.e(25, this.D);
            aVar.e(26, this.E);
            aVar.e(27, this.F);
            nh5 nh5Var = this.G;
            if (nh5Var != null) {
                aVar.i(28, nh5Var.computeSize());
                this.G.writeFields(aVar);
            }
            aVar.h(29, this.H);
            nh5 nh5Var2 = this.I;
            if (nh5Var2 != null) {
                aVar.i(30, nh5Var2.computeSize());
                this.I.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f405882d) + gl5.a.g(3, 8, linkedList2) + gl5.a.e(4, this.f405884f) + gl5.a.h(5, this.f405885g) + gl5.a.e(6, this.f405886h);
            bq6 bq6Var2 = this.f405887i;
            if (bq6Var2 != null) {
                i17 += gl5.a.i(7, bq6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(8, this.f405888m) + gl5.a.g(9, 8, linkedList) + gl5.a.e(10, this.f405890o) + gl5.a.e(11, this.f405891p) + gl5.a.e(12, this.f405892q) + gl5.a.e(13, this.f405893r) + gl5.a.e(14, this.f405894s) + gl5.a.e(15, this.f405895t) + gl5.a.e(16, this.f405896u) + gl5.a.e(17, this.f405897v) + gl5.a.e(18, this.f405898w) + gl5.a.e(19, this.f405899x) + gl5.a.e(20, this.f405900y) + gl5.a.e(21, this.f405901z) + gl5.a.e(22, this.A) + gl5.a.e(23, this.B) + gl5.a.e(24, this.C) + gl5.a.e(25, this.D) + gl5.a.e(26, this.E) + gl5.a.e(27, this.F);
            nh5 nh5Var3 = this.G;
            if (nh5Var3 != null) {
                iE += gl5.a.i(28, nh5Var3.computeSize());
            }
            int iH = iE + gl5.a.h(29, this.H);
            nh5 nh5Var4 = this.I;
            return nh5Var4 != null ? iH + gl5.a.i(30, nh5Var4.computeSize()) : iH;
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
        no6 no6Var = (no6) objArr[1];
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
                    no6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                no6Var.f405882d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ko6 ko6Var = new ko6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ko6Var.parseFrom(bArr3);
                    }
                    no6Var.f405883e.add(ko6Var);
                }
                return 0;
            case 4:
                no6Var.f405884f = aVar3.g(iIntValue);
                return 0;
            case 5:
                no6Var.f405885g = aVar3.i(iIntValue);
                return 0;
            case 6:
                no6Var.f405886h = aVar3.g(iIntValue);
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
                    no6Var.f405887i = bq6Var3;
                }
                return 0;
            case 8:
                no6Var.f405888m = aVar3.g(iIntValue);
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
                    no6Var.f405889n.add(dq6Var);
                }
                return 0;
            case 10:
                no6Var.f405890o = aVar3.g(iIntValue);
                return 0;
            case 11:
                no6Var.f405891p = aVar3.g(iIntValue);
                return 0;
            case 12:
                no6Var.f405892q = aVar3.g(iIntValue);
                return 0;
            case 13:
                no6Var.f405893r = aVar3.g(iIntValue);
                return 0;
            case 14:
                no6Var.f405894s = aVar3.g(iIntValue);
                return 0;
            case 15:
                no6Var.f405895t = aVar3.g(iIntValue);
                return 0;
            case 16:
                no6Var.f405896u = aVar3.g(iIntValue);
                return 0;
            case 17:
                no6Var.f405897v = aVar3.g(iIntValue);
                return 0;
            case 18:
                no6Var.f405898w = aVar3.g(iIntValue);
                return 0;
            case 19:
                no6Var.f405899x = aVar3.g(iIntValue);
                return 0;
            case 20:
                no6Var.f405900y = aVar3.g(iIntValue);
                return 0;
            case 21:
                no6Var.f405901z = aVar3.g(iIntValue);
                return 0;
            case 22:
                no6Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                no6Var.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                no6Var.C = aVar3.g(iIntValue);
                return 0;
            case 25:
                no6Var.D = aVar3.g(iIntValue);
                return 0;
            case 26:
                no6Var.E = aVar3.g(iIntValue);
                return 0;
            case 27:
                no6Var.F = aVar3.g(iIntValue);
                return 0;
            case 28:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var5 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var5.b(bArr6);
                    }
                    no6Var.G = nh5Var5;
                }
                return 0;
            case 29:
                no6Var.H = aVar3.i(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var6 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var6.b(bArr7);
                    }
                    no6Var.I = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
