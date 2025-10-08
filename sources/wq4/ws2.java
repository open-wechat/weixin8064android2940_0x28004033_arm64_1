package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ws2 extends yf5 {
    public yi2 A;
    public xs2 B;
    public jj2 C;
    public eb2 D;
    public a92 E;
    public int F;
    public dt2 G;
    public iy0 H;
    public nv1 I;

    /* renamed from: J */
    public kt2 f413679J;
    public FinderJumpInfo K;

    /* renamed from: d */
    public FinderContact f413680d;

    /* renamed from: e */
    public kc2 f413681e;

    /* renamed from: f */
    public int f413682f;

    /* renamed from: g */
    public int f413683g;

    /* renamed from: i */
    public int f413685i;

    /* renamed from: m */
    public int f413686m;

    /* renamed from: n */
    public String f413687n;

    /* renamed from: o */
    public nr0 f413688o;

    /* renamed from: q */
    public sv1 f413690q;

    /* renamed from: r */
    public va1 f413691r;

    /* renamed from: s */
    public r61 f413692s;

    /* renamed from: t */
    public s72 f413693t;

    /* renamed from: u */
    public int f413694u;

    /* renamed from: v */
    public r61 f413695v;

    /* renamed from: w */
    public ls0 f413696w;

    /* renamed from: x */
    public qf2 f413697x;

    /* renamed from: y */
    public FinderJumpInfo f413698y;

    /* renamed from: z */
    public ft2 f413699z;

    /* renamed from: h */
    public final LinkedList f413684h = new LinkedList();

    /* renamed from: p */
    public final LinkedList f413689p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ws2)) {
            return false;
        }
        ws2 ws2Var = (ws2) fVar;
        return oy0.f.a(this.BaseResponse, ws2Var.BaseResponse) && oy0.f.a(this.f413680d, ws2Var.f413680d) && oy0.f.a(this.f413681e, ws2Var.f413681e) && oy0.f.a(Integer.valueOf(this.f413682f), Integer.valueOf(ws2Var.f413682f)) && oy0.f.a(Integer.valueOf(this.f413683g), Integer.valueOf(ws2Var.f413683g)) && oy0.f.a(this.f413684h, ws2Var.f413684h) && oy0.f.a(Integer.valueOf(this.f413685i), Integer.valueOf(ws2Var.f413685i)) && oy0.f.a(Integer.valueOf(this.f413686m), Integer.valueOf(ws2Var.f413686m)) && oy0.f.a(this.f413687n, ws2Var.f413687n) && oy0.f.a(this.f413688o, ws2Var.f413688o) && oy0.f.a(this.f413689p, ws2Var.f413689p) && oy0.f.a(this.f413690q, ws2Var.f413690q) && oy0.f.a(this.f413691r, ws2Var.f413691r) && oy0.f.a(this.f413692s, ws2Var.f413692s) && oy0.f.a(this.f413693t, ws2Var.f413693t) && oy0.f.a(Integer.valueOf(this.f413694u), Integer.valueOf(ws2Var.f413694u)) && oy0.f.a(this.f413695v, ws2Var.f413695v) && oy0.f.a(this.f413696w, ws2Var.f413696w) && oy0.f.a(this.f413697x, ws2Var.f413697x) && oy0.f.a(this.f413698y, ws2Var.f413698y) && oy0.f.a(this.f413699z, ws2Var.f413699z) && oy0.f.a(this.A, ws2Var.A) && oy0.f.a(this.B, ws2Var.B) && oy0.f.a(this.C, ws2Var.C) && oy0.f.a(this.D, ws2Var.D) && oy0.f.a(this.E, ws2Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(ws2Var.F)) && oy0.f.a(this.G, ws2Var.G) && oy0.f.a(this.H, ws2Var.H) && oy0.f.a(this.I, ws2Var.I) && oy0.f.a(this.f413679J, ws2Var.f413679J) && oy0.f.a(this.K, ws2Var.K);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413689p;
        LinkedList linkedList2 = this.f413684h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            FinderContact finderContact = this.f413680d;
            if (finderContact != null) {
                aVar.i(2, finderContact.computeSize());
                this.f413680d.writeFields(aVar);
            }
            kc2 kc2Var = this.f413681e;
            if (kc2Var != null) {
                aVar.i(3, kc2Var.computeSize());
                this.f413681e.writeFields(aVar);
            }
            aVar.e(4, this.f413682f);
            aVar.e(5, this.f413683g);
            aVar.g(6, 1, linkedList2);
            aVar.e(7, this.f413685i);
            aVar.e(8, this.f413686m);
            String str = this.f413687n;
            if (str != null) {
                aVar.j(9, str);
            }
            nr0 nr0Var = this.f413688o;
            if (nr0Var != null) {
                aVar.i(10, nr0Var.computeSize());
                this.f413688o.writeFields(aVar);
            }
            aVar.g(11, 8, linkedList);
            sv1 sv1Var = this.f413690q;
            if (sv1Var != null) {
                aVar.i(12, sv1Var.computeSize());
                this.f413690q.writeFields(aVar);
            }
            va1 va1Var = this.f413691r;
            if (va1Var != null) {
                aVar.i(13, va1Var.computeSize());
                this.f413691r.writeFields(aVar);
            }
            r61 r61Var = this.f413692s;
            if (r61Var != null) {
                aVar.i(14, r61Var.computeSize());
                this.f413692s.writeFields(aVar);
            }
            s72 s72Var = this.f413693t;
            if (s72Var != null) {
                aVar.i(15, s72Var.computeSize());
                this.f413693t.writeFields(aVar);
            }
            aVar.e(16, this.f413694u);
            r61 r61Var2 = this.f413695v;
            if (r61Var2 != null) {
                aVar.i(17, r61Var2.computeSize());
                this.f413695v.writeFields(aVar);
            }
            ls0 ls0Var = this.f413696w;
            if (ls0Var != null) {
                aVar.i(18, ls0Var.computeSize());
                this.f413696w.writeFields(aVar);
            }
            qf2 qf2Var = this.f413697x;
            if (qf2Var != null) {
                aVar.i(19, qf2Var.computeSize());
                this.f413697x.writeFields(aVar);
            }
            FinderJumpInfo finderJumpInfo = this.f413698y;
            if (finderJumpInfo != null) {
                aVar.i(20, finderJumpInfo.computeSize());
                this.f413698y.writeFields(aVar);
            }
            ft2 ft2Var = this.f413699z;
            if (ft2Var != null) {
                aVar.i(21, ft2Var.computeSize());
                this.f413699z.writeFields(aVar);
            }
            yi2 yi2Var = this.A;
            if (yi2Var != null) {
                aVar.i(22, yi2Var.computeSize());
                this.A.writeFields(aVar);
            }
            xs2 xs2Var = this.B;
            if (xs2Var != null) {
                aVar.i(23, xs2Var.computeSize());
                this.B.writeFields(aVar);
            }
            jj2 jj2Var = this.C;
            if (jj2Var != null) {
                aVar.i(24, jj2Var.computeSize());
                this.C.writeFields(aVar);
            }
            eb2 eb2Var = this.D;
            if (eb2Var != null) {
                aVar.i(25, eb2Var.computeSize());
                this.D.writeFields(aVar);
            }
            a92 a92Var = this.E;
            if (a92Var != null) {
                aVar.i(26, a92Var.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.e(28, this.F);
            dt2 dt2Var = this.G;
            if (dt2Var != null) {
                aVar.i(30, dt2Var.computeSize());
                this.G.writeFields(aVar);
            }
            iy0 iy0Var = this.H;
            if (iy0Var != null) {
                aVar.i(31, iy0Var.computeSize());
                this.H.writeFields(aVar);
            }
            nv1 nv1Var = this.I;
            if (nv1Var != null) {
                aVar.i(32, nv1Var.computeSize());
                this.I.writeFields(aVar);
            }
            kt2 kt2Var = this.f413679J;
            if (kt2Var != null) {
                aVar.i(33, kt2Var.computeSize());
                this.f413679J.writeFields(aVar);
            }
            FinderJumpInfo finderJumpInfo2 = this.K;
            if (finderJumpInfo2 != null) {
                aVar.i(34, finderJumpInfo2.computeSize());
                this.K.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            FinderContact finderContact2 = this.f413680d;
            if (finderContact2 != null) {
                i17 += gl5.a.i(2, finderContact2.computeSize());
            }
            kc2 kc2Var2 = this.f413681e;
            if (kc2Var2 != null) {
                i17 += gl5.a.i(3, kc2Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f413682f) + gl5.a.e(5, this.f413683g) + gl5.a.g(6, 1, linkedList2) + gl5.a.e(7, this.f413685i) + gl5.a.e(8, this.f413686m);
            String str2 = this.f413687n;
            if (str2 != null) {
                iE += gl5.a.j(9, str2);
            }
            nr0 nr0Var2 = this.f413688o;
            if (nr0Var2 != null) {
                iE += gl5.a.i(10, nr0Var2.computeSize());
            }
            int iG = iE + gl5.a.g(11, 8, linkedList);
            sv1 sv1Var2 = this.f413690q;
            if (sv1Var2 != null) {
                iG += gl5.a.i(12, sv1Var2.computeSize());
            }
            va1 va1Var2 = this.f413691r;
            if (va1Var2 != null) {
                iG += gl5.a.i(13, va1Var2.computeSize());
            }
            r61 r61Var3 = this.f413692s;
            if (r61Var3 != null) {
                iG += gl5.a.i(14, r61Var3.computeSize());
            }
            s72 s72Var2 = this.f413693t;
            if (s72Var2 != null) {
                iG += gl5.a.i(15, s72Var2.computeSize());
            }
            int iE2 = iG + gl5.a.e(16, this.f413694u);
            r61 r61Var4 = this.f413695v;
            if (r61Var4 != null) {
                iE2 += gl5.a.i(17, r61Var4.computeSize());
            }
            ls0 ls0Var2 = this.f413696w;
            if (ls0Var2 != null) {
                iE2 += gl5.a.i(18, ls0Var2.computeSize());
            }
            qf2 qf2Var2 = this.f413697x;
            if (qf2Var2 != null) {
                iE2 += gl5.a.i(19, qf2Var2.computeSize());
            }
            FinderJumpInfo finderJumpInfo3 = this.f413698y;
            if (finderJumpInfo3 != null) {
                iE2 += gl5.a.i(20, finderJumpInfo3.computeSize());
            }
            ft2 ft2Var2 = this.f413699z;
            if (ft2Var2 != null) {
                iE2 += gl5.a.i(21, ft2Var2.computeSize());
            }
            yi2 yi2Var2 = this.A;
            if (yi2Var2 != null) {
                iE2 += gl5.a.i(22, yi2Var2.computeSize());
            }
            xs2 xs2Var2 = this.B;
            if (xs2Var2 != null) {
                iE2 += gl5.a.i(23, xs2Var2.computeSize());
            }
            jj2 jj2Var2 = this.C;
            if (jj2Var2 != null) {
                iE2 += gl5.a.i(24, jj2Var2.computeSize());
            }
            eb2 eb2Var2 = this.D;
            if (eb2Var2 != null) {
                iE2 += gl5.a.i(25, eb2Var2.computeSize());
            }
            a92 a92Var2 = this.E;
            if (a92Var2 != null) {
                iE2 += gl5.a.i(26, a92Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(28, this.F);
            dt2 dt2Var2 = this.G;
            if (dt2Var2 != null) {
                iE3 += gl5.a.i(30, dt2Var2.computeSize());
            }
            iy0 iy0Var2 = this.H;
            if (iy0Var2 != null) {
                iE3 += gl5.a.i(31, iy0Var2.computeSize());
            }
            nv1 nv1Var2 = this.I;
            if (nv1Var2 != null) {
                iE3 += gl5.a.i(32, nv1Var2.computeSize());
            }
            kt2 kt2Var2 = this.f413679J;
            if (kt2Var2 != null) {
                iE3 += gl5.a.i(33, kt2Var2.computeSize());
            }
            FinderJumpInfo finderJumpInfo4 = this.K;
            return finderJumpInfo4 != null ? iE3 + gl5.a.i(34, finderJumpInfo4.computeSize()) : iE3;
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
        ws2 ws2Var = (ws2) objArr[1];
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
                    ws2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    FinderContact finderContact3 = new FinderContact();
                    if (bArr3 != null && bArr3.length > 0) {
                        finderContact3.parseFrom(bArr3);
                    }
                    ws2Var.f413680d = finderContact3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    kc2 kc2Var3 = new kc2();
                    if (bArr4 != null && bArr4.length > 0) {
                        kc2Var3.parseFrom(bArr4);
                    }
                    ws2Var.f413681e = kc2Var3;
                }
                return 0;
            case 4:
                ws2Var.f413682f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ws2Var.f413683g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ws2Var.f413684h.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                ws2Var.f413685i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ws2Var.f413686m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ws2Var.f413687n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    nr0 nr0Var3 = new nr0();
                    if (bArr5 != null && bArr5.length > 0) {
                        nr0Var3.parseFrom(bArr5);
                    }
                    ws2Var.f413688o = nr0Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    sw0 sw0Var = new sw0();
                    if (bArr6 != null && bArr6.length > 0) {
                        sw0Var.parseFrom(bArr6);
                    }
                    ws2Var.f413689p.add(sw0Var);
                }
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    sv1 sv1Var3 = new sv1();
                    if (bArr7 != null && bArr7.length > 0) {
                        sv1Var3.parseFrom(bArr7);
                    }
                    ws2Var.f413690q = sv1Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    va1 va1Var3 = new va1();
                    if (bArr8 != null && bArr8.length > 0) {
                        va1Var3.parseFrom(bArr8);
                    }
                    ws2Var.f413691r = va1Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    r61 r61Var5 = new r61();
                    if (bArr9 != null && bArr9.length > 0) {
                        r61Var5.parseFrom(bArr9);
                    }
                    ws2Var.f413692s = r61Var5;
                }
                return 0;
            case 15:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    s72 s72Var3 = new s72();
                    if (bArr10 != null && bArr10.length > 0) {
                        s72Var3.parseFrom(bArr10);
                    }
                    ws2Var.f413693t = s72Var3;
                }
                return 0;
            case 16:
                ws2Var.f413694u = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    r61 r61Var6 = new r61();
                    if (bArr11 != null && bArr11.length > 0) {
                        r61Var6.parseFrom(bArr11);
                    }
                    ws2Var.f413695v = r61Var6;
                }
                return 0;
            case 18:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    ls0 ls0Var3 = new ls0();
                    if (bArr12 != null && bArr12.length > 0) {
                        ls0Var3.parseFrom(bArr12);
                    }
                    ws2Var.f413696w = ls0Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    qf2 qf2Var3 = new qf2();
                    if (bArr13 != null && bArr13.length > 0) {
                        qf2Var3.parseFrom(bArr13);
                    }
                    ws2Var.f413697x = qf2Var3;
                }
                return 0;
            case 20:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    FinderJumpInfo finderJumpInfo5 = new FinderJumpInfo();
                    if (bArr14 != null && bArr14.length > 0) {
                        finderJumpInfo5.parseFrom(bArr14);
                    }
                    ws2Var.f413698y = finderJumpInfo5;
                }
                return 0;
            case 21:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    ft2 ft2Var3 = new ft2();
                    if (bArr15 != null && bArr15.length > 0) {
                        ft2Var3.parseFrom(bArr15);
                    }
                    ws2Var.f413699z = ft2Var3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    yi2 yi2Var3 = new yi2();
                    if (bArr16 != null && bArr16.length > 0) {
                        yi2Var3.parseFrom(bArr16);
                    }
                    ws2Var.A = yi2Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ16.get(i57);
                    xs2 xs2Var3 = new xs2();
                    if (bArr17 != null && bArr17.length > 0) {
                        xs2Var3.parseFrom(bArr17);
                    }
                    ws2Var.B = xs2Var3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ17.get(i58);
                    jj2 jj2Var3 = new jj2();
                    if (bArr18 != null && bArr18.length > 0) {
                        jj2Var3.parseFrom(bArr18);
                    }
                    ws2Var.C = jj2Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ18.get(i59);
                    eb2 eb2Var3 = new eb2();
                    if (bArr19 != null && bArr19.length > 0) {
                        eb2Var3.parseFrom(bArr19);
                    }
                    ws2Var.D = eb2Var3;
                }
                return 0;
            case 26:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ19.get(i66);
                    a92 a92Var3 = new a92();
                    if (bArr20 != null && bArr20.length > 0) {
                        a92Var3.parseFrom(bArr20);
                    }
                    ws2Var.E = a92Var3;
                }
                return 0;
            case 27:
            case 29:
            default:
                return -1;
            case 28:
                ws2Var.F = aVar3.g(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i67 = 0; i67 < size20; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ20.get(i67);
                    dt2 dt2Var3 = new dt2();
                    if (bArr21 != null && bArr21.length > 0) {
                        dt2Var3.parseFrom(bArr21);
                    }
                    ws2Var.G = dt2Var3;
                }
                return 0;
            case 31:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i68 = 0; i68 < size21; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ21.get(i68);
                    iy0 iy0Var3 = new iy0();
                    if (bArr22 != null && bArr22.length > 0) {
                        iy0Var3.parseFrom(bArr22);
                    }
                    ws2Var.H = iy0Var3;
                }
                return 0;
            case 32:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i69 = 0; i69 < size22; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ22.get(i69);
                    nv1 nv1Var3 = new nv1();
                    if (bArr23 != null && bArr23.length > 0) {
                        nv1Var3.parseFrom(bArr23);
                    }
                    ws2Var.I = nv1Var3;
                }
                return 0;
            case 33:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i76 = 0; i76 < size23; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ23.get(i76);
                    kt2 kt2Var3 = new kt2();
                    if (bArr24 != null && bArr24.length > 0) {
                        kt2Var3.parseFrom(bArr24);
                    }
                    ws2Var.f413679J = kt2Var3;
                }
                return 0;
            case 34:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i77 = 0; i77 < size24; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ24.get(i77);
                    FinderJumpInfo finderJumpInfo6 = new FinderJumpInfo();
                    if (bArr25 != null && bArr25.length > 0) {
                        finderJumpInfo6.parseFrom(bArr25);
                    }
                    ws2Var.K = finderJumpInfo6;
                }
                return 0;
        }
    }
}
