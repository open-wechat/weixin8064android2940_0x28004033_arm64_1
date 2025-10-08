package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wx5 extends df5 {
    public int A;
    public int B;
    public int D;
    public int E;
    public nh5 F;

    /* renamed from: d, reason: collision with root package name */
    public String f413810d;

    /* renamed from: e, reason: collision with root package name */
    public long f413811e;

    /* renamed from: f, reason: collision with root package name */
    public long f413812f;

    /* renamed from: g, reason: collision with root package name */
    public int f413813g;

    /* renamed from: h, reason: collision with root package name */
    public long f413814h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f413815i;

    /* renamed from: m, reason: collision with root package name */
    public int f413816m;

    /* renamed from: n, reason: collision with root package name */
    public int f413817n;

    /* renamed from: p, reason: collision with root package name */
    public int f413819p;

    /* renamed from: q, reason: collision with root package name */
    public int f413820q;

    /* renamed from: r, reason: collision with root package name */
    public long f413821r;

    /* renamed from: s, reason: collision with root package name */
    public long f413822s;

    /* renamed from: t, reason: collision with root package name */
    public long f413823t;

    /* renamed from: u, reason: collision with root package name */
    public int f413824u;

    /* renamed from: v, reason: collision with root package name */
    public long f413825v;

    /* renamed from: w, reason: collision with root package name */
    public nh5 f413826w;

    /* renamed from: x, reason: collision with root package name */
    public int f413827x;

    /* renamed from: z, reason: collision with root package name */
    public long f413829z;

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f413818o = new LinkedList();

    /* renamed from: y, reason: collision with root package name */
    public LinkedList f413828y = new LinkedList();
    public LinkedList C = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wx5)) {
            return false;
        }
        wx5 wx5Var = (wx5) fVar;
        return oy0.f.a(this.BaseRequest, wx5Var.BaseRequest) && oy0.f.a(this.f413810d, wx5Var.f413810d) && oy0.f.a(Long.valueOf(this.f413811e), Long.valueOf(wx5Var.f413811e)) && oy0.f.a(Long.valueOf(this.f413812f), Long.valueOf(wx5Var.f413812f)) && oy0.f.a(Integer.valueOf(this.f413813g), Integer.valueOf(wx5Var.f413813g)) && oy0.f.a(Long.valueOf(this.f413814h), Long.valueOf(wx5Var.f413814h)) && oy0.f.a(this.f413815i, wx5Var.f413815i) && oy0.f.a(Integer.valueOf(this.f413816m), Integer.valueOf(wx5Var.f413816m)) && oy0.f.a(Integer.valueOf(this.f413817n), Integer.valueOf(wx5Var.f413817n)) && oy0.f.a(this.f413818o, wx5Var.f413818o) && oy0.f.a(Integer.valueOf(this.f413819p), Integer.valueOf(wx5Var.f413819p)) && oy0.f.a(Integer.valueOf(this.f413820q), Integer.valueOf(wx5Var.f413820q)) && oy0.f.a(Long.valueOf(this.f413821r), Long.valueOf(wx5Var.f413821r)) && oy0.f.a(Long.valueOf(this.f413822s), Long.valueOf(wx5Var.f413822s)) && oy0.f.a(Long.valueOf(this.f413823t), Long.valueOf(wx5Var.f413823t)) && oy0.f.a(Integer.valueOf(this.f413824u), Integer.valueOf(wx5Var.f413824u)) && oy0.f.a(Long.valueOf(this.f413825v), Long.valueOf(wx5Var.f413825v)) && oy0.f.a(this.f413826w, wx5Var.f413826w) && oy0.f.a(Integer.valueOf(this.f413827x), Integer.valueOf(wx5Var.f413827x)) && oy0.f.a(this.f413828y, wx5Var.f413828y) && oy0.f.a(Long.valueOf(this.f413829z), Long.valueOf(wx5Var.f413829z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(wx5Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(wx5Var.B)) && oy0.f.a(this.C, wx5Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(wx5Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(wx5Var.E)) && oy0.f.a(this.F, wx5Var.F);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f413810d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f413811e);
            aVar.h(4, this.f413812f);
            aVar.e(5, this.f413813g);
            aVar.h(6, this.f413814h);
            nh5 nh5Var = this.f413815i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f413815i.writeFields(aVar);
            }
            aVar.e(8, this.f413816m);
            aVar.e(11, this.f413817n);
            aVar.k(12, 3, this.f413818o);
            aVar.e(13, this.f413819p);
            aVar.e(14, this.f413820q);
            aVar.h(15, this.f413821r);
            aVar.h(16, this.f413822s);
            aVar.h(17, this.f413823t);
            aVar.e(18, this.f413824u);
            aVar.h(19, this.f413825v);
            nh5 nh5Var2 = this.f413826w;
            if (nh5Var2 != null) {
                aVar.i(20, nh5Var2.computeSize());
                this.f413826w.writeFields(aVar);
            }
            aVar.e(21, this.f413827x);
            aVar.k(22, 3, this.f413828y);
            aVar.h(23, this.f413829z);
            aVar.e(24, this.A);
            aVar.e(25, this.B);
            aVar.g(26, 8, this.C);
            aVar.e(27, this.D);
            aVar.e(28, this.E);
            nh5 nh5Var3 = this.F;
            if (nh5Var3 == null) {
                return 0;
            }
            aVar.i(29, nh5Var3.computeSize());
            this.F.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f413810d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iH = i17 + gl5.a.h(3, this.f413811e) + gl5.a.h(4, this.f413812f) + gl5.a.e(5, this.f413813g) + gl5.a.h(6, this.f413814h);
            nh5 nh5Var4 = this.f413815i;
            if (nh5Var4 != null) {
                iH += gl5.a.i(7, nh5Var4.computeSize());
            }
            int iE = iH + gl5.a.e(8, this.f413816m) + gl5.a.e(11, this.f413817n) + gl5.a.k(12, 3, this.f413818o) + gl5.a.e(13, this.f413819p) + gl5.a.e(14, this.f413820q) + gl5.a.h(15, this.f413821r) + gl5.a.h(16, this.f413822s) + gl5.a.h(17, this.f413823t) + gl5.a.e(18, this.f413824u) + gl5.a.h(19, this.f413825v);
            nh5 nh5Var5 = this.f413826w;
            if (nh5Var5 != null) {
                iE += gl5.a.i(20, nh5Var5.computeSize());
            }
            int iE2 = iE + gl5.a.e(21, this.f413827x) + gl5.a.k(22, 3, this.f413828y) + gl5.a.h(23, this.f413829z) + gl5.a.e(24, this.A) + gl5.a.e(25, this.B) + gl5.a.g(26, 8, this.C) + gl5.a.e(27, this.D) + gl5.a.e(28, this.E);
            nh5 nh5Var6 = this.F;
            return nh5Var6 != null ? iE2 + gl5.a.i(29, nh5Var6.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f413818o.clear();
            this.f413828y.clear();
            this.C.clear();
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
        wx5 wx5Var = (wx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    wx5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wx5Var.f413810d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wx5Var.f413811e = aVar3.i(iIntValue);
                return 0;
            case 4:
                wx5Var.f413812f = aVar3.i(iIntValue);
                return 0;
            case 5:
                wx5Var.f413813g = aVar3.g(iIntValue);
                return 0;
            case 6:
                wx5Var.f413814h = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var7 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var7.b(bArr3);
                    }
                    wx5Var.f413815i = nh5Var7;
                }
                return 0;
            case 8:
                wx5Var.f413816m = aVar3.g(iIntValue);
                return 0;
            case 9:
            case 10:
            default:
                return -1;
            case 11:
                wx5Var.f413817n = aVar3.g(iIntValue);
                return 0;
            case 12:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Long.valueOf(aVar4.g()));
                }
                wx5Var.f413818o = linkedList;
                return 0;
            case 13:
                wx5Var.f413819p = aVar3.g(iIntValue);
                return 0;
            case 14:
                wx5Var.f413820q = aVar3.g(iIntValue);
                return 0;
            case 15:
                wx5Var.f413821r = aVar3.i(iIntValue);
                return 0;
            case 16:
                wx5Var.f413822s = aVar3.i(iIntValue);
                return 0;
            case 17:
                wx5Var.f413823t = aVar3.i(iIntValue);
                return 0;
            case 18:
                wx5Var.f413824u = aVar3.g(iIntValue);
                return 0;
            case 19:
                wx5Var.f413825v = aVar3.i(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var8 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var8.b(bArr5);
                    }
                    wx5Var.f413826w = nh5Var8;
                }
                return 0;
            case 21:
                wx5Var.f413827x = aVar3.g(iIntValue);
                return 0;
            case 22:
                byte[] bArr6 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr6, 0, bArr6.length);
                LinkedList linkedList2 = new LinkedList();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList2.add(Long.valueOf(aVar5.g()));
                }
                wx5Var.f413828y = linkedList2;
                return 0;
            case 23:
                wx5Var.f413829z = aVar3.i(iIntValue);
                return 0;
            case 24:
                wx5Var.A = aVar3.g(iIntValue);
                return 0;
            case 25:
                wx5Var.B = aVar3.g(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr7 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var = new oh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oh5Var.b(bArr7);
                    }
                    wx5Var.C.add(oh5Var);
                }
                return 0;
            case 27:
                wx5Var.D = aVar3.g(iIntValue);
                return 0;
            case 28:
                wx5Var.E = aVar3.g(iIntValue);
                return 0;
            case 29:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr8 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var9 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var9.b(bArr8);
                    }
                    wx5Var.F = nh5Var9;
                }
                return 0;
        }
    }
}
