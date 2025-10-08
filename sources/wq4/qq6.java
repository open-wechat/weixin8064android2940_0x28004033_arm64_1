package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class qq6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public pq6 f408444d;

    /* renamed from: e, reason: collision with root package name */
    public pq6 f408445e;

    /* renamed from: f, reason: collision with root package name */
    public pq6 f408446f;

    /* renamed from: g, reason: collision with root package name */
    public pq6 f408447g;

    /* renamed from: h, reason: collision with root package name */
    public long f408448h;

    /* renamed from: i, reason: collision with root package name */
    public pq6 f408449i;

    /* renamed from: m, reason: collision with root package name */
    public int f408450m;

    /* renamed from: o, reason: collision with root package name */
    public int f408452o;

    /* renamed from: q, reason: collision with root package name */
    public int f408454q;

    /* renamed from: s, reason: collision with root package name */
    public int f408456s;

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f408451n = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f408453p = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f408455r = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public LinkedList f408457t = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qq6)) {
            return false;
        }
        qq6 qq6Var = (qq6) fVar;
        return oy0.f.a(this.BaseRequest, qq6Var.BaseRequest) && oy0.f.a(this.f408444d, qq6Var.f408444d) && oy0.f.a(this.f408445e, qq6Var.f408445e) && oy0.f.a(this.f408446f, qq6Var.f408446f) && oy0.f.a(this.f408447g, qq6Var.f408447g) && oy0.f.a(Long.valueOf(this.f408448h), Long.valueOf(qq6Var.f408448h)) && oy0.f.a(this.f408449i, qq6Var.f408449i) && oy0.f.a(Integer.valueOf(this.f408450m), Integer.valueOf(qq6Var.f408450m)) && oy0.f.a(this.f408451n, qq6Var.f408451n) && oy0.f.a(Integer.valueOf(this.f408452o), Integer.valueOf(qq6Var.f408452o)) && oy0.f.a(this.f408453p, qq6Var.f408453p) && oy0.f.a(Integer.valueOf(this.f408454q), Integer.valueOf(qq6Var.f408454q)) && oy0.f.a(this.f408455r, qq6Var.f408455r) && oy0.f.a(Integer.valueOf(this.f408456s), Integer.valueOf(qq6Var.f408456s)) && oy0.f.a(this.f408457t, qq6Var.f408457t);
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
            pq6 pq6Var = this.f408444d;
            if (pq6Var != null) {
                aVar.i(2, pq6Var.computeSize());
                this.f408444d.writeFields(aVar);
            }
            pq6 pq6Var2 = this.f408445e;
            if (pq6Var2 != null) {
                aVar.i(3, pq6Var2.computeSize());
                this.f408445e.writeFields(aVar);
            }
            pq6 pq6Var3 = this.f408446f;
            if (pq6Var3 != null) {
                aVar.i(4, pq6Var3.computeSize());
                this.f408446f.writeFields(aVar);
            }
            pq6 pq6Var4 = this.f408447g;
            if (pq6Var4 != null) {
                aVar.i(5, pq6Var4.computeSize());
                this.f408447g.writeFields(aVar);
            }
            aVar.h(6, this.f408448h);
            pq6 pq6Var5 = this.f408449i;
            if (pq6Var5 != null) {
                aVar.i(7, pq6Var5.computeSize());
                this.f408449i.writeFields(aVar);
            }
            aVar.e(8, this.f408450m);
            aVar.g(9, 8, this.f408451n);
            aVar.e(10, this.f408452o);
            aVar.g(11, 8, this.f408453p);
            aVar.e(12, this.f408454q);
            aVar.g(13, 8, this.f408455r);
            aVar.e(14, this.f408456s);
            aVar.g(15, 8, this.f408457t);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            pq6 pq6Var6 = this.f408444d;
            if (pq6Var6 != null) {
                i17 += gl5.a.i(2, pq6Var6.computeSize());
            }
            pq6 pq6Var7 = this.f408445e;
            if (pq6Var7 != null) {
                i17 += gl5.a.i(3, pq6Var7.computeSize());
            }
            pq6 pq6Var8 = this.f408446f;
            if (pq6Var8 != null) {
                i17 += gl5.a.i(4, pq6Var8.computeSize());
            }
            pq6 pq6Var9 = this.f408447g;
            if (pq6Var9 != null) {
                i17 += gl5.a.i(5, pq6Var9.computeSize());
            }
            int iH = i17 + gl5.a.h(6, this.f408448h);
            pq6 pq6Var10 = this.f408449i;
            if (pq6Var10 != null) {
                iH += gl5.a.i(7, pq6Var10.computeSize());
            }
            return iH + gl5.a.e(8, this.f408450m) + gl5.a.g(9, 8, this.f408451n) + gl5.a.e(10, this.f408452o) + gl5.a.g(11, 8, this.f408453p) + gl5.a.e(12, this.f408454q) + gl5.a.g(13, 8, this.f408455r) + gl5.a.e(14, this.f408456s) + gl5.a.g(15, 8, this.f408457t);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408451n.clear();
            this.f408453p.clear();
            this.f408455r.clear();
            this.f408457t.clear();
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
        qq6 qq6Var = (qq6) objArr[1];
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
                    qq6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    pq6 pq6Var11 = new pq6();
                    if (bArr3 != null && bArr3.length > 0) {
                        pq6Var11.parseFrom(bArr3);
                    }
                    qq6Var.f408444d = pq6Var11;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    pq6 pq6Var12 = new pq6();
                    if (bArr4 != null && bArr4.length > 0) {
                        pq6Var12.parseFrom(bArr4);
                    }
                    qq6Var.f408445e = pq6Var12;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    pq6 pq6Var13 = new pq6();
                    if (bArr5 != null && bArr5.length > 0) {
                        pq6Var13.parseFrom(bArr5);
                    }
                    qq6Var.f408446f = pq6Var13;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    pq6 pq6Var14 = new pq6();
                    if (bArr6 != null && bArr6.length > 0) {
                        pq6Var14.parseFrom(bArr6);
                    }
                    qq6Var.f408447g = pq6Var14;
                }
                return 0;
            case 6:
                qq6Var.f408448h = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    pq6 pq6Var15 = new pq6();
                    if (bArr7 != null && bArr7.length > 0) {
                        pq6Var15.parseFrom(bArr7);
                    }
                    qq6Var.f408449i = pq6Var15;
                }
                return 0;
            case 8:
                qq6Var.f408450m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    oh5 oh5Var = new oh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        oh5Var.b(bArr8);
                    }
                    qq6Var.f408451n.add(oh5Var);
                }
                return 0;
            case 10:
                qq6Var.f408452o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    oh5 oh5Var2 = new oh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        oh5Var2.b(bArr9);
                    }
                    qq6Var.f408453p.add(oh5Var2);
                }
                return 0;
            case 12:
                qq6Var.f408454q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    oh5 oh5Var3 = new oh5();
                    if (bArr10 != null && bArr10.length > 0) {
                        oh5Var3.b(bArr10);
                    }
                    qq6Var.f408455r.add(oh5Var3);
                }
                return 0;
            case 14:
                qq6Var.f408456s = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    oh5 oh5Var4 = new oh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        oh5Var4.b(bArr11);
                    }
                    qq6Var.f408457t.add(oh5Var4);
                }
                return 0;
            default:
                return -1;
        }
    }
}
