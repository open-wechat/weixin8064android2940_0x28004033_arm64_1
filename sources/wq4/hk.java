package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class hk extends yf5 {
    public h17 A;
    public int B;
    public int C;

    /* renamed from: d */
    public hh f400830d;

    /* renamed from: e */
    public fi f400831e;

    /* renamed from: f */
    public sj f400832f;

    /* renamed from: g */
    public hi f400833g;

    /* renamed from: h */
    public sj f400834h;

    /* renamed from: i */
    public wk f400835i;

    /* renamed from: m */
    public int f400836m;

    /* renamed from: o */
    public int f400838o;

    /* renamed from: p */
    public s15 f400839p;

    /* renamed from: q */
    public String f400840q;

    /* renamed from: r */
    public fl f400841r;

    /* renamed from: s */
    public kl f400842s;

    /* renamed from: t */
    public int f400843t;

    /* renamed from: v */
    public boolean f400845v;

    /* renamed from: w */
    public v15 f400846w;

    /* renamed from: x */
    public vj f400847x;

    /* renamed from: y */
    public pv1 f400848y;

    /* renamed from: z */
    public String f400849z;

    /* renamed from: n */
    public final LinkedList f400837n = new LinkedList();

    /* renamed from: u */
    public final LinkedList f400844u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hk)) {
            return false;
        }
        hk hkVar = (hk) fVar;
        return oy0.f.a(this.BaseResponse, hkVar.BaseResponse) && oy0.f.a(this.f400830d, hkVar.f400830d) && oy0.f.a(this.f400831e, hkVar.f400831e) && oy0.f.a(this.f400832f, hkVar.f400832f) && oy0.f.a(this.f400833g, hkVar.f400833g) && oy0.f.a(this.f400834h, hkVar.f400834h) && oy0.f.a(this.f400835i, hkVar.f400835i) && oy0.f.a(Integer.valueOf(this.f400836m), Integer.valueOf(hkVar.f400836m)) && oy0.f.a(this.f400837n, hkVar.f400837n) && oy0.f.a(Integer.valueOf(this.f400838o), Integer.valueOf(hkVar.f400838o)) && oy0.f.a(this.f400839p, hkVar.f400839p) && oy0.f.a(this.f400840q, hkVar.f400840q) && oy0.f.a(this.f400841r, hkVar.f400841r) && oy0.f.a(this.f400842s, hkVar.f400842s) && oy0.f.a(Integer.valueOf(this.f400843t), Integer.valueOf(hkVar.f400843t)) && oy0.f.a(this.f400844u, hkVar.f400844u) && oy0.f.a(Boolean.valueOf(this.f400845v), Boolean.valueOf(hkVar.f400845v)) && oy0.f.a(this.f400846w, hkVar.f400846w) && oy0.f.a(this.f400847x, hkVar.f400847x) && oy0.f.a(this.f400848y, hkVar.f400848y) && oy0.f.a(this.f400849z, hkVar.f400849z) && oy0.f.a(this.A, hkVar.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(hkVar.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(hkVar.C));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400844u;
        LinkedList linkedList2 = this.f400837n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            hh hhVar = this.f400830d;
            if (hhVar != null) {
                aVar.i(2, hhVar.computeSize());
                this.f400830d.writeFields(aVar);
            }
            fi fiVar = this.f400831e;
            if (fiVar != null) {
                aVar.i(3, fiVar.computeSize());
                this.f400831e.writeFields(aVar);
            }
            sj sjVar = this.f400832f;
            if (sjVar != null) {
                aVar.i(4, sjVar.computeSize());
                this.f400832f.writeFields(aVar);
            }
            hi hiVar = this.f400833g;
            if (hiVar != null) {
                aVar.i(5, hiVar.computeSize());
                this.f400833g.writeFields(aVar);
            }
            sj sjVar2 = this.f400834h;
            if (sjVar2 != null) {
                aVar.i(6, sjVar2.computeSize());
                this.f400834h.writeFields(aVar);
            }
            wk wkVar = this.f400835i;
            if (wkVar != null) {
                aVar.i(7, wkVar.computeSize());
                this.f400835i.writeFields(aVar);
            }
            aVar.e(8, this.f400836m);
            aVar.g(9, 8, linkedList2);
            aVar.e(10, this.f400838o);
            s15 s15Var = this.f400839p;
            if (s15Var != null) {
                aVar.i(11, s15Var.computeSize());
                this.f400839p.writeFields(aVar);
            }
            String str = this.f400840q;
            if (str != null) {
                aVar.j(12, str);
            }
            fl flVar = this.f400841r;
            if (flVar != null) {
                aVar.i(13, flVar.computeSize());
                this.f400841r.writeFields(aVar);
            }
            kl klVar = this.f400842s;
            if (klVar != null) {
                aVar.i(14, klVar.computeSize());
                this.f400842s.writeFields(aVar);
            }
            aVar.e(17, this.f400843t);
            aVar.g(20, 8, linkedList);
            aVar.a(21, this.f400845v);
            v15 v15Var = this.f400846w;
            if (v15Var != null) {
                aVar.i(22, v15Var.computeSize());
                this.f400846w.writeFields(aVar);
            }
            vj vjVar = this.f400847x;
            if (vjVar != null) {
                aVar.i(23, vjVar.computeSize());
                this.f400847x.writeFields(aVar);
            }
            pv1 pv1Var = this.f400848y;
            if (pv1Var != null) {
                aVar.i(24, pv1Var.computeSize());
                this.f400848y.writeFields(aVar);
            }
            String str2 = this.f400849z;
            if (str2 != null) {
                aVar.j(25, str2);
            }
            h17 h17Var = this.A;
            if (h17Var != null) {
                aVar.i(26, h17Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.e(27, this.B);
            aVar.e(28, this.C);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            hh hhVar2 = this.f400830d;
            if (hhVar2 != null) {
                i17 += gl5.a.i(2, hhVar2.computeSize());
            }
            fi fiVar2 = this.f400831e;
            if (fiVar2 != null) {
                i17 += gl5.a.i(3, fiVar2.computeSize());
            }
            sj sjVar3 = this.f400832f;
            if (sjVar3 != null) {
                i17 += gl5.a.i(4, sjVar3.computeSize());
            }
            hi hiVar2 = this.f400833g;
            if (hiVar2 != null) {
                i17 += gl5.a.i(5, hiVar2.computeSize());
            }
            sj sjVar4 = this.f400834h;
            if (sjVar4 != null) {
                i17 += gl5.a.i(6, sjVar4.computeSize());
            }
            wk wkVar2 = this.f400835i;
            if (wkVar2 != null) {
                i17 += gl5.a.i(7, wkVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(8, this.f400836m) + gl5.a.g(9, 8, linkedList2) + gl5.a.e(10, this.f400838o);
            s15 s15Var2 = this.f400839p;
            if (s15Var2 != null) {
                iE += gl5.a.i(11, s15Var2.computeSize());
            }
            String str3 = this.f400840q;
            if (str3 != null) {
                iE += gl5.a.j(12, str3);
            }
            fl flVar2 = this.f400841r;
            if (flVar2 != null) {
                iE += gl5.a.i(13, flVar2.computeSize());
            }
            kl klVar2 = this.f400842s;
            if (klVar2 != null) {
                iE += gl5.a.i(14, klVar2.computeSize());
            }
            int iE2 = iE + gl5.a.e(17, this.f400843t) + gl5.a.g(20, 8, linkedList) + gl5.a.a(21, this.f400845v);
            v15 v15Var2 = this.f400846w;
            if (v15Var2 != null) {
                iE2 += gl5.a.i(22, v15Var2.computeSize());
            }
            vj vjVar2 = this.f400847x;
            if (vjVar2 != null) {
                iE2 += gl5.a.i(23, vjVar2.computeSize());
            }
            pv1 pv1Var2 = this.f400848y;
            if (pv1Var2 != null) {
                iE2 += gl5.a.i(24, pv1Var2.computeSize());
            }
            String str4 = this.f400849z;
            if (str4 != null) {
                iE2 += gl5.a.j(25, str4);
            }
            h17 h17Var2 = this.A;
            if (h17Var2 != null) {
                iE2 += gl5.a.i(26, h17Var2.computeSize());
            }
            return iE2 + gl5.a.e(27, this.B) + gl5.a.e(28, this.C);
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
        hk hkVar = (hk) objArr[1];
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
                    hkVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    hh hhVar3 = new hh();
                    if (bArr3 != null && bArr3.length > 0) {
                        hhVar3.parseFrom(bArr3);
                    }
                    hkVar.f400830d = hhVar3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    fi fiVar3 = new fi();
                    if (bArr4 != null && bArr4.length > 0) {
                        fiVar3.parseFrom(bArr4);
                    }
                    hkVar.f400831e = fiVar3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    sj sjVar5 = new sj();
                    if (bArr5 != null && bArr5.length > 0) {
                        sjVar5.parseFrom(bArr5);
                    }
                    hkVar.f400832f = sjVar5;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    hi hiVar3 = new hi();
                    if (bArr6 != null && bArr6.length > 0) {
                        hiVar3.parseFrom(bArr6);
                    }
                    hkVar.f400833g = hiVar3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    sj sjVar6 = new sj();
                    if (bArr7 != null && bArr7.length > 0) {
                        sjVar6.parseFrom(bArr7);
                    }
                    hkVar.f400834h = sjVar6;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    wk wkVar3 = new wk();
                    if (bArr8 != null && bArr8.length > 0) {
                        wkVar3.parseFrom(bArr8);
                    }
                    hkVar.f400835i = wkVar3;
                }
                return 0;
            case 8:
                hkVar.f400836m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    lw2 lw2Var = new lw2();
                    if (bArr9 != null && bArr9.length > 0) {
                        lw2Var.parseFrom(bArr9);
                    }
                    hkVar.f400837n.add(lw2Var);
                }
                return 0;
            case 10:
                hkVar.f400838o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    s15 s15Var3 = new s15();
                    if (bArr10 != null && bArr10.length > 0) {
                        s15Var3.parseFrom(bArr10);
                    }
                    hkVar.f400839p = s15Var3;
                }
                return 0;
            case 12:
                hkVar.f400840q = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    fl flVar3 = new fl();
                    if (bArr11 != null && bArr11.length > 0) {
                        flVar3.parseFrom(bArr11);
                    }
                    hkVar.f400841r = flVar3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    kl klVar3 = new kl();
                    if (bArr12 != null && bArr12.length > 0) {
                        klVar3.parseFrom(bArr12);
                    }
                    hkVar.f400842s = klVar3;
                }
                return 0;
            case 15:
            case 16:
            case 18:
            case 19:
            default:
                return -1;
            case 17:
                hkVar.f400843t = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    dj djVar = new dj();
                    if (bArr13 != null && bArr13.length > 0) {
                        djVar.parseFrom(bArr13);
                    }
                    hkVar.f400844u.add(djVar);
                }
                return 0;
            case 21:
                hkVar.f400845v = aVar3.c(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    v15 v15Var3 = new v15();
                    if (bArr14 != null && bArr14.length > 0) {
                        v15Var3.parseFrom(bArr14);
                    }
                    hkVar.f400846w = v15Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    vj vjVar3 = new vj();
                    if (bArr15 != null && bArr15.length > 0) {
                        vjVar3.parseFrom(bArr15);
                    }
                    hkVar.f400847x = vjVar3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    pv1 pv1Var3 = new pv1();
                    if (bArr16 != null && bArr16.length > 0) {
                        pv1Var3.parseFrom(bArr16);
                    }
                    hkVar.f400848y = pv1Var3;
                }
                return 0;
            case 25:
                hkVar.f400849z = aVar3.k(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ16.get(i57);
                    h17 h17Var3 = new h17();
                    if (bArr17 != null && bArr17.length > 0) {
                        h17Var3.parseFrom(bArr17);
                    }
                    hkVar.A = h17Var3;
                }
                return 0;
            case 27:
                hkVar.B = aVar3.g(iIntValue);
                return 0;
            case 28:
                hkVar.C = aVar3.g(iIntValue);
                return 0;
        }
    }
}
