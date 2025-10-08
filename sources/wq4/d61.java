package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d61 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f397148d;

    /* renamed from: e */
    public String f397149e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f397150f;

    /* renamed from: g */
    public tt2 f397151g;

    /* renamed from: h */
    public vs0 f397152h;

    /* renamed from: i */
    public int f397153i;

    /* renamed from: m */
    public oj2 f397154m;

    /* renamed from: n */
    public ib2 f397155n;

    /* renamed from: o */
    public cb2 f397156o;

    /* renamed from: p */
    public uq2 f397157p;

    /* renamed from: q */
    public tz1 f397158q;

    /* renamed from: r */
    public m82 f397159r;

    /* renamed from: s */
    public hc2 f397160s;

    /* renamed from: t */
    public bq0 f397161t;

    /* renamed from: u */
    public jw0 f397162u;

    /* renamed from: v */
    public n66 f397163v;

    /* renamed from: w */
    public int f397164w;

    /* renamed from: x */
    public bg2 f397165x;

    /* renamed from: y */
    public cn2 f397166y;

    /* renamed from: z */
    public vb2 f397167z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d61)) {
            return false;
        }
        d61 d61Var = (d61) fVar;
        return oy0.f.a(Integer.valueOf(this.f397148d), Integer.valueOf(d61Var.f397148d)) && oy0.f.a(this.f397149e, d61Var.f397149e) && oy0.f.a(this.f397150f, d61Var.f397150f) && oy0.f.a(this.f397151g, d61Var.f397151g) && oy0.f.a(this.f397152h, d61Var.f397152h) && oy0.f.a(Integer.valueOf(this.f397153i), Integer.valueOf(d61Var.f397153i)) && oy0.f.a(this.f397154m, d61Var.f397154m) && oy0.f.a(this.f397155n, d61Var.f397155n) && oy0.f.a(this.f397156o, d61Var.f397156o) && oy0.f.a(this.f397157p, d61Var.f397157p) && oy0.f.a(this.f397158q, d61Var.f397158q) && oy0.f.a(this.f397159r, d61Var.f397159r) && oy0.f.a(this.f397160s, d61Var.f397160s) && oy0.f.a(this.f397161t, d61Var.f397161t) && oy0.f.a(this.f397162u, d61Var.f397162u) && oy0.f.a(this.f397163v, d61Var.f397163v) && oy0.f.a(Integer.valueOf(this.f397164w), Integer.valueOf(d61Var.f397164w)) && oy0.f.a(this.f397165x, d61Var.f397165x) && oy0.f.a(this.f397166y, d61Var.f397166y) && oy0.f.a(this.f397167z, d61Var.f397167z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397148d);
            String str = this.f397149e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f397150f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            tt2 tt2Var = this.f397151g;
            if (tt2Var != null) {
                aVar.i(4, tt2Var.computeSize());
                this.f397151g.writeFields(aVar);
            }
            vs0 vs0Var = this.f397152h;
            if (vs0Var != null) {
                aVar.i(5, vs0Var.computeSize());
                this.f397152h.writeFields(aVar);
            }
            aVar.e(6, this.f397153i);
            oj2 oj2Var = this.f397154m;
            if (oj2Var != null) {
                aVar.i(7, oj2Var.computeSize());
                this.f397154m.writeFields(aVar);
            }
            ib2 ib2Var = this.f397155n;
            if (ib2Var != null) {
                aVar.i(8, ib2Var.computeSize());
                this.f397155n.writeFields(aVar);
            }
            cb2 cb2Var = this.f397156o;
            if (cb2Var != null) {
                aVar.i(9, cb2Var.computeSize());
                this.f397156o.writeFields(aVar);
            }
            uq2 uq2Var = this.f397157p;
            if (uq2Var != null) {
                aVar.i(10, uq2Var.computeSize());
                this.f397157p.writeFields(aVar);
            }
            tz1 tz1Var = this.f397158q;
            if (tz1Var != null) {
                aVar.i(11, tz1Var.computeSize());
                this.f397158q.writeFields(aVar);
            }
            m82 m82Var = this.f397159r;
            if (m82Var != null) {
                aVar.i(12, m82Var.computeSize());
                this.f397159r.writeFields(aVar);
            }
            hc2 hc2Var = this.f397160s;
            if (hc2Var != null) {
                aVar.i(13, hc2Var.computeSize());
                this.f397160s.writeFields(aVar);
            }
            bq0 bq0Var = this.f397161t;
            if (bq0Var != null) {
                aVar.i(14, bq0Var.computeSize());
                this.f397161t.writeFields(aVar);
            }
            jw0 jw0Var = this.f397162u;
            if (jw0Var != null) {
                aVar.i(15, jw0Var.computeSize());
                this.f397162u.writeFields(aVar);
            }
            n66 n66Var = this.f397163v;
            if (n66Var != null) {
                aVar.i(16, n66Var.computeSize());
                this.f397163v.writeFields(aVar);
            }
            aVar.e(18, this.f397164w);
            bg2 bg2Var = this.f397165x;
            if (bg2Var != null) {
                aVar.i(19, bg2Var.computeSize());
                this.f397165x.writeFields(aVar);
            }
            cn2 cn2Var = this.f397166y;
            if (cn2Var != null) {
                aVar.i(20, cn2Var.computeSize());
                this.f397166y.writeFields(aVar);
            }
            vb2 vb2Var = this.f397167z;
            if (vb2Var != null) {
                aVar.i(21, vb2Var.computeSize());
                this.f397167z.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397148d) + 0;
            String str2 = this.f397149e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f397150f;
            if (gVar2 != null) {
                iE += gl5.a.b(3, gVar2);
            }
            tt2 tt2Var2 = this.f397151g;
            if (tt2Var2 != null) {
                iE += gl5.a.i(4, tt2Var2.computeSize());
            }
            vs0 vs0Var2 = this.f397152h;
            if (vs0Var2 != null) {
                iE += gl5.a.i(5, vs0Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f397153i);
            oj2 oj2Var2 = this.f397154m;
            if (oj2Var2 != null) {
                iE2 += gl5.a.i(7, oj2Var2.computeSize());
            }
            ib2 ib2Var2 = this.f397155n;
            if (ib2Var2 != null) {
                iE2 += gl5.a.i(8, ib2Var2.computeSize());
            }
            cb2 cb2Var2 = this.f397156o;
            if (cb2Var2 != null) {
                iE2 += gl5.a.i(9, cb2Var2.computeSize());
            }
            uq2 uq2Var2 = this.f397157p;
            if (uq2Var2 != null) {
                iE2 += gl5.a.i(10, uq2Var2.computeSize());
            }
            tz1 tz1Var2 = this.f397158q;
            if (tz1Var2 != null) {
                iE2 += gl5.a.i(11, tz1Var2.computeSize());
            }
            m82 m82Var2 = this.f397159r;
            if (m82Var2 != null) {
                iE2 += gl5.a.i(12, m82Var2.computeSize());
            }
            hc2 hc2Var2 = this.f397160s;
            if (hc2Var2 != null) {
                iE2 += gl5.a.i(13, hc2Var2.computeSize());
            }
            bq0 bq0Var2 = this.f397161t;
            if (bq0Var2 != null) {
                iE2 += gl5.a.i(14, bq0Var2.computeSize());
            }
            jw0 jw0Var2 = this.f397162u;
            if (jw0Var2 != null) {
                iE2 += gl5.a.i(15, jw0Var2.computeSize());
            }
            n66 n66Var2 = this.f397163v;
            if (n66Var2 != null) {
                iE2 += gl5.a.i(16, n66Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(18, this.f397164w);
            bg2 bg2Var2 = this.f397165x;
            if (bg2Var2 != null) {
                iE3 += gl5.a.i(19, bg2Var2.computeSize());
            }
            cn2 cn2Var2 = this.f397166y;
            if (cn2Var2 != null) {
                iE3 += gl5.a.i(20, cn2Var2.computeSize());
            }
            vb2 vb2Var2 = this.f397167z;
            return vb2Var2 != null ? iE3 + gl5.a.i(21, vb2Var2.computeSize()) : iE3;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        d61 d61Var = (d61) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d61Var.f397148d = aVar3.g(iIntValue);
                return 0;
            case 2:
                d61Var.f397149e = aVar3.k(iIntValue);
                return 0;
            case 3:
                d61Var.f397150f = aVar3.d(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    tt2 tt2Var3 = new tt2();
                    if (bArr != null && bArr.length > 0) {
                        tt2Var3.parseFrom(bArr);
                    }
                    d61Var.f397151g = tt2Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    vs0 vs0Var3 = new vs0();
                    if (bArr2 != null && bArr2.length > 0) {
                        vs0Var3.parseFrom(bArr2);
                    }
                    d61Var.f397152h = vs0Var3;
                }
                return 0;
            case 6:
                d61Var.f397153i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    oj2 oj2Var3 = new oj2();
                    if (bArr3 != null && bArr3.length > 0) {
                        oj2Var3.parseFrom(bArr3);
                    }
                    d61Var.f397154m = oj2Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ib2 ib2Var3 = new ib2();
                    if (bArr4 != null && bArr4.length > 0) {
                        ib2Var3.parseFrom(bArr4);
                    }
                    d61Var.f397155n = ib2Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    cb2 cb2Var3 = new cb2();
                    if (bArr5 != null && bArr5.length > 0) {
                        cb2Var3.parseFrom(bArr5);
                    }
                    d61Var.f397156o = cb2Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    uq2 uq2Var3 = new uq2();
                    if (bArr6 != null && bArr6.length > 0) {
                        uq2Var3.parseFrom(bArr6);
                    }
                    d61Var.f397157p = uq2Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    tz1 tz1Var3 = new tz1();
                    if (bArr7 != null && bArr7.length > 0) {
                        tz1Var3.parseFrom(bArr7);
                    }
                    d61Var.f397158q = tz1Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    m82 m82Var3 = new m82();
                    if (bArr8 != null && bArr8.length > 0) {
                        m82Var3.parseFrom(bArr8);
                    }
                    d61Var.f397159r = m82Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    hc2 hc2Var3 = new hc2();
                    if (bArr9 != null && bArr9.length > 0) {
                        hc2Var3.parseFrom(bArr9);
                    }
                    d61Var.f397160s = hc2Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    bq0 bq0Var3 = new bq0();
                    if (bArr10 != null && bArr10.length > 0) {
                        bq0Var3.parseFrom(bArr10);
                    }
                    d61Var.f397161t = bq0Var3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    jw0 jw0Var3 = new jw0();
                    if (bArr11 != null && bArr11.length > 0) {
                        jw0Var3.parseFrom(bArr11);
                    }
                    d61Var.f397162u = jw0Var3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    n66 n66Var3 = new n66();
                    if (bArr12 != null && bArr12.length > 0) {
                        n66Var3.parseFrom(bArr12);
                    }
                    d61Var.f397163v = n66Var3;
                }
                return 0;
            case 17:
            default:
                return -1;
            case 18:
                d61Var.f397164w = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    bg2 bg2Var3 = new bg2();
                    if (bArr13 != null && bArr13.length > 0) {
                        bg2Var3.parseFrom(bArr13);
                    }
                    d61Var.f397165x = bg2Var3;
                }
                return 0;
            case 20:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    cn2 cn2Var3 = new cn2();
                    if (bArr14 != null && bArr14.length > 0) {
                        cn2Var3.parseFrom(bArr14);
                    }
                    d61Var.f397166y = cn2Var3;
                }
                return 0;
            case 21:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    vb2 vb2Var3 = new vb2();
                    if (bArr15 != null && bArr15.length > 0) {
                        vb2Var3.parseFrom(bArr15);
                    }
                    d61Var.f397167z = vb2Var3;
                }
                return 0;
        }
    }
}
