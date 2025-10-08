package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t84 extends com.tencent.mm.protobuf.f {
    public String A;
    public e74 B;
    public int C;
    public t84 D;
    public String E;
    public j84 F;
    public j84 G;
    public m61 H;

    /* renamed from: d, reason: collision with root package name */
    public int f410553d;

    /* renamed from: e, reason: collision with root package name */
    public int f410554e;

    /* renamed from: f, reason: collision with root package name */
    public int f410555f;

    /* renamed from: g, reason: collision with root package name */
    public j84 f410556g;

    /* renamed from: h, reason: collision with root package name */
    public int f410557h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f410558i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f410559m;

    /* renamed from: n, reason: collision with root package name */
    public int f410560n;

    /* renamed from: o, reason: collision with root package name */
    public String f410561o;

    /* renamed from: p, reason: collision with root package name */
    public String f410562p;

    /* renamed from: q, reason: collision with root package name */
    public String f410563q;

    /* renamed from: r, reason: collision with root package name */
    public String f410564r;

    /* renamed from: s, reason: collision with root package name */
    public int f410565s;

    /* renamed from: t, reason: collision with root package name */
    public String f410566t;

    /* renamed from: u, reason: collision with root package name */
    public String f410567u;

    /* renamed from: v, reason: collision with root package name */
    public String f410568v;

    /* renamed from: w, reason: collision with root package name */
    public String f410569w;

    /* renamed from: x, reason: collision with root package name */
    public String f410570x;

    /* renamed from: y, reason: collision with root package name */
    public int f410571y;

    /* renamed from: z, reason: collision with root package name */
    public int f410572z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t84)) {
            return false;
        }
        t84 t84Var = (t84) fVar;
        return oy0.f.a(Integer.valueOf(this.f410553d), Integer.valueOf(t84Var.f410553d)) && oy0.f.a(Integer.valueOf(this.f410554e), Integer.valueOf(t84Var.f410554e)) && oy0.f.a(Integer.valueOf(this.f410555f), Integer.valueOf(t84Var.f410555f)) && oy0.f.a(this.f410556g, t84Var.f410556g) && oy0.f.a(Integer.valueOf(this.f410557h), Integer.valueOf(t84Var.f410557h)) && oy0.f.a(this.f410558i, t84Var.f410558i) && oy0.f.a(Integer.valueOf(this.f410559m), Integer.valueOf(t84Var.f410559m)) && oy0.f.a(Integer.valueOf(this.f410560n), Integer.valueOf(t84Var.f410560n)) && oy0.f.a(this.f410561o, t84Var.f410561o) && oy0.f.a(this.f410562p, t84Var.f410562p) && oy0.f.a(this.f410563q, t84Var.f410563q) && oy0.f.a(this.f410564r, t84Var.f410564r) && oy0.f.a(Integer.valueOf(this.f410565s), Integer.valueOf(t84Var.f410565s)) && oy0.f.a(this.f410566t, t84Var.f410566t) && oy0.f.a(this.f410567u, t84Var.f410567u) && oy0.f.a(this.f410568v, t84Var.f410568v) && oy0.f.a(this.f410569w, t84Var.f410569w) && oy0.f.a(this.f410570x, t84Var.f410570x) && oy0.f.a(Integer.valueOf(this.f410571y), Integer.valueOf(t84Var.f410571y)) && oy0.f.a(Integer.valueOf(this.f410572z), Integer.valueOf(t84Var.f410572z)) && oy0.f.a(this.A, t84Var.A) && oy0.f.a(this.B, t84Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(t84Var.C)) && oy0.f.a(this.D, t84Var.D) && oy0.f.a(this.E, t84Var.E) && oy0.f.a(this.F, t84Var.F) && oy0.f.a(this.G, t84Var.G) && oy0.f.a(this.H, t84Var.H);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410558i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410553d);
            aVar.e(2, this.f410554e);
            aVar.e(3, this.f410555f);
            j84 j84Var = this.f410556g;
            if (j84Var != null) {
                aVar.i(4, j84Var.computeSize());
                this.f410556g.writeFields(aVar);
            }
            aVar.e(5, this.f410557h);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f410559m);
            aVar.e(8, this.f410560n);
            String str = this.f410561o;
            if (str != null) {
                aVar.j(9, str);
            }
            String str2 = this.f410562p;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            String str3 = this.f410563q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f410564r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f410565s);
            String str5 = this.f410566t;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            String str6 = this.f410567u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f410568v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            String str8 = this.f410569w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            String str9 = this.f410570x;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            aVar.e(19, this.f410571y);
            aVar.e(20, this.f410572z);
            String str10 = this.A;
            if (str10 != null) {
                aVar.j(21, str10);
            }
            e74 e74Var = this.B;
            if (e74Var != null) {
                aVar.i(22, e74Var.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.e(23, this.C);
            t84 t84Var = this.D;
            if (t84Var != null) {
                aVar.i(24, t84Var.computeSize());
                this.D.writeFields(aVar);
            }
            String str11 = this.E;
            if (str11 != null) {
                aVar.j(25, str11);
            }
            j84 j84Var2 = this.F;
            if (j84Var2 != null) {
                aVar.i(26, j84Var2.computeSize());
                this.F.writeFields(aVar);
            }
            j84 j84Var3 = this.G;
            if (j84Var3 != null) {
                aVar.i(27, j84Var3.computeSize());
                this.G.writeFields(aVar);
            }
            m61 m61Var = this.H;
            if (m61Var != null) {
                aVar.i(28, m61Var.computeSize());
                this.H.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410553d) + 0 + gl5.a.e(2, this.f410554e) + gl5.a.e(3, this.f410555f);
            j84 j84Var4 = this.f410556g;
            if (j84Var4 != null) {
                iE += gl5.a.i(4, j84Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f410557h) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f410559m) + gl5.a.e(8, this.f410560n);
            String str12 = this.f410561o;
            if (str12 != null) {
                iE2 += gl5.a.j(9, str12);
            }
            String str13 = this.f410562p;
            if (str13 != null) {
                iE2 += gl5.a.j(10, str13);
            }
            String str14 = this.f410563q;
            if (str14 != null) {
                iE2 += gl5.a.j(11, str14);
            }
            String str15 = this.f410564r;
            if (str15 != null) {
                iE2 += gl5.a.j(12, str15);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f410565s);
            String str16 = this.f410566t;
            if (str16 != null) {
                iE3 += gl5.a.j(14, str16);
            }
            String str17 = this.f410567u;
            if (str17 != null) {
                iE3 += gl5.a.j(15, str17);
            }
            String str18 = this.f410568v;
            if (str18 != null) {
                iE3 += gl5.a.j(16, str18);
            }
            String str19 = this.f410569w;
            if (str19 != null) {
                iE3 += gl5.a.j(17, str19);
            }
            String str20 = this.f410570x;
            if (str20 != null) {
                iE3 += gl5.a.j(18, str20);
            }
            int iE4 = iE3 + gl5.a.e(19, this.f410571y) + gl5.a.e(20, this.f410572z);
            String str21 = this.A;
            if (str21 != null) {
                iE4 += gl5.a.j(21, str21);
            }
            e74 e74Var2 = this.B;
            if (e74Var2 != null) {
                iE4 += gl5.a.i(22, e74Var2.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(23, this.C);
            t84 t84Var2 = this.D;
            if (t84Var2 != null) {
                iE5 += gl5.a.i(24, t84Var2.computeSize());
            }
            String str22 = this.E;
            if (str22 != null) {
                iE5 += gl5.a.j(25, str22);
            }
            j84 j84Var5 = this.F;
            if (j84Var5 != null) {
                iE5 += gl5.a.i(26, j84Var5.computeSize());
            }
            j84 j84Var6 = this.G;
            if (j84Var6 != null) {
                iE5 += gl5.a.i(27, j84Var6.computeSize());
            }
            m61 m61Var2 = this.H;
            return m61Var2 != null ? iE5 + gl5.a.i(28, m61Var2.computeSize()) : iE5;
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
        t84 t84Var3 = (t84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t84Var3.f410553d = aVar3.g(iIntValue);
                return 0;
            case 2:
                t84Var3.f410554e = aVar3.g(iIntValue);
                return 0;
            case 3:
                t84Var3.f410555f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    j84 j84Var7 = new j84();
                    if (bArr2 != null && bArr2.length > 0) {
                        j84Var7.parseFrom(bArr2);
                    }
                    t84Var3.f410556g = j84Var7;
                }
                return 0;
            case 5:
                t84Var3.f410557h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    j84 j84Var8 = new j84();
                    if (bArr3 != null && bArr3.length > 0) {
                        j84Var8.parseFrom(bArr3);
                    }
                    t84Var3.f410558i.add(j84Var8);
                }
                return 0;
            case 7:
                t84Var3.f410559m = aVar3.g(iIntValue);
                return 0;
            case 8:
                t84Var3.f410560n = aVar3.g(iIntValue);
                return 0;
            case 9:
                t84Var3.f410561o = aVar3.k(iIntValue);
                return 0;
            case 10:
                t84Var3.f410562p = aVar3.k(iIntValue);
                return 0;
            case 11:
                t84Var3.f410563q = aVar3.k(iIntValue);
                return 0;
            case 12:
                t84Var3.f410564r = aVar3.k(iIntValue);
                return 0;
            case 13:
                t84Var3.f410565s = aVar3.g(iIntValue);
                return 0;
            case 14:
                t84Var3.f410566t = aVar3.k(iIntValue);
                return 0;
            case 15:
                t84Var3.f410567u = aVar3.k(iIntValue);
                return 0;
            case 16:
                t84Var3.f410568v = aVar3.k(iIntValue);
                return 0;
            case 17:
                t84Var3.f410569w = aVar3.k(iIntValue);
                return 0;
            case 18:
                t84Var3.f410570x = aVar3.k(iIntValue);
                return 0;
            case 19:
                t84Var3.f410571y = aVar3.g(iIntValue);
                return 0;
            case 20:
                t84Var3.f410572z = aVar3.g(iIntValue);
                return 0;
            case 21:
                t84Var3.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    e74 e74Var3 = new e74();
                    if (bArr4 != null && bArr4.length > 0) {
                        e74Var3.parseFrom(bArr4);
                    }
                    t84Var3.B = e74Var3;
                }
                return 0;
            case 23:
                t84Var3.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    t84 t84Var4 = new t84();
                    if (bArr5 != null && bArr5.length > 0) {
                        t84Var4.parseFrom(bArr5);
                    }
                    t84Var3.D = t84Var4;
                }
                return 0;
            case 25:
                t84Var3.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    j84 j84Var9 = new j84();
                    if (bArr6 != null && bArr6.length > 0) {
                        j84Var9.parseFrom(bArr6);
                    }
                    t84Var3.F = j84Var9;
                }
                return 0;
            case 27:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    j84 j84Var10 = new j84();
                    if (bArr7 != null && bArr7.length > 0) {
                        j84Var10.parseFrom(bArr7);
                    }
                    t84Var3.G = j84Var10;
                }
                return 0;
            case 28:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    m61 m61Var3 = new m61();
                    if (bArr8 != null && bArr8.length > 0) {
                        m61Var3.parseFrom(bArr8);
                    }
                    t84Var3.H = m61Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
