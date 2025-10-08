package wq4;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public class cl extends yf5 {
    public mk A;
    public ki B;
    public td0 C;
    public u86 D;
    public wa E;
    public yj6 F;
    public l50 G;
    public int H;
    public int I;

    /* renamed from: d */
    public ev4 f396511d;

    /* renamed from: e */
    public o8 f396512e;

    /* renamed from: f */
    public al f396513f;

    /* renamed from: g */
    public u15 f396514g;

    /* renamed from: h */
    public vl6 f396515h;

    /* renamed from: i */
    public a5 f396516i;

    /* renamed from: m */
    public y85 f396517m;

    /* renamed from: n */
    public aa4 f396518n;

    /* renamed from: o */
    public bj f396519o;

    /* renamed from: p */
    public z86 f396520p;

    /* renamed from: q */
    public tj f396521q;

    /* renamed from: r */
    public dk f396522r;

    /* renamed from: s */
    public uj f396523s;

    /* renamed from: t */
    public lq0 f396524t;

    /* renamed from: u */
    public pf1 f396525u;

    /* renamed from: v */
    public cv2 f396526v;

    /* renamed from: w */
    public nl f396527w;

    /* renamed from: x */
    public fm f396528x;

    /* renamed from: y */
    public fa5 f396529y;

    /* renamed from: z */
    public c35 f396530z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cl)) {
            return false;
        }
        cl clVar = (cl) fVar;
        return oy0.f.a(this.BaseResponse, clVar.BaseResponse) && oy0.f.a(this.f396511d, clVar.f396511d) && oy0.f.a(this.f396512e, clVar.f396512e) && oy0.f.a(this.f396513f, clVar.f396513f) && oy0.f.a(this.f396514g, clVar.f396514g) && oy0.f.a(this.f396515h, clVar.f396515h) && oy0.f.a(this.f396516i, clVar.f396516i) && oy0.f.a(this.f396517m, clVar.f396517m) && oy0.f.a(this.f396518n, clVar.f396518n) && oy0.f.a(this.f396519o, clVar.f396519o) && oy0.f.a(this.f396520p, clVar.f396520p) && oy0.f.a(this.f396521q, clVar.f396521q) && oy0.f.a(this.f396522r, clVar.f396522r) && oy0.f.a(this.f396523s, clVar.f396523s) && oy0.f.a(this.f396524t, clVar.f396524t) && oy0.f.a(this.f396525u, clVar.f396525u) && oy0.f.a(this.f396526v, clVar.f396526v) && oy0.f.a(this.f396527w, clVar.f396527w) && oy0.f.a(this.f396528x, clVar.f396528x) && oy0.f.a(this.f396529y, clVar.f396529y) && oy0.f.a(this.f396530z, clVar.f396530z) && oy0.f.a(this.A, clVar.A) && oy0.f.a(this.B, clVar.B) && oy0.f.a(this.C, clVar.C) && oy0.f.a(this.D, clVar.D) && oy0.f.a(this.E, clVar.E) && oy0.f.a(this.F, clVar.F) && oy0.f.a(this.G, clVar.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(clVar.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(clVar.I));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            ev4 ev4Var = this.f396511d;
            if (ev4Var != null) {
                aVar.i(2, ev4Var.computeSize());
                this.f396511d.writeFields(aVar);
            }
            o8 o8Var = this.f396512e;
            if (o8Var != null) {
                aVar.i(3, o8Var.computeSize());
                this.f396512e.writeFields(aVar);
            }
            al alVar = this.f396513f;
            if (alVar != null) {
                aVar.i(4, alVar.computeSize());
                this.f396513f.writeFields(aVar);
            }
            u15 u15Var = this.f396514g;
            if (u15Var != null) {
                aVar.i(5, u15Var.computeSize());
                this.f396514g.writeFields(aVar);
            }
            vl6 vl6Var = this.f396515h;
            if (vl6Var != null) {
                aVar.i(6, vl6Var.computeSize());
                this.f396515h.writeFields(aVar);
            }
            a5 a5Var = this.f396516i;
            if (a5Var != null) {
                aVar.i(7, a5Var.computeSize());
                this.f396516i.writeFields(aVar);
            }
            y85 y85Var = this.f396517m;
            if (y85Var != null) {
                aVar.i(8, y85Var.computeSize());
                this.f396517m.writeFields(aVar);
            }
            aa4 aa4Var = this.f396518n;
            if (aa4Var != null) {
                aVar.i(9, aa4Var.computeSize());
                this.f396518n.writeFields(aVar);
            }
            bj bjVar = this.f396519o;
            if (bjVar != null) {
                aVar.i(10, bjVar.computeSize());
                this.f396519o.writeFields(aVar);
            }
            z86 z86Var = this.f396520p;
            if (z86Var != null) {
                aVar.i(11, z86Var.computeSize());
                this.f396520p.writeFields(aVar);
            }
            tj tjVar = this.f396521q;
            if (tjVar != null) {
                aVar.i(12, tjVar.computeSize());
                this.f396521q.writeFields(aVar);
            }
            dk dkVar = this.f396522r;
            if (dkVar != null) {
                aVar.i(13, dkVar.computeSize());
                this.f396522r.writeFields(aVar);
            }
            uj ujVar = this.f396523s;
            if (ujVar != null) {
                aVar.i(14, ujVar.computeSize());
                this.f396523s.writeFields(aVar);
            }
            lq0 lq0Var = this.f396524t;
            if (lq0Var != null) {
                aVar.i(15, lq0Var.computeSize());
                this.f396524t.writeFields(aVar);
            }
            pf1 pf1Var = this.f396525u;
            if (pf1Var != null) {
                aVar.i(16, pf1Var.computeSize());
                this.f396525u.writeFields(aVar);
            }
            cv2 cv2Var = this.f396526v;
            if (cv2Var != null) {
                aVar.i(17, cv2Var.computeSize());
                this.f396526v.writeFields(aVar);
            }
            nl nlVar = this.f396527w;
            if (nlVar != null) {
                aVar.i(18, nlVar.computeSize());
                this.f396527w.writeFields(aVar);
            }
            fm fmVar = this.f396528x;
            if (fmVar != null) {
                aVar.i(21, fmVar.computeSize());
                this.f396528x.writeFields(aVar);
            }
            fa5 fa5Var = this.f396529y;
            if (fa5Var != null) {
                aVar.i(22, fa5Var.computeSize());
                this.f396529y.writeFields(aVar);
            }
            c35 c35Var = this.f396530z;
            if (c35Var != null) {
                aVar.i(23, c35Var.computeSize());
                this.f396530z.writeFields(aVar);
            }
            mk mkVar = this.A;
            if (mkVar != null) {
                aVar.i(24, mkVar.computeSize());
                this.A.writeFields(aVar);
            }
            ki kiVar = this.B;
            if (kiVar != null) {
                aVar.i(25, kiVar.computeSize());
                this.B.writeFields(aVar);
            }
            td0 td0Var = this.C;
            if (td0Var != null) {
                aVar.i(26, td0Var.computeSize());
                this.C.writeFields(aVar);
            }
            u86 u86Var = this.D;
            if (u86Var != null) {
                aVar.i(27, u86Var.computeSize());
                this.D.writeFields(aVar);
            }
            wa waVar = this.E;
            if (waVar != null) {
                aVar.i(28, waVar.computeSize());
                this.E.writeFields(aVar);
            }
            yj6 yj6Var = this.F;
            if (yj6Var != null) {
                aVar.i(29, yj6Var.computeSize());
                this.F.writeFields(aVar);
            }
            l50 l50Var = this.G;
            if (l50Var != null) {
                aVar.i(30, l50Var.computeSize());
                this.G.writeFields(aVar);
            }
            aVar.e(31, this.H);
            aVar.e(32, this.I);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            ev4 ev4Var2 = this.f396511d;
            if (ev4Var2 != null) {
                i17 += gl5.a.i(2, ev4Var2.computeSize());
            }
            o8 o8Var2 = this.f396512e;
            if (o8Var2 != null) {
                i17 += gl5.a.i(3, o8Var2.computeSize());
            }
            al alVar2 = this.f396513f;
            if (alVar2 != null) {
                i17 += gl5.a.i(4, alVar2.computeSize());
            }
            u15 u15Var2 = this.f396514g;
            if (u15Var2 != null) {
                i17 += gl5.a.i(5, u15Var2.computeSize());
            }
            vl6 vl6Var2 = this.f396515h;
            if (vl6Var2 != null) {
                i17 += gl5.a.i(6, vl6Var2.computeSize());
            }
            a5 a5Var2 = this.f396516i;
            if (a5Var2 != null) {
                i17 += gl5.a.i(7, a5Var2.computeSize());
            }
            y85 y85Var2 = this.f396517m;
            if (y85Var2 != null) {
                i17 += gl5.a.i(8, y85Var2.computeSize());
            }
            aa4 aa4Var2 = this.f396518n;
            if (aa4Var2 != null) {
                i17 += gl5.a.i(9, aa4Var2.computeSize());
            }
            bj bjVar2 = this.f396519o;
            if (bjVar2 != null) {
                i17 += gl5.a.i(10, bjVar2.computeSize());
            }
            z86 z86Var2 = this.f396520p;
            if (z86Var2 != null) {
                i17 += gl5.a.i(11, z86Var2.computeSize());
            }
            tj tjVar2 = this.f396521q;
            if (tjVar2 != null) {
                i17 += gl5.a.i(12, tjVar2.computeSize());
            }
            dk dkVar2 = this.f396522r;
            if (dkVar2 != null) {
                i17 += gl5.a.i(13, dkVar2.computeSize());
            }
            uj ujVar2 = this.f396523s;
            if (ujVar2 != null) {
                i17 += gl5.a.i(14, ujVar2.computeSize());
            }
            lq0 lq0Var2 = this.f396524t;
            if (lq0Var2 != null) {
                i17 += gl5.a.i(15, lq0Var2.computeSize());
            }
            pf1 pf1Var2 = this.f396525u;
            if (pf1Var2 != null) {
                i17 += gl5.a.i(16, pf1Var2.computeSize());
            }
            cv2 cv2Var2 = this.f396526v;
            if (cv2Var2 != null) {
                i17 += gl5.a.i(17, cv2Var2.computeSize());
            }
            nl nlVar2 = this.f396527w;
            if (nlVar2 != null) {
                i17 += gl5.a.i(18, nlVar2.computeSize());
            }
            fm fmVar2 = this.f396528x;
            if (fmVar2 != null) {
                i17 += gl5.a.i(21, fmVar2.computeSize());
            }
            fa5 fa5Var2 = this.f396529y;
            if (fa5Var2 != null) {
                i17 += gl5.a.i(22, fa5Var2.computeSize());
            }
            c35 c35Var2 = this.f396530z;
            if (c35Var2 != null) {
                i17 += gl5.a.i(23, c35Var2.computeSize());
            }
            mk mkVar2 = this.A;
            if (mkVar2 != null) {
                i17 += gl5.a.i(24, mkVar2.computeSize());
            }
            ki kiVar2 = this.B;
            if (kiVar2 != null) {
                i17 += gl5.a.i(25, kiVar2.computeSize());
            }
            td0 td0Var2 = this.C;
            if (td0Var2 != null) {
                i17 += gl5.a.i(26, td0Var2.computeSize());
            }
            u86 u86Var2 = this.D;
            if (u86Var2 != null) {
                i17 += gl5.a.i(27, u86Var2.computeSize());
            }
            wa waVar2 = this.E;
            if (waVar2 != null) {
                i17 += gl5.a.i(28, waVar2.computeSize());
            }
            yj6 yj6Var2 = this.F;
            if (yj6Var2 != null) {
                i17 += gl5.a.i(29, yj6Var2.computeSize());
            }
            l50 l50Var2 = this.G;
            if (l50Var2 != null) {
                i17 += gl5.a.i(30, l50Var2.computeSize());
            }
            return i17 + gl5.a.e(31, this.H) + gl5.a.e(32, this.I);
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
        cl clVar = (cl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    clVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ev4 ev4Var3 = new ev4();
                    if (bArr2 != null && bArr2.length > 0) {
                        ev4Var3.parseFrom(bArr2);
                    }
                    clVar.f396511d = ev4Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    o8 o8Var3 = new o8();
                    if (bArr3 != null && bArr3.length > 0) {
                        o8Var3.parseFrom(bArr3);
                    }
                    clVar.f396512e = o8Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    al alVar3 = new al();
                    if (bArr4 != null && bArr4.length > 0) {
                        alVar3.parseFrom(bArr4);
                    }
                    clVar.f396513f = alVar3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    u15 u15Var3 = new u15();
                    if (bArr5 != null && bArr5.length > 0) {
                        u15Var3.parseFrom(bArr5);
                    }
                    clVar.f396514g = u15Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    vl6 vl6Var3 = new vl6();
                    if (bArr6 != null && bArr6.length > 0) {
                        vl6Var3.parseFrom(bArr6);
                    }
                    clVar.f396515h = vl6Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    a5 a5Var3 = new a5();
                    if (bArr7 != null && bArr7.length > 0) {
                        a5Var3.parseFrom(bArr7);
                    }
                    clVar.f396516i = a5Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    y85 y85Var3 = new y85();
                    if (bArr8 != null && bArr8.length > 0) {
                        y85Var3.parseFrom(bArr8);
                    }
                    clVar.f396517m = y85Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    aa4 aa4Var3 = new aa4();
                    if (bArr9 != null && bArr9.length > 0) {
                        aa4Var3.parseFrom(bArr9);
                    }
                    clVar.f396518n = aa4Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    bj bjVar3 = new bj();
                    if (bArr10 != null && bArr10.length > 0) {
                        bjVar3.parseFrom(bArr10);
                    }
                    clVar.f396519o = bjVar3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    z86 z86Var3 = new z86();
                    if (bArr11 != null && bArr11.length > 0) {
                        z86Var3.parseFrom(bArr11);
                    }
                    clVar.f396520p = z86Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    tj tjVar3 = new tj();
                    if (bArr12 != null && bArr12.length > 0) {
                        tjVar3.parseFrom(bArr12);
                    }
                    clVar.f396521q = tjVar3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    dk dkVar3 = new dk();
                    if (bArr13 != null && bArr13.length > 0) {
                        dkVar3.parseFrom(bArr13);
                    }
                    clVar.f396522r = dkVar3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    uj ujVar3 = new uj();
                    if (bArr14 != null && bArr14.length > 0) {
                        ujVar3.parseFrom(bArr14);
                    }
                    clVar.f396523s = ujVar3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    lq0 lq0Var3 = new lq0();
                    if (bArr15 != null && bArr15.length > 0) {
                        lq0Var3.parseFrom(bArr15);
                    }
                    clVar.f396524t = lq0Var3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    pf1 pf1Var3 = new pf1();
                    if (bArr16 != null && bArr16.length > 0) {
                        pf1Var3.parseFrom(bArr16);
                    }
                    clVar.f396525u = pf1Var3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                    cv2 cv2Var3 = new cv2();
                    if (bArr17 != null && bArr17.length > 0) {
                        cv2Var3.parseFrom(bArr17);
                    }
                    clVar.f396526v = cv2Var3;
                }
                return 0;
            case 18:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i59);
                    nl nlVar3 = new nl();
                    if (bArr18 != null && bArr18.length > 0) {
                        nlVar3.parseFrom(bArr18);
                    }
                    clVar.f396527w = nlVar3;
                }
                return 0;
            case 19:
            case 20:
            default:
                return -1;
            case 21:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i66);
                    fm fmVar3 = new fm();
                    if (bArr19 != null && bArr19.length > 0) {
                        fmVar3.parseFrom(bArr19);
                    }
                    clVar.f396528x = fmVar3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i67 = 0; i67 < size20; i67++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i67);
                    fa5 fa5Var3 = new fa5();
                    if (bArr20 != null && bArr20.length > 0) {
                        fa5Var3.parseFrom(bArr20);
                    }
                    clVar.f396529y = fa5Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i68 = 0; i68 < size21; i68++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i68);
                    c35 c35Var3 = new c35();
                    if (bArr21 != null && bArr21.length > 0) {
                        c35Var3.parseFrom(bArr21);
                    }
                    clVar.f396530z = c35Var3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i69 = 0; i69 < size22; i69++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i69);
                    mk mkVar3 = new mk();
                    if (bArr22 != null && bArr22.length > 0) {
                        mkVar3.parseFrom(bArr22);
                    }
                    clVar.A = mkVar3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i76 = 0; i76 < size23; i76++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i76);
                    ki kiVar3 = new ki();
                    if (bArr23 != null && bArr23.length > 0) {
                        kiVar3.parseFrom(bArr23);
                    }
                    clVar.B = kiVar3;
                }
                return 0;
            case 26:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i77 = 0; i77 < size24; i77++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i77);
                    td0 td0Var3 = new td0();
                    if (bArr24 != null && bArr24.length > 0) {
                        td0Var3.parseFrom(bArr24);
                    }
                    clVar.C = td0Var3;
                }
                return 0;
            case 27:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i78 = 0; i78 < size25; i78++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i78);
                    u86 u86Var3 = new u86();
                    if (bArr25 != null && bArr25.length > 0) {
                        u86Var3.parseFrom(bArr25);
                    }
                    clVar.D = u86Var3;
                }
                return 0;
            case 28:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i79 = 0; i79 < size26; i79++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i79);
                    wa waVar3 = new wa();
                    if (bArr26 != null && bArr26.length > 0) {
                        waVar3.parseFrom(bArr26);
                    }
                    clVar.E = waVar3;
                }
                return 0;
            case 29:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i86 = 0; i86 < size27; i86++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i86);
                    yj6 yj6Var3 = new yj6();
                    if (bArr27 != null && bArr27.length > 0) {
                        yj6Var3.parseFrom(bArr27);
                    }
                    clVar.F = yj6Var3;
                }
                return 0;
            case 30:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i87 = 0; i87 < size28; i87++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i87);
                    l50 l50Var3 = new l50();
                    if (bArr28 != null && bArr28.length > 0) {
                        l50Var3.parseFrom(bArr28);
                    }
                    clVar.G = l50Var3;
                }
                return 0;
            case 31:
                clVar.H = aVar3.g(iIntValue);
                return 0;
            case 32:
                clVar.I = aVar3.g(iIntValue);
                return 0;
        }
    }
}
