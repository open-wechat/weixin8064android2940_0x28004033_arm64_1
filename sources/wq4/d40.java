package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class d40 extends com.tencent.mm.protobuf.f {
    public gr4 A;
    public boolean B;
    public int C;
    public float D;
    public int E;
    public int F;

    /* renamed from: d */
    public String f397054d;

    /* renamed from: e */
    public int f397055e;

    /* renamed from: f */
    public int f397056f;

    /* renamed from: g */
    public t95 f397057g;

    /* renamed from: h */
    public float f397058h;

    /* renamed from: i */
    public int f397059i;

    /* renamed from: m */
    public int f397060m;

    /* renamed from: n */
    public int f397061n;

    /* renamed from: o */
    public int f397062o;

    /* renamed from: p */
    public int f397063p;

    /* renamed from: q */
    public int f397064q;

    /* renamed from: r */
    public int f397065r;

    /* renamed from: s */
    public int f397066s;

    /* renamed from: t */
    public final LinkedList f397067t = new LinkedList();

    /* renamed from: u */
    public int f397068u;

    /* renamed from: v */
    public boolean f397069v;

    /* renamed from: w */
    public int f397070w;

    /* renamed from: x */
    public boolean f397071x;

    /* renamed from: y */
    public t95 f397072y;

    /* renamed from: z */
    public gr4 f397073z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d40)) {
            return false;
        }
        d40 d40Var = (d40) fVar;
        return oy0.f.a(this.f397054d, d40Var.f397054d) && oy0.f.a(Integer.valueOf(this.f397055e), Integer.valueOf(d40Var.f397055e)) && oy0.f.a(Integer.valueOf(this.f397056f), Integer.valueOf(d40Var.f397056f)) && oy0.f.a(this.f397057g, d40Var.f397057g) && oy0.f.a(Float.valueOf(this.f397058h), Float.valueOf(d40Var.f397058h)) && oy0.f.a(Integer.valueOf(this.f397059i), Integer.valueOf(d40Var.f397059i)) && oy0.f.a(Integer.valueOf(this.f397060m), Integer.valueOf(d40Var.f397060m)) && oy0.f.a(Integer.valueOf(this.f397061n), Integer.valueOf(d40Var.f397061n)) && oy0.f.a(Integer.valueOf(this.f397062o), Integer.valueOf(d40Var.f397062o)) && oy0.f.a(Integer.valueOf(this.f397063p), Integer.valueOf(d40Var.f397063p)) && oy0.f.a(Integer.valueOf(this.f397064q), Integer.valueOf(d40Var.f397064q)) && oy0.f.a(Integer.valueOf(this.f397065r), Integer.valueOf(d40Var.f397065r)) && oy0.f.a(Integer.valueOf(this.f397066s), Integer.valueOf(d40Var.f397066s)) && oy0.f.a(this.f397067t, d40Var.f397067t) && oy0.f.a(Integer.valueOf(this.f397068u), Integer.valueOf(d40Var.f397068u)) && oy0.f.a(Boolean.valueOf(this.f397069v), Boolean.valueOf(d40Var.f397069v)) && oy0.f.a(Integer.valueOf(this.f397070w), Integer.valueOf(d40Var.f397070w)) && oy0.f.a(Boolean.valueOf(this.f397071x), Boolean.valueOf(d40Var.f397071x)) && oy0.f.a(this.f397072y, d40Var.f397072y) && oy0.f.a(this.f397073z, d40Var.f397073z) && oy0.f.a(this.A, d40Var.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(d40Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(d40Var.C)) && oy0.f.a(Float.valueOf(this.D), Float.valueOf(d40Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(d40Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(d40Var.F));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397067t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397054d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(4, this.f397055e);
            aVar.e(5, this.f397056f);
            t95 t95Var = this.f397057g;
            if (t95Var != null) {
                aVar.i(6, t95Var.computeSize());
                this.f397057g.writeFields(aVar);
            }
            aVar.d(7, this.f397058h);
            aVar.e(8, this.f397059i);
            aVar.e(9, this.f397060m);
            aVar.e(10, this.f397061n);
            aVar.e(11, this.f397062o);
            aVar.e(12, this.f397063p);
            aVar.e(13, this.f397064q);
            aVar.e(14, this.f397065r);
            aVar.e(15, this.f397066s);
            aVar.g(16, 2, linkedList);
            aVar.e(17, this.f397068u);
            aVar.a(18, this.f397069v);
            aVar.e(19, this.f397070w);
            aVar.a(20, this.f397071x);
            t95 t95Var2 = this.f397072y;
            if (t95Var2 != null) {
                aVar.i(21, t95Var2.computeSize());
                this.f397072y.writeFields(aVar);
            }
            gr4 gr4Var = this.f397073z;
            if (gr4Var != null) {
                aVar.i(22, gr4Var.computeSize());
                this.f397073z.writeFields(aVar);
            }
            gr4 gr4Var2 = this.A;
            if (gr4Var2 != null) {
                aVar.i(23, gr4Var2.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.a(24, this.B);
            aVar.e(25, this.C);
            aVar.d(26, this.D);
            aVar.e(27, this.E);
            aVar.e(28, this.F);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f397054d;
            int iJ = (str2 != null ? gl5.a.j(1, str2) + 0 : 0) + gl5.a.e(4, this.f397055e) + gl5.a.e(5, this.f397056f);
            t95 t95Var3 = this.f397057g;
            if (t95Var3 != null) {
                iJ += gl5.a.i(6, t95Var3.computeSize());
            }
            int iD = iJ + gl5.a.d(7, this.f397058h) + gl5.a.e(8, this.f397059i) + gl5.a.e(9, this.f397060m) + gl5.a.e(10, this.f397061n) + gl5.a.e(11, this.f397062o) + gl5.a.e(12, this.f397063p) + gl5.a.e(13, this.f397064q) + gl5.a.e(14, this.f397065r) + gl5.a.e(15, this.f397066s) + gl5.a.g(16, 2, linkedList) + gl5.a.e(17, this.f397068u) + gl5.a.a(18, this.f397069v) + gl5.a.e(19, this.f397070w) + gl5.a.a(20, this.f397071x);
            t95 t95Var4 = this.f397072y;
            if (t95Var4 != null) {
                iD += gl5.a.i(21, t95Var4.computeSize());
            }
            gr4 gr4Var3 = this.f397073z;
            if (gr4Var3 != null) {
                iD += gl5.a.i(22, gr4Var3.computeSize());
            }
            gr4 gr4Var4 = this.A;
            if (gr4Var4 != null) {
                iD += gl5.a.i(23, gr4Var4.computeSize());
            }
            return iD + gl5.a.a(24, this.B) + gl5.a.e(25, this.C) + gl5.a.d(26, this.D) + gl5.a.e(27, this.E) + gl5.a.e(28, this.F);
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
        d40 d40Var = (d40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d40Var.f397054d = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 4:
                d40Var.f397055e = aVar3.g(iIntValue);
                return 0;
            case 5:
                d40Var.f397056f = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    t95 t95Var5 = new t95();
                    if (bArr2 != null && bArr2.length > 0) {
                        t95Var5.parseFrom(bArr2);
                    }
                    d40Var.f397057g = t95Var5;
                }
                return 0;
            case 7:
                d40Var.f397058h = aVar3.f(iIntValue);
                return 0;
            case 8:
                d40Var.f397059i = aVar3.g(iIntValue);
                return 0;
            case 9:
                d40Var.f397060m = aVar3.g(iIntValue);
                return 0;
            case 10:
                d40Var.f397061n = aVar3.g(iIntValue);
                return 0;
            case 11:
                d40Var.f397062o = aVar3.g(iIntValue);
                return 0;
            case 12:
                d40Var.f397063p = aVar3.g(iIntValue);
                return 0;
            case 13:
                d40Var.f397064q = aVar3.g(iIntValue);
                return 0;
            case 14:
                d40Var.f397065r = aVar3.g(iIntValue);
                return 0;
            case 15:
                d40Var.f397066s = aVar3.g(iIntValue);
                return 0;
            case 16:
                d40Var.f397067t.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 17:
                d40Var.f397068u = aVar3.g(iIntValue);
                return 0;
            case 18:
                d40Var.f397069v = aVar3.c(iIntValue);
                return 0;
            case 19:
                d40Var.f397070w = aVar3.g(iIntValue);
                return 0;
            case 20:
                d40Var.f397071x = aVar3.c(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    t95 t95Var6 = new t95();
                    if (bArr3 != null && bArr3.length > 0) {
                        t95Var6.parseFrom(bArr3);
                    }
                    d40Var.f397072y = t95Var6;
                }
                return 0;
            case 22:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    gr4 gr4Var5 = new gr4();
                    if (bArr4 != null && bArr4.length > 0) {
                        gr4Var5.parseFrom(bArr4);
                    }
                    d40Var.f397073z = gr4Var5;
                }
                return 0;
            case 23:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    gr4 gr4Var6 = new gr4();
                    if (bArr5 != null && bArr5.length > 0) {
                        gr4Var6.parseFrom(bArr5);
                    }
                    d40Var.A = gr4Var6;
                }
                return 0;
            case 24:
                d40Var.B = aVar3.c(iIntValue);
                return 0;
            case 25:
                d40Var.C = aVar3.g(iIntValue);
                return 0;
            case 26:
                d40Var.D = aVar3.f(iIntValue);
                return 0;
            case 27:
                d40Var.E = aVar3.g(iIntValue);
                return 0;
            case 28:
                d40Var.F = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
