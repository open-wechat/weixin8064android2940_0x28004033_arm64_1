package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nb0 extends com.tencent.mm.protobuf.f {
    public static final nb0 E = new nb0();
    public boolean A;
    public pc0 B;
    public kb0 C;

    /* renamed from: e */
    public boolean f242721e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f242722f;

    /* renamed from: h */
    public a20 f242724h;

    /* renamed from: i */
    public String f242725i;

    /* renamed from: m */
    public String f242726m;

    /* renamed from: n */
    public int f242727n;

    /* renamed from: o */
    public mb0 f242728o;

    /* renamed from: q */
    public int f242730q;

    /* renamed from: r */
    public int f242731r;

    /* renamed from: s */
    public lc0 f242732s;

    /* renamed from: u */
    public boolean f242734u;

    /* renamed from: v */
    public com.tencent.mm.protobuf.g f242735v;

    /* renamed from: w */
    public boolean f242736w;

    /* renamed from: x */
    public w00 f242737x;

    /* renamed from: y */
    public oy f242738y;

    /* renamed from: z */
    public boolean f242739z;

    /* renamed from: d */
    public final LinkedList f242720d = new LinkedList();

    /* renamed from: g */
    public final LinkedList f242723g = new LinkedList();

    /* renamed from: p */
    public final LinkedList f242729p = new LinkedList();

    /* renamed from: t */
    public final LinkedList f242733t = new LinkedList();
    public final boolean[] D = new boolean[24];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nb0)) {
            return false;
        }
        nb0 nb0Var = (nb0) fVar;
        return oy0.f.a(this.f242720d, nb0Var.f242720d) && oy0.f.a(Boolean.valueOf(this.f242721e), Boolean.valueOf(nb0Var.f242721e)) && oy0.f.a(this.f242722f, nb0Var.f242722f) && oy0.f.a(this.f242723g, nb0Var.f242723g) && oy0.f.a(this.f242724h, nb0Var.f242724h) && oy0.f.a(this.f242725i, nb0Var.f242725i) && oy0.f.a(this.f242726m, nb0Var.f242726m) && oy0.f.a(Integer.valueOf(this.f242727n), Integer.valueOf(nb0Var.f242727n)) && oy0.f.a(this.f242728o, nb0Var.f242728o) && oy0.f.a(this.f242729p, nb0Var.f242729p) && oy0.f.a(Integer.valueOf(this.f242730q), Integer.valueOf(nb0Var.f242730q)) && oy0.f.a(Integer.valueOf(this.f242731r), Integer.valueOf(nb0Var.f242731r)) && oy0.f.a(this.f242732s, nb0Var.f242732s) && oy0.f.a(this.f242733t, nb0Var.f242733t) && oy0.f.a(Boolean.valueOf(this.f242734u), Boolean.valueOf(nb0Var.f242734u)) && oy0.f.a(this.f242735v, nb0Var.f242735v) && oy0.f.a(Boolean.valueOf(this.f242736w), Boolean.valueOf(nb0Var.f242736w)) && oy0.f.a(this.f242737x, nb0Var.f242737x) && oy0.f.a(this.f242738y, nb0Var.f242738y) && oy0.f.a(Boolean.valueOf(this.f242739z), Boolean.valueOf(nb0Var.f242739z)) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(nb0Var.A)) && oy0.f.a(this.B, nb0Var.B) && oy0.f.a(this.C, nb0Var.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.D;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f242720d);
            if (zArr[2]) {
                aVar.a(2, this.f242721e);
            }
            com.tencent.mm.protobuf.g gVar = this.f242722f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 1, this.f242723g);
            a20 a20Var = this.f242724h;
            if (a20Var != null && zArr[5]) {
                aVar.i(5, a20Var.computeSize());
                this.f242724h.writeFields(aVar);
            }
            String str = this.f242725i;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            String str2 = this.f242726m;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            if (zArr[8]) {
                aVar.e(8, this.f242727n);
            }
            mb0 mb0Var = this.f242728o;
            if (mb0Var != null && zArr[9]) {
                aVar.i(9, mb0Var.computeSize());
                this.f242728o.writeFields(aVar);
            }
            aVar.g(10, 8, this.f242729p);
            if (zArr[11]) {
                aVar.e(11, this.f242730q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f242731r);
            }
            lc0 lc0Var = this.f242732s;
            if (lc0Var != null && zArr[13]) {
                aVar.e(13, lc0Var.f241966d);
            }
            aVar.g(14, 8, this.f242733t);
            if (zArr[15]) {
                aVar.a(15, this.f242734u);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242735v;
            if (gVar2 != null && zArr[16]) {
                aVar.b(16, gVar2);
            }
            if (zArr[17]) {
                aVar.a(17, this.f242736w);
            }
            w00 w00Var = this.f242737x;
            if (w00Var != null && zArr[18]) {
                aVar.i(18, w00Var.computeSize());
                this.f242737x.writeFields(aVar);
            }
            oy oyVar = this.f242738y;
            if (oyVar != null && zArr[19]) {
                aVar.i(19, oyVar.computeSize());
                this.f242738y.writeFields(aVar);
            }
            if (zArr[20]) {
                aVar.a(20, this.f242739z);
            }
            if (zArr[21]) {
                aVar.a(21, this.A);
            }
            pc0 pc0Var = this.B;
            if (pc0Var != null && zArr[22]) {
                aVar.i(22, pc0Var.computeSize());
                this.B.writeFields(aVar);
            }
            kb0 kb0Var = this.C;
            if (kb0Var != null && zArr[23]) {
                aVar.i(23, kb0Var.computeSize());
                this.C.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f242720d) + 0;
            if (zArr[2]) {
                iG += gl5.a.a(2, this.f242721e);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f242722f;
            if (gVar3 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar3);
            }
            int iG2 = iG + gl5.a.g(4, 1, this.f242723g);
            a20 a20Var2 = this.f242724h;
            if (a20Var2 != null && zArr[5]) {
                iG2 += gl5.a.i(5, a20Var2.computeSize());
            }
            String str3 = this.f242725i;
            if (str3 != null && zArr[6]) {
                iG2 += gl5.a.j(6, str3);
            }
            String str4 = this.f242726m;
            if (str4 != null && zArr[7]) {
                iG2 += gl5.a.j(7, str4);
            }
            if (zArr[8]) {
                iG2 += gl5.a.e(8, this.f242727n);
            }
            mb0 mb0Var2 = this.f242728o;
            if (mb0Var2 != null && zArr[9]) {
                iG2 += gl5.a.i(9, mb0Var2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(10, 8, this.f242729p);
            if (zArr[11]) {
                iG3 += gl5.a.e(11, this.f242730q);
            }
            if (zArr[12]) {
                iG3 += gl5.a.e(12, this.f242731r);
            }
            lc0 lc0Var2 = this.f242732s;
            if (lc0Var2 != null && zArr[13]) {
                iG3 += gl5.a.e(13, lc0Var2.f241966d);
            }
            int iG4 = iG3 + gl5.a.g(14, 8, this.f242733t);
            if (zArr[15]) {
                iG4 += gl5.a.a(15, this.f242734u);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f242735v;
            if (gVar4 != null && zArr[16]) {
                iG4 += gl5.a.b(16, gVar4);
            }
            if (zArr[17]) {
                iG4 += gl5.a.a(17, this.f242736w);
            }
            w00 w00Var2 = this.f242737x;
            if (w00Var2 != null && zArr[18]) {
                iG4 += gl5.a.i(18, w00Var2.computeSize());
            }
            oy oyVar2 = this.f242738y;
            if (oyVar2 != null && zArr[19]) {
                iG4 += gl5.a.i(19, oyVar2.computeSize());
            }
            if (zArr[20]) {
                iG4 += gl5.a.a(20, this.f242739z);
            }
            if (zArr[21]) {
                iG4 += gl5.a.a(21, this.A);
            }
            pc0 pc0Var2 = this.B;
            if (pc0Var2 != null && zArr[22]) {
                iG4 += gl5.a.i(22, pc0Var2.computeSize());
            }
            kb0 kb0Var2 = this.C;
            return (kb0Var2 == null || !zArr[23]) ? iG4 : iG4 + gl5.a.i(23, kb0Var2.computeSize());
        }
        if (i16 == 2) {
            this.f242720d.clear();
            this.f242723g.clear();
            this.f242729p.clear();
            this.f242733t.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kb0 kb0Var3 = new kb0();
                    if (bArr != null && bArr.length > 0) {
                        kb0Var3.parseFrom(bArr);
                    }
                    this.f242720d.add(kb0Var3);
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f242721e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242722f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242723g.add(aVar3.k(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a20 a20Var3 = new a20();
                    if (bArr2 != null && bArr2.length > 0) {
                        a20Var3.parseFrom(bArr2);
                    }
                    this.f242724h = a20Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f242725i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242726m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242727n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    mb0 mb0Var3 = new mb0();
                    if (bArr3 != null && bArr3.length > 0) {
                        mb0Var3.parseFrom(bArr3);
                    }
                    this.f242728o = mb0Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    fz fzVar = new fz();
                    if (bArr4 != null && bArr4.length > 0) {
                        fzVar.parseFrom(bArr4);
                    }
                    this.f242729p.add(fzVar);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f242730q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242731r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                int iG5 = aVar3.g(iIntValue);
                this.f242732s = iG5 != 0 ? iG5 != 1 ? iG5 != 2 ? null : lc0.TingPresetListLoadModeKeepList : lc0.TingPresetListLoadModeKeepPreset : lc0.TingPresetListLoadModeDefault;
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    kb0 kb0Var4 = new kb0();
                    if (bArr5 != null && bArr5.length > 0) {
                        kb0Var4.parseFrom(bArr5);
                    }
                    this.f242733t.add(kb0Var4);
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f242734u = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242735v = aVar3.d(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242736w = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    w00 w00Var3 = new w00();
                    if (bArr6 != null && bArr6.length > 0) {
                        w00Var3.parseFrom(bArr6);
                    }
                    this.f242737x = w00Var3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    oy oyVar3 = new oy();
                    if (bArr7 != null && bArr7.length > 0) {
                        oyVar3.parseFrom(bArr7);
                    }
                    this.f242738y = oyVar3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f242739z = aVar3.c(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.c(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    pc0 pc0Var3 = new pc0();
                    if (bArr8 != null && bArr8.length > 0) {
                        pc0Var3.parseFrom(bArr8);
                    }
                    this.B = pc0Var3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    kb0 kb0Var5 = new kb0();
                    if (bArr9 != null && bArr9.length > 0) {
                        kb0Var5.parseFrom(bArr9);
                    }
                    this.C = kb0Var5;
                }
                zArr[23] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (nb0) super.parseFrom(bArr);
    }
}
