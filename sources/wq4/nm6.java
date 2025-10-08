package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nm6 extends com.tencent.mm.protobuf.f {
    public lo A;
    public v1 B;
    public sm6 C;
    public ih5 D;
    public on3 E;
    public rq4 F;

    /* renamed from: d */
    public int f405796d;

    /* renamed from: e */
    public g86 f405797e;

    /* renamed from: f */
    public ug5 f405798f;

    /* renamed from: g */
    public t56 f405799g;

    /* renamed from: h */
    public zt5 f405800h;

    /* renamed from: i */
    public wf4 f405801i;

    /* renamed from: m */
    public ni4 f405802m;

    /* renamed from: n */
    public tr f405803n;

    /* renamed from: o */
    public a60 f405804o;

    /* renamed from: p */
    public xc f405805p;

    /* renamed from: q */
    public ko f405806q;

    /* renamed from: r */
    public bp3 f405807r;

    /* renamed from: s */
    public ww3 f405808s;

    /* renamed from: t */
    public lk3 f405809t;

    /* renamed from: u */
    public n05 f405810u;

    /* renamed from: v */
    public tq4 f405811v;

    /* renamed from: w */
    public zq3 f405812w;

    /* renamed from: x */
    public ar3 f405813x;

    /* renamed from: y */
    public q66 f405814y;

    /* renamed from: z */
    public c50 f405815z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nm6)) {
            return false;
        }
        nm6 nm6Var = (nm6) fVar;
        return oy0.f.a(Integer.valueOf(this.f405796d), Integer.valueOf(nm6Var.f405796d)) && oy0.f.a(this.f405797e, nm6Var.f405797e) && oy0.f.a(this.f405798f, nm6Var.f405798f) && oy0.f.a(this.f405799g, nm6Var.f405799g) && oy0.f.a(this.f405800h, nm6Var.f405800h) && oy0.f.a(this.f405801i, nm6Var.f405801i) && oy0.f.a(this.f405802m, nm6Var.f405802m) && oy0.f.a(this.f405803n, nm6Var.f405803n) && oy0.f.a(this.f405804o, nm6Var.f405804o) && oy0.f.a(this.f405805p, nm6Var.f405805p) && oy0.f.a(this.f405806q, nm6Var.f405806q) && oy0.f.a(this.f405807r, nm6Var.f405807r) && oy0.f.a(this.f405808s, nm6Var.f405808s) && oy0.f.a(this.f405809t, nm6Var.f405809t) && oy0.f.a(this.f405810u, nm6Var.f405810u) && oy0.f.a(this.f405811v, nm6Var.f405811v) && oy0.f.a(this.f405812w, nm6Var.f405812w) && oy0.f.a(this.f405813x, nm6Var.f405813x) && oy0.f.a(this.f405814y, nm6Var.f405814y) && oy0.f.a(this.f405815z, nm6Var.f405815z) && oy0.f.a(this.A, nm6Var.A) && oy0.f.a(this.B, nm6Var.B) && oy0.f.a(this.C, nm6Var.C) && oy0.f.a(this.D, nm6Var.D) && oy0.f.a(this.E, nm6Var.E) && oy0.f.a(this.F, nm6Var.F);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405796d);
            g86 g86Var = this.f405797e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f405797e.writeFields(aVar);
            }
            ug5 ug5Var = this.f405798f;
            if (ug5Var != null) {
                aVar.i(3, ug5Var.computeSize());
                this.f405798f.writeFields(aVar);
            }
            t56 t56Var = this.f405799g;
            if (t56Var != null) {
                aVar.i(4, t56Var.computeSize());
                this.f405799g.writeFields(aVar);
            }
            zt5 zt5Var = this.f405800h;
            if (zt5Var != null) {
                aVar.i(5, zt5Var.computeSize());
                this.f405800h.writeFields(aVar);
            }
            wf4 wf4Var = this.f405801i;
            if (wf4Var != null) {
                aVar.i(6, wf4Var.computeSize());
                this.f405801i.writeFields(aVar);
            }
            ni4 ni4Var = this.f405802m;
            if (ni4Var != null) {
                aVar.i(7, ni4Var.computeSize());
                this.f405802m.writeFields(aVar);
            }
            tr trVar = this.f405803n;
            if (trVar != null) {
                aVar.i(8, trVar.computeSize());
                this.f405803n.writeFields(aVar);
            }
            a60 a60Var = this.f405804o;
            if (a60Var != null) {
                aVar.i(9, a60Var.computeSize());
                this.f405804o.writeFields(aVar);
            }
            xc xcVar = this.f405805p;
            if (xcVar != null) {
                aVar.i(10, xcVar.computeSize());
                this.f405805p.writeFields(aVar);
            }
            ko koVar = this.f405806q;
            if (koVar != null) {
                aVar.i(11, koVar.computeSize());
                this.f405806q.writeFields(aVar);
            }
            bp3 bp3Var = this.f405807r;
            if (bp3Var != null) {
                aVar.i(12, bp3Var.computeSize());
                this.f405807r.writeFields(aVar);
            }
            ww3 ww3Var = this.f405808s;
            if (ww3Var != null) {
                aVar.i(13, ww3Var.computeSize());
                this.f405808s.writeFields(aVar);
            }
            lk3 lk3Var = this.f405809t;
            if (lk3Var != null) {
                aVar.i(14, lk3Var.computeSize());
                this.f405809t.writeFields(aVar);
            }
            n05 n05Var = this.f405810u;
            if (n05Var != null) {
                aVar.i(15, n05Var.computeSize());
                this.f405810u.writeFields(aVar);
            }
            tq4 tq4Var = this.f405811v;
            if (tq4Var != null) {
                aVar.i(16, tq4Var.computeSize());
                this.f405811v.writeFields(aVar);
            }
            zq3 zq3Var = this.f405812w;
            if (zq3Var != null) {
                aVar.i(17, zq3Var.computeSize());
                this.f405812w.writeFields(aVar);
            }
            ar3 ar3Var = this.f405813x;
            if (ar3Var != null) {
                aVar.i(18, ar3Var.computeSize());
                this.f405813x.writeFields(aVar);
            }
            q66 q66Var = this.f405814y;
            if (q66Var != null) {
                aVar.i(19, q66Var.computeSize());
                this.f405814y.writeFields(aVar);
            }
            c50 c50Var = this.f405815z;
            if (c50Var != null) {
                aVar.i(20, c50Var.computeSize());
                this.f405815z.writeFields(aVar);
            }
            lo loVar = this.A;
            if (loVar != null) {
                aVar.i(21, loVar.computeSize());
                this.A.writeFields(aVar);
            }
            v1 v1Var = this.B;
            if (v1Var != null) {
                aVar.i(22, v1Var.computeSize());
                this.B.writeFields(aVar);
            }
            sm6 sm6Var = this.C;
            if (sm6Var != null) {
                aVar.i(23, sm6Var.computeSize());
                this.C.writeFields(aVar);
            }
            ih5 ih5Var = this.D;
            if (ih5Var != null) {
                aVar.i(24, ih5Var.computeSize());
                this.D.writeFields(aVar);
            }
            on3 on3Var = this.E;
            if (on3Var != null) {
                aVar.i(25, on3Var.computeSize());
                this.E.writeFields(aVar);
            }
            rq4 rq4Var = this.F;
            if (rq4Var != null) {
                aVar.i(26, rq4Var.computeSize());
                this.F.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405796d) + 0;
            g86 g86Var2 = this.f405797e;
            if (g86Var2 != null) {
                iE += gl5.a.i(2, g86Var2.computeSize());
            }
            ug5 ug5Var2 = this.f405798f;
            if (ug5Var2 != null) {
                iE += gl5.a.i(3, ug5Var2.computeSize());
            }
            t56 t56Var2 = this.f405799g;
            if (t56Var2 != null) {
                iE += gl5.a.i(4, t56Var2.computeSize());
            }
            zt5 zt5Var2 = this.f405800h;
            if (zt5Var2 != null) {
                iE += gl5.a.i(5, zt5Var2.computeSize());
            }
            wf4 wf4Var2 = this.f405801i;
            if (wf4Var2 != null) {
                iE += gl5.a.i(6, wf4Var2.computeSize());
            }
            ni4 ni4Var2 = this.f405802m;
            if (ni4Var2 != null) {
                iE += gl5.a.i(7, ni4Var2.computeSize());
            }
            tr trVar2 = this.f405803n;
            if (trVar2 != null) {
                iE += gl5.a.i(8, trVar2.computeSize());
            }
            a60 a60Var2 = this.f405804o;
            if (a60Var2 != null) {
                iE += gl5.a.i(9, a60Var2.computeSize());
            }
            xc xcVar2 = this.f405805p;
            if (xcVar2 != null) {
                iE += gl5.a.i(10, xcVar2.computeSize());
            }
            ko koVar2 = this.f405806q;
            if (koVar2 != null) {
                iE += gl5.a.i(11, koVar2.computeSize());
            }
            bp3 bp3Var2 = this.f405807r;
            if (bp3Var2 != null) {
                iE += gl5.a.i(12, bp3Var2.computeSize());
            }
            ww3 ww3Var2 = this.f405808s;
            if (ww3Var2 != null) {
                iE += gl5.a.i(13, ww3Var2.computeSize());
            }
            lk3 lk3Var2 = this.f405809t;
            if (lk3Var2 != null) {
                iE += gl5.a.i(14, lk3Var2.computeSize());
            }
            n05 n05Var2 = this.f405810u;
            if (n05Var2 != null) {
                iE += gl5.a.i(15, n05Var2.computeSize());
            }
            tq4 tq4Var2 = this.f405811v;
            if (tq4Var2 != null) {
                iE += gl5.a.i(16, tq4Var2.computeSize());
            }
            zq3 zq3Var2 = this.f405812w;
            if (zq3Var2 != null) {
                iE += gl5.a.i(17, zq3Var2.computeSize());
            }
            ar3 ar3Var2 = this.f405813x;
            if (ar3Var2 != null) {
                iE += gl5.a.i(18, ar3Var2.computeSize());
            }
            q66 q66Var2 = this.f405814y;
            if (q66Var2 != null) {
                iE += gl5.a.i(19, q66Var2.computeSize());
            }
            c50 c50Var2 = this.f405815z;
            if (c50Var2 != null) {
                iE += gl5.a.i(20, c50Var2.computeSize());
            }
            lo loVar2 = this.A;
            if (loVar2 != null) {
                iE += gl5.a.i(21, loVar2.computeSize());
            }
            v1 v1Var2 = this.B;
            if (v1Var2 != null) {
                iE += gl5.a.i(22, v1Var2.computeSize());
            }
            sm6 sm6Var2 = this.C;
            if (sm6Var2 != null) {
                iE += gl5.a.i(23, sm6Var2.computeSize());
            }
            ih5 ih5Var2 = this.D;
            if (ih5Var2 != null) {
                iE += gl5.a.i(24, ih5Var2.computeSize());
            }
            on3 on3Var2 = this.E;
            if (on3Var2 != null) {
                iE += gl5.a.i(25, on3Var2.computeSize());
            }
            rq4 rq4Var2 = this.F;
            return rq4Var2 != null ? iE + gl5.a.i(26, rq4Var2.computeSize()) : iE;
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
        nm6 nm6Var = (nm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nm6Var.f405796d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    g86 g86Var3 = new g86();
                    if (bArr != null && bArr.length > 0) {
                        g86Var3.parseFrom(bArr);
                    }
                    nm6Var.f405797e = g86Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ug5 ug5Var3 = new ug5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ug5Var3.parseFrom(bArr2);
                    }
                    nm6Var.f405798f = ug5Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    t56 t56Var3 = new t56();
                    if (bArr3 != null && bArr3.length > 0) {
                        t56Var3.parseFrom(bArr3);
                    }
                    nm6Var.f405799g = t56Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    zt5 zt5Var3 = new zt5();
                    if (bArr4 != null && bArr4.length > 0) {
                        zt5Var3.parseFrom(bArr4);
                    }
                    nm6Var.f405800h = zt5Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    wf4 wf4Var3 = new wf4();
                    if (bArr5 != null && bArr5.length > 0) {
                        wf4Var3.parseFrom(bArr5);
                    }
                    nm6Var.f405801i = wf4Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ni4 ni4Var3 = new ni4();
                    if (bArr6 != null && bArr6.length > 0) {
                        ni4Var3.parseFrom(bArr6);
                    }
                    nm6Var.f405802m = ni4Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    tr trVar3 = new tr();
                    if (bArr7 != null && bArr7.length > 0) {
                        trVar3.parseFrom(bArr7);
                    }
                    nm6Var.f405803n = trVar3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    a60 a60Var3 = new a60();
                    if (bArr8 != null && bArr8.length > 0) {
                        a60Var3.parseFrom(bArr8);
                    }
                    nm6Var.f405804o = a60Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    xc xcVar3 = new xc();
                    if (bArr9 != null && bArr9.length > 0) {
                        xcVar3.parseFrom(bArr9);
                    }
                    nm6Var.f405805p = xcVar3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    ko koVar3 = new ko();
                    if (bArr10 != null && bArr10.length > 0) {
                        koVar3.parseFrom(bArr10);
                    }
                    nm6Var.f405806q = koVar3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    bp3 bp3Var3 = new bp3();
                    if (bArr11 != null && bArr11.length > 0) {
                        bp3Var3.parseFrom(bArr11);
                    }
                    nm6Var.f405807r = bp3Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    ww3 ww3Var3 = new ww3();
                    if (bArr12 != null && bArr12.length > 0) {
                        ww3Var3.parseFrom(bArr12);
                    }
                    nm6Var.f405808s = ww3Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    lk3 lk3Var3 = new lk3();
                    if (bArr13 != null && bArr13.length > 0) {
                        lk3Var3.parseFrom(bArr13);
                    }
                    nm6Var.f405809t = lk3Var3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    n05 n05Var3 = new n05();
                    if (bArr14 != null && bArr14.length > 0) {
                        n05Var3.parseFrom(bArr14);
                    }
                    nm6Var.f405810u = n05Var3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    tq4 tq4Var3 = new tq4();
                    if (bArr15 != null && bArr15.length > 0) {
                        tq4Var3.parseFrom(bArr15);
                    }
                    nm6Var.f405811v = tq4Var3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    zq3 zq3Var3 = new zq3();
                    if (bArr16 != null && bArr16.length > 0) {
                        zq3Var3.parseFrom(bArr16);
                    }
                    nm6Var.f405812w = zq3Var3;
                }
                return 0;
            case 18:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i57 = 0; i57 < size17; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i57);
                    ar3 ar3Var3 = new ar3();
                    if (bArr17 != null && bArr17.length > 0) {
                        ar3Var3.parseFrom(bArr17);
                    }
                    nm6Var.f405813x = ar3Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i58 = 0; i58 < size18; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i58);
                    q66 q66Var3 = new q66();
                    if (bArr18 != null && bArr18.length > 0) {
                        q66Var3.parseFrom(bArr18);
                    }
                    nm6Var.f405814y = q66Var3;
                }
                return 0;
            case 20:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i59 = 0; i59 < size19; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i59);
                    c50 c50Var3 = new c50();
                    if (bArr19 != null && bArr19.length > 0) {
                        c50Var3.parseFrom(bArr19);
                    }
                    nm6Var.f405815z = c50Var3;
                }
                return 0;
            case 21:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i66 = 0; i66 < size20; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i66);
                    lo loVar3 = new lo();
                    if (bArr20 != null && bArr20.length > 0) {
                        loVar3.parseFrom(bArr20);
                    }
                    nm6Var.A = loVar3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i67 = 0; i67 < size21; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i67);
                    v1 v1Var3 = new v1();
                    if (bArr21 != null && bArr21.length > 0) {
                        v1Var3.parseFrom(bArr21);
                    }
                    nm6Var.B = v1Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i68 = 0; i68 < size22; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i68);
                    sm6 sm6Var3 = new sm6();
                    if (bArr22 != null && bArr22.length > 0) {
                        sm6Var3.parseFrom(bArr22);
                    }
                    nm6Var.C = sm6Var3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i69 = 0; i69 < size23; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i69);
                    ih5 ih5Var3 = new ih5();
                    if (bArr23 != null && bArr23.length > 0) {
                        ih5Var3.parseFrom(bArr23);
                    }
                    nm6Var.D = ih5Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i76 = 0; i76 < size24; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i76);
                    on3 on3Var3 = new on3();
                    if (bArr24 != null && bArr24.length > 0) {
                        on3Var3.parseFrom(bArr24);
                    }
                    nm6Var.E = on3Var3;
                }
                return 0;
            case 26:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i77 = 0; i77 < size25; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i77);
                    rq4 rq4Var3 = new rq4();
                    if (bArr25 != null && bArr25.length > 0) {
                        rq4Var3.parseFrom(bArr25);
                    }
                    nm6Var.F = rq4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
