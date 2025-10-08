package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qv3 extends com.tencent.mm.protobuf.f {
    public String A;

    /* renamed from: d, reason: collision with root package name */
    public String f408526d;

    /* renamed from: e, reason: collision with root package name */
    public String f408527e;

    /* renamed from: f, reason: collision with root package name */
    public float f408528f;

    /* renamed from: g, reason: collision with root package name */
    public int f408529g;

    /* renamed from: i, reason: collision with root package name */
    public int f408531i;

    /* renamed from: n, reason: collision with root package name */
    public float f408533n;

    /* renamed from: o, reason: collision with root package name */
    public String f408534o;

    /* renamed from: p, reason: collision with root package name */
    public int f408535p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f408536q;

    /* renamed from: r, reason: collision with root package name */
    public String f408537r;

    /* renamed from: s, reason: collision with root package name */
    public nh5 f408538s;

    /* renamed from: t, reason: collision with root package name */
    public int f408539t;

    /* renamed from: u, reason: collision with root package name */
    public int f408540u;

    /* renamed from: v, reason: collision with root package name */
    public float f408541v;

    /* renamed from: w, reason: collision with root package name */
    public String f408542w;

    /* renamed from: x, reason: collision with root package name */
    public String f408543x;

    /* renamed from: y, reason: collision with root package name */
    public double f408544y;

    /* renamed from: z, reason: collision with root package name */
    public double f408545z;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f408530h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f408532m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qv3)) {
            return false;
        }
        qv3 qv3Var = (qv3) fVar;
        return oy0.f.a(this.f408526d, qv3Var.f408526d) && oy0.f.a(this.f408527e, qv3Var.f408527e) && oy0.f.a(Float.valueOf(this.f408528f), Float.valueOf(qv3Var.f408528f)) && oy0.f.a(Integer.valueOf(this.f408529g), Integer.valueOf(qv3Var.f408529g)) && oy0.f.a(this.f408530h, qv3Var.f408530h) && oy0.f.a(Integer.valueOf(this.f408531i), Integer.valueOf(qv3Var.f408531i)) && oy0.f.a(this.f408532m, qv3Var.f408532m) && oy0.f.a(Float.valueOf(this.f408533n), Float.valueOf(qv3Var.f408533n)) && oy0.f.a(this.f408534o, qv3Var.f408534o) && oy0.f.a(Integer.valueOf(this.f408535p), Integer.valueOf(qv3Var.f408535p)) && oy0.f.a(this.f408536q, qv3Var.f408536q) && oy0.f.a(this.f408537r, qv3Var.f408537r) && oy0.f.a(this.f408538s, qv3Var.f408538s) && oy0.f.a(Integer.valueOf(this.f408539t), Integer.valueOf(qv3Var.f408539t)) && oy0.f.a(Integer.valueOf(this.f408540u), Integer.valueOf(qv3Var.f408540u)) && oy0.f.a(Float.valueOf(this.f408541v), Float.valueOf(qv3Var.f408541v)) && oy0.f.a(this.f408542w, qv3Var.f408542w) && oy0.f.a(this.f408543x, qv3Var.f408543x) && oy0.f.a(Double.valueOf(this.f408544y), Double.valueOf(qv3Var.f408544y)) && oy0.f.a(Double.valueOf(this.f408545z), Double.valueOf(qv3Var.f408545z)) && oy0.f.a(this.A, qv3Var.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408526d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408527e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.d(3, this.f408528f);
            aVar.e(4, this.f408529g);
            aVar.k(5, 2, this.f408530h);
            aVar.e(6, this.f408531i);
            aVar.g(7, 8, this.f408532m);
            aVar.d(8, this.f408533n);
            String str3 = this.f408534o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f408535p);
            nh5 nh5Var = this.f408536q;
            if (nh5Var != null) {
                aVar.i(11, nh5Var.computeSize());
                this.f408536q.writeFields(aVar);
            }
            String str4 = this.f408537r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            nh5 nh5Var2 = this.f408538s;
            if (nh5Var2 != null) {
                aVar.i(13, nh5Var2.computeSize());
                this.f408538s.writeFields(aVar);
            }
            aVar.e(14, this.f408539t);
            aVar.e(15, this.f408540u);
            aVar.d(16, this.f408541v);
            String str5 = this.f408542w;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            String str6 = this.f408543x;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            aVar.c(19, this.f408544y);
            aVar.c(20, this.f408545z);
            String str7 = this.A;
            if (str7 == null) {
                return 0;
            }
            aVar.j(21, str7);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f408526d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f408527e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iD = iJ + gl5.a.d(3, this.f408528f) + gl5.a.e(4, this.f408529g) + gl5.a.k(5, 2, this.f408530h) + gl5.a.e(6, this.f408531i) + gl5.a.g(7, 8, this.f408532m) + gl5.a.d(8, this.f408533n);
            String str10 = this.f408534o;
            if (str10 != null) {
                iD += gl5.a.j(9, str10);
            }
            int iE = iD + gl5.a.e(10, this.f408535p);
            nh5 nh5Var3 = this.f408536q;
            if (nh5Var3 != null) {
                iE += gl5.a.i(11, nh5Var3.computeSize());
            }
            String str11 = this.f408537r;
            if (str11 != null) {
                iE += gl5.a.j(12, str11);
            }
            nh5 nh5Var4 = this.f408538s;
            if (nh5Var4 != null) {
                iE += gl5.a.i(13, nh5Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(14, this.f408539t) + gl5.a.e(15, this.f408540u) + gl5.a.d(16, this.f408541v);
            String str12 = this.f408542w;
            if (str12 != null) {
                iE2 += gl5.a.j(17, str12);
            }
            String str13 = this.f408543x;
            if (str13 != null) {
                iE2 += gl5.a.j(18, str13);
            }
            int iC = iE2 + gl5.a.c(19, this.f408544y) + gl5.a.c(20, this.f408545z);
            String str14 = this.A;
            return str14 != null ? iC + gl5.a.j(21, str14) : iC;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408530h.clear();
            this.f408532m.clear();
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
        qv3 qv3Var = (qv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qv3Var.f408526d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qv3Var.f408527e = aVar3.k(iIntValue);
                return 0;
            case 3:
                qv3Var.f408528f = aVar3.f(iIntValue);
                return 0;
            case 4:
                qv3Var.f408529g = aVar3.g(iIntValue);
                return 0;
            case 5:
                byte[] bArr2 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr2, 0, bArr2.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Integer.valueOf(aVar4.f()));
                }
                qv3Var.f408530h = linkedList;
                return 0;
            case 6:
                qv3Var.f408531i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr3 = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    qv3Var.f408532m.add(oh5Var);
                }
                return 0;
            case 8:
                qv3Var.f408533n = aVar3.f(iIntValue);
                return 0;
            case 9:
                qv3Var.f408534o = aVar3.k(iIntValue);
                return 0;
            case 10:
                qv3Var.f408535p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr4 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var5 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var5.b(bArr4);
                    }
                    qv3Var.f408536q = nh5Var5;
                }
                return 0;
            case 12:
                qv3Var.f408537r = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr5 = (byte[]) linkedListJ3.get(i19);
                    nh5 nh5Var6 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var6.b(bArr5);
                    }
                    qv3Var.f408538s = nh5Var6;
                }
                return 0;
            case 14:
                qv3Var.f408539t = aVar3.g(iIntValue);
                return 0;
            case 15:
                qv3Var.f408540u = aVar3.g(iIntValue);
                return 0;
            case 16:
                qv3Var.f408541v = aVar3.f(iIntValue);
                return 0;
            case 17:
                qv3Var.f408542w = aVar3.k(iIntValue);
                return 0;
            case 18:
                qv3Var.f408543x = aVar3.k(iIntValue);
                return 0;
            case 19:
                qv3Var.f408544y = aVar3.e(iIntValue);
                return 0;
            case 20:
                qv3Var.f408545z = aVar3.e(iIntValue);
                return 0;
            case 21:
                qv3Var.A = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
