package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jh5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f402373d;

    /* renamed from: e */
    public String f402374e;

    /* renamed from: f */
    public d96 f402375f;

    /* renamed from: g */
    public va0 f402376g;

    /* renamed from: h */
    public int f402377h;

    /* renamed from: i */
    public boolean f402378i;

    /* renamed from: m */
    public final LinkedList f402379m = new LinkedList();

    /* renamed from: n */
    public f70 f402380n;

    /* renamed from: o */
    public v1 f402381o;

    /* renamed from: p */
    public cg5 f402382p;

    /* renamed from: q */
    public sl3 f402383q;

    /* renamed from: r */
    public t50 f402384r;

    /* renamed from: s */
    public ts2 f402385s;

    /* renamed from: t */
    public String f402386t;

    /* renamed from: u */
    public ex3 f402387u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jh5)) {
            return false;
        }
        jh5 jh5Var = (jh5) fVar;
        return oy0.f.a(Integer.valueOf(this.f402373d), Integer.valueOf(jh5Var.f402373d)) && oy0.f.a(this.f402374e, jh5Var.f402374e) && oy0.f.a(this.f402375f, jh5Var.f402375f) && oy0.f.a(this.f402376g, jh5Var.f402376g) && oy0.f.a(Integer.valueOf(this.f402377h), Integer.valueOf(jh5Var.f402377h)) && oy0.f.a(Boolean.valueOf(this.f402378i), Boolean.valueOf(jh5Var.f402378i)) && oy0.f.a(this.f402379m, jh5Var.f402379m) && oy0.f.a(this.f402380n, jh5Var.f402380n) && oy0.f.a(this.f402381o, jh5Var.f402381o) && oy0.f.a(this.f402382p, jh5Var.f402382p) && oy0.f.a(this.f402383q, jh5Var.f402383q) && oy0.f.a(this.f402384r, jh5Var.f402384r) && oy0.f.a(this.f402385s, jh5Var.f402385s) && oy0.f.a(this.f402386t, jh5Var.f402386t) && oy0.f.a(this.f402387u, jh5Var.f402387u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402379m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402373d);
            String str = this.f402374e;
            if (str != null) {
                aVar.j(2, str);
            }
            d96 d96Var = this.f402375f;
            if (d96Var != null) {
                aVar.i(3, d96Var.computeSize());
                this.f402375f.writeFields(aVar);
            }
            va0 va0Var = this.f402376g;
            if (va0Var != null) {
                aVar.i(4, va0Var.computeSize());
                this.f402376g.writeFields(aVar);
            }
            aVar.e(5, this.f402377h);
            aVar.a(6, this.f402378i);
            aVar.g(7, 8, linkedList);
            f70 f70Var = this.f402380n;
            if (f70Var != null) {
                aVar.i(8, f70Var.computeSize());
                this.f402380n.writeFields(aVar);
            }
            v1 v1Var = this.f402381o;
            if (v1Var != null) {
                aVar.i(9, v1Var.computeSize());
                this.f402381o.writeFields(aVar);
            }
            cg5 cg5Var = this.f402382p;
            if (cg5Var != null) {
                aVar.i(10, cg5Var.computeSize());
                this.f402382p.writeFields(aVar);
            }
            sl3 sl3Var = this.f402383q;
            if (sl3Var != null) {
                aVar.i(11, sl3Var.computeSize());
                this.f402383q.writeFields(aVar);
            }
            t50 t50Var = this.f402384r;
            if (t50Var != null) {
                aVar.i(12, t50Var.computeSize());
                this.f402384r.writeFields(aVar);
            }
            ts2 ts2Var = this.f402385s;
            if (ts2Var != null) {
                aVar.i(13, ts2Var.computeSize());
                this.f402385s.writeFields(aVar);
            }
            String str2 = this.f402386t;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            ex3 ex3Var = this.f402387u;
            if (ex3Var != null) {
                aVar.i(15, ex3Var.computeSize());
                this.f402387u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402373d) + 0;
            String str3 = this.f402374e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            d96 d96Var2 = this.f402375f;
            if (d96Var2 != null) {
                iE += gl5.a.i(3, d96Var2.computeSize());
            }
            va0 va0Var2 = this.f402376g;
            if (va0Var2 != null) {
                iE += gl5.a.i(4, va0Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f402377h) + gl5.a.a(6, this.f402378i) + gl5.a.g(7, 8, linkedList);
            f70 f70Var2 = this.f402380n;
            if (f70Var2 != null) {
                iE2 += gl5.a.i(8, f70Var2.computeSize());
            }
            v1 v1Var2 = this.f402381o;
            if (v1Var2 != null) {
                iE2 += gl5.a.i(9, v1Var2.computeSize());
            }
            cg5 cg5Var2 = this.f402382p;
            if (cg5Var2 != null) {
                iE2 += gl5.a.i(10, cg5Var2.computeSize());
            }
            sl3 sl3Var2 = this.f402383q;
            if (sl3Var2 != null) {
                iE2 += gl5.a.i(11, sl3Var2.computeSize());
            }
            t50 t50Var2 = this.f402384r;
            if (t50Var2 != null) {
                iE2 += gl5.a.i(12, t50Var2.computeSize());
            }
            ts2 ts2Var2 = this.f402385s;
            if (ts2Var2 != null) {
                iE2 += gl5.a.i(13, ts2Var2.computeSize());
            }
            String str4 = this.f402386t;
            if (str4 != null) {
                iE2 += gl5.a.j(14, str4);
            }
            ex3 ex3Var2 = this.f402387u;
            return ex3Var2 != null ? iE2 + gl5.a.i(15, ex3Var2.computeSize()) : iE2;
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
        jh5 jh5Var = (jh5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jh5Var.f402373d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jh5Var.f402374e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    d96 d96Var3 = new d96();
                    if (bArr2 != null && bArr2.length > 0) {
                        d96Var3.parseFrom(bArr2);
                    }
                    jh5Var.f402375f = d96Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    va0 va0Var3 = new va0();
                    if (bArr3 != null && bArr3.length > 0) {
                        va0Var3.parseFrom(bArr3);
                    }
                    jh5Var.f402376g = va0Var3;
                }
                return 0;
            case 5:
                jh5Var.f402377h = aVar3.g(iIntValue);
                return 0;
            case 6:
                jh5Var.f402378i = aVar3.c(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    wa0 wa0Var = new wa0();
                    if (bArr4 != null && bArr4.length > 0) {
                        wa0Var.parseFrom(bArr4);
                    }
                    jh5Var.f402379m.add(wa0Var);
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    f70 f70Var3 = new f70();
                    if (bArr5 != null && bArr5.length > 0) {
                        f70Var3.parseFrom(bArr5);
                    }
                    jh5Var.f402380n = f70Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    v1 v1Var3 = new v1();
                    if (bArr6 != null && bArr6.length > 0) {
                        v1Var3.parseFrom(bArr6);
                    }
                    jh5Var.f402381o = v1Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    cg5 cg5Var3 = new cg5();
                    if (bArr7 != null && bArr7.length > 0) {
                        cg5Var3.parseFrom(bArr7);
                    }
                    jh5Var.f402382p = cg5Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    sl3 sl3Var3 = new sl3();
                    if (bArr8 != null && bArr8.length > 0) {
                        sl3Var3.parseFrom(bArr8);
                    }
                    jh5Var.f402383q = sl3Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    t50 t50Var3 = new t50();
                    if (bArr9 != null && bArr9.length > 0) {
                        t50Var3.parseFrom(bArr9);
                    }
                    jh5Var.f402384r = t50Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i37);
                    ts2 ts2Var3 = new ts2();
                    if (bArr10 != null && bArr10.length > 0) {
                        ts2Var3.parseFrom(bArr10);
                    }
                    jh5Var.f402385s = ts2Var3;
                }
                return 0;
            case 14:
                jh5Var.f402386t = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i38);
                    ex3 ex3Var3 = new ex3();
                    if (bArr11 != null && bArr11.length > 0) {
                        ex3Var3.parseFrom(bArr11);
                    }
                    jh5Var.f402387u = ex3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
