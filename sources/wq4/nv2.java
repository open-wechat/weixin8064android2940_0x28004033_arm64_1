package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class nv2 extends yf5 {
    public qv2 A;
    public int B;
    public String C;
    public String D;
    public String E;
    public int F;
    public String G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f406041J;
    public String K;
    public kv2 L;

    /* renamed from: f, reason: collision with root package name */
    public int f406044f;

    /* renamed from: g, reason: collision with root package name */
    public int f406045g;

    /* renamed from: h, reason: collision with root package name */
    public long f406046h;

    /* renamed from: i, reason: collision with root package name */
    public String f406047i;

    /* renamed from: m, reason: collision with root package name */
    public long f406048m;

    /* renamed from: n, reason: collision with root package name */
    public String f406049n;

    /* renamed from: o, reason: collision with root package name */
    public int f406050o;

    /* renamed from: p, reason: collision with root package name */
    public String f406051p;

    /* renamed from: r, reason: collision with root package name */
    public int f406053r;

    /* renamed from: s, reason: collision with root package name */
    public int f406054s;

    /* renamed from: t, reason: collision with root package name */
    public int f406055t;

    /* renamed from: u, reason: collision with root package name */
    public int f406056u;

    /* renamed from: v, reason: collision with root package name */
    public String f406057v;

    /* renamed from: w, reason: collision with root package name */
    public String f406058w;

    /* renamed from: x, reason: collision with root package name */
    public int f406059x;

    /* renamed from: y, reason: collision with root package name */
    public long f406060y;

    /* renamed from: d, reason: collision with root package name */
    public int f406042d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f406043e = "ok";

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f406052q = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f406061z = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nv2)) {
            return false;
        }
        nv2 nv2Var = (nv2) fVar;
        return oy0.f.a(this.BaseResponse, nv2Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406042d), Integer.valueOf(nv2Var.f406042d)) && oy0.f.a(this.f406043e, nv2Var.f406043e) && oy0.f.a(Integer.valueOf(this.f406044f), Integer.valueOf(nv2Var.f406044f)) && oy0.f.a(Integer.valueOf(this.f406045g), Integer.valueOf(nv2Var.f406045g)) && oy0.f.a(Long.valueOf(this.f406046h), Long.valueOf(nv2Var.f406046h)) && oy0.f.a(this.f406047i, nv2Var.f406047i) && oy0.f.a(Long.valueOf(this.f406048m), Long.valueOf(nv2Var.f406048m)) && oy0.f.a(this.f406049n, nv2Var.f406049n) && oy0.f.a(Integer.valueOf(this.f406050o), Integer.valueOf(nv2Var.f406050o)) && oy0.f.a(this.f406051p, nv2Var.f406051p) && oy0.f.a(this.f406052q, nv2Var.f406052q) && oy0.f.a(Integer.valueOf(this.f406053r), Integer.valueOf(nv2Var.f406053r)) && oy0.f.a(Integer.valueOf(this.f406054s), Integer.valueOf(nv2Var.f406054s)) && oy0.f.a(Integer.valueOf(this.f406055t), Integer.valueOf(nv2Var.f406055t)) && oy0.f.a(Integer.valueOf(this.f406056u), Integer.valueOf(nv2Var.f406056u)) && oy0.f.a(this.f406057v, nv2Var.f406057v) && oy0.f.a(this.f406058w, nv2Var.f406058w) && oy0.f.a(Integer.valueOf(this.f406059x), Integer.valueOf(nv2Var.f406059x)) && oy0.f.a(Long.valueOf(this.f406060y), Long.valueOf(nv2Var.f406060y)) && oy0.f.a(this.f406061z, nv2Var.f406061z) && oy0.f.a(this.A, nv2Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(nv2Var.B)) && oy0.f.a(this.C, nv2Var.C) && oy0.f.a(this.D, nv2Var.D) && oy0.f.a(this.E, nv2Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(nv2Var.F)) && oy0.f.a(this.G, nv2Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(nv2Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(nv2Var.I)) && oy0.f.a(this.f406041J, nv2Var.f406041J) && oy0.f.a(this.K, nv2Var.K) && oy0.f.a(this.L, nv2Var.L);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406061z;
        LinkedList linkedList2 = this.f406052q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f406042d);
            String str = this.f406043e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f406044f);
            aVar.e(5, this.f406045g);
            aVar.h(6, this.f406046h);
            String str2 = this.f406047i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.h(8, this.f406048m);
            String str3 = this.f406049n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f406050o);
            String str4 = this.f406051p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            aVar.g(12, 8, linkedList2);
            aVar.e(13, this.f406053r);
            aVar.e(14, this.f406054s);
            aVar.e(15, this.f406055t);
            aVar.e(16, this.f406056u);
            String str5 = this.f406057v;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            String str6 = this.f406058w;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            aVar.e(19, this.f406059x);
            aVar.h(20, this.f406060y);
            aVar.g(21, 8, linkedList);
            qv2 qv2Var = this.A;
            if (qv2Var != null) {
                aVar.i(22, qv2Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.e(23, this.B);
            String str7 = this.C;
            if (str7 != null) {
                aVar.j(24, str7);
            }
            String str8 = this.D;
            if (str8 != null) {
                aVar.j(25, str8);
            }
            String str9 = this.E;
            if (str9 != null) {
                aVar.j(26, str9);
            }
            aVar.e(27, this.F);
            String str10 = this.G;
            if (str10 != null) {
                aVar.j(28, str10);
            }
            aVar.e(29, this.H);
            aVar.e(30, this.I);
            String str11 = this.f406041J;
            if (str11 != null) {
                aVar.j(31, str11);
            }
            String str12 = this.K;
            if (str12 != null) {
                aVar.j(32, str12);
            }
            kv2 kv2Var = this.L;
            if (kv2Var != null) {
                aVar.i(33, kv2Var.computeSize());
                this.L.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f406042d);
            String str13 = this.f406043e;
            if (str13 != null) {
                i17 += gl5.a.j(3, str13);
            }
            int iE = i17 + gl5.a.e(4, this.f406044f) + gl5.a.e(5, this.f406045g) + gl5.a.h(6, this.f406046h);
            String str14 = this.f406047i;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            int iH = iE + gl5.a.h(8, this.f406048m);
            String str15 = this.f406049n;
            if (str15 != null) {
                iH += gl5.a.j(9, str15);
            }
            int iE2 = iH + gl5.a.e(10, this.f406050o);
            String str16 = this.f406051p;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            int iG = iE2 + gl5.a.g(12, 8, linkedList2) + gl5.a.e(13, this.f406053r) + gl5.a.e(14, this.f406054s) + gl5.a.e(15, this.f406055t) + gl5.a.e(16, this.f406056u);
            String str17 = this.f406057v;
            if (str17 != null) {
                iG += gl5.a.j(17, str17);
            }
            String str18 = this.f406058w;
            if (str18 != null) {
                iG += gl5.a.j(18, str18);
            }
            int iE3 = iG + gl5.a.e(19, this.f406059x) + gl5.a.h(20, this.f406060y) + gl5.a.g(21, 8, linkedList);
            qv2 qv2Var2 = this.A;
            if (qv2Var2 != null) {
                iE3 += gl5.a.i(22, qv2Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(23, this.B);
            String str19 = this.C;
            if (str19 != null) {
                iE4 += gl5.a.j(24, str19);
            }
            String str20 = this.D;
            if (str20 != null) {
                iE4 += gl5.a.j(25, str20);
            }
            String str21 = this.E;
            if (str21 != null) {
                iE4 += gl5.a.j(26, str21);
            }
            int iE5 = iE4 + gl5.a.e(27, this.F);
            String str22 = this.G;
            if (str22 != null) {
                iE5 += gl5.a.j(28, str22);
            }
            int iE6 = iE5 + gl5.a.e(29, this.H) + gl5.a.e(30, this.I);
            String str23 = this.f406041J;
            if (str23 != null) {
                iE6 += gl5.a.j(31, str23);
            }
            String str24 = this.K;
            if (str24 != null) {
                iE6 += gl5.a.j(32, str24);
            }
            kv2 kv2Var2 = this.L;
            return kv2Var2 != null ? iE6 + gl5.a.i(33, kv2Var2.computeSize()) : iE6;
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
        nv2 nv2Var = (nv2) objArr[1];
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
                    nv2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                nv2Var.f406042d = aVar3.g(iIntValue);
                return 0;
            case 3:
                nv2Var.f406043e = aVar3.k(iIntValue);
                return 0;
            case 4:
                nv2Var.f406044f = aVar3.g(iIntValue);
                return 0;
            case 5:
                nv2Var.f406045g = aVar3.g(iIntValue);
                return 0;
            case 6:
                nv2Var.f406046h = aVar3.i(iIntValue);
                return 0;
            case 7:
                nv2Var.f406047i = aVar3.k(iIntValue);
                return 0;
            case 8:
                nv2Var.f406048m = aVar3.i(iIntValue);
                return 0;
            case 9:
                nv2Var.f406049n = aVar3.k(iIntValue);
                return 0;
            case 10:
                nv2Var.f406050o = aVar3.g(iIntValue);
                return 0;
            case 11:
                nv2Var.f406051p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    qv2 qv2Var3 = new qv2();
                    if (bArr3 != null && bArr3.length > 0) {
                        qv2Var3.parseFrom(bArr3);
                    }
                    nv2Var.f406052q.add(qv2Var3);
                }
                return 0;
            case 13:
                nv2Var.f406053r = aVar3.g(iIntValue);
                return 0;
            case 14:
                nv2Var.f406054s = aVar3.g(iIntValue);
                return 0;
            case 15:
                nv2Var.f406055t = aVar3.g(iIntValue);
                return 0;
            case 16:
                nv2Var.f406056u = aVar3.g(iIntValue);
                return 0;
            case 17:
                nv2Var.f406057v = aVar3.k(iIntValue);
                return 0;
            case 18:
                nv2Var.f406058w = aVar3.k(iIntValue);
                return 0;
            case 19:
                nv2Var.f406059x = aVar3.g(iIntValue);
                return 0;
            case 20:
                nv2Var.f406060y = aVar3.i(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    lv2 lv2Var = new lv2();
                    if (bArr4 != null && bArr4.length > 0) {
                        lv2Var.parseFrom(bArr4);
                    }
                    nv2Var.f406061z.add(lv2Var);
                }
                return 0;
            case 22:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    qv2 qv2Var4 = new qv2();
                    if (bArr5 != null && bArr5.length > 0) {
                        qv2Var4.parseFrom(bArr5);
                    }
                    nv2Var.A = qv2Var4;
                }
                return 0;
            case 23:
                nv2Var.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                nv2Var.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                nv2Var.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                nv2Var.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                nv2Var.F = aVar3.g(iIntValue);
                return 0;
            case 28:
                nv2Var.G = aVar3.k(iIntValue);
                return 0;
            case 29:
                nv2Var.H = aVar3.g(iIntValue);
                return 0;
            case 30:
                nv2Var.I = aVar3.g(iIntValue);
                return 0;
            case 31:
                nv2Var.f406041J = aVar3.k(iIntValue);
                return 0;
            case 32:
                nv2Var.K = aVar3.k(iIntValue);
                return 0;
            case 33:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    kv2 kv2Var3 = new kv2();
                    if (bArr6 != null && bArr6.length > 0) {
                        kv2Var3.parseFrom(bArr6);
                    }
                    nv2Var.L = kv2Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
