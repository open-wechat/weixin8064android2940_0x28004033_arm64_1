package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class vz3 extends com.tencent.mm.protobuf.f {
    public fm6 A;
    public fm6 B;
    public fm6 C;
    public fm6 D;
    public fm6 E;
    public fm6 F;

    /* renamed from: d, reason: collision with root package name */
    public int f412982d;

    /* renamed from: e, reason: collision with root package name */
    public int f412983e;

    /* renamed from: f, reason: collision with root package name */
    public int f412984f;

    /* renamed from: g, reason: collision with root package name */
    public int f412985g;

    /* renamed from: h, reason: collision with root package name */
    public int f412986h;

    /* renamed from: i, reason: collision with root package name */
    public int f412987i;

    /* renamed from: m, reason: collision with root package name */
    public int f412988m;

    /* renamed from: n, reason: collision with root package name */
    public int f412989n;

    /* renamed from: o, reason: collision with root package name */
    public int f412990o;

    /* renamed from: p, reason: collision with root package name */
    public int f412991p;

    /* renamed from: q, reason: collision with root package name */
    public int f412992q;

    /* renamed from: r, reason: collision with root package name */
    public int f412993r;

    /* renamed from: s, reason: collision with root package name */
    public int f412994s;

    /* renamed from: t, reason: collision with root package name */
    public int f412995t;

    /* renamed from: u, reason: collision with root package name */
    public int f412996u;

    /* renamed from: v, reason: collision with root package name */
    public int f412997v;

    /* renamed from: w, reason: collision with root package name */
    public fm6 f412998w;

    /* renamed from: x, reason: collision with root package name */
    public fm6 f412999x;

    /* renamed from: y, reason: collision with root package name */
    public fm6 f413000y;

    /* renamed from: z, reason: collision with root package name */
    public int f413001z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vz3)) {
            return false;
        }
        vz3 vz3Var = (vz3) fVar;
        return oy0.f.a(Integer.valueOf(this.f412982d), Integer.valueOf(vz3Var.f412982d)) && oy0.f.a(Integer.valueOf(this.f412983e), Integer.valueOf(vz3Var.f412983e)) && oy0.f.a(Integer.valueOf(this.f412984f), Integer.valueOf(vz3Var.f412984f)) && oy0.f.a(Integer.valueOf(this.f412985g), Integer.valueOf(vz3Var.f412985g)) && oy0.f.a(Integer.valueOf(this.f412986h), Integer.valueOf(vz3Var.f412986h)) && oy0.f.a(Integer.valueOf(this.f412987i), Integer.valueOf(vz3Var.f412987i)) && oy0.f.a(Integer.valueOf(this.f412988m), Integer.valueOf(vz3Var.f412988m)) && oy0.f.a(Integer.valueOf(this.f412989n), Integer.valueOf(vz3Var.f412989n)) && oy0.f.a(Integer.valueOf(this.f412990o), Integer.valueOf(vz3Var.f412990o)) && oy0.f.a(Integer.valueOf(this.f412991p), Integer.valueOf(vz3Var.f412991p)) && oy0.f.a(Integer.valueOf(this.f412992q), Integer.valueOf(vz3Var.f412992q)) && oy0.f.a(Integer.valueOf(this.f412993r), Integer.valueOf(vz3Var.f412993r)) && oy0.f.a(Integer.valueOf(this.f412994s), Integer.valueOf(vz3Var.f412994s)) && oy0.f.a(Integer.valueOf(this.f412995t), Integer.valueOf(vz3Var.f412995t)) && oy0.f.a(Integer.valueOf(this.f412996u), Integer.valueOf(vz3Var.f412996u)) && oy0.f.a(Integer.valueOf(this.f412997v), Integer.valueOf(vz3Var.f412997v)) && oy0.f.a(this.f412998w, vz3Var.f412998w) && oy0.f.a(this.f412999x, vz3Var.f412999x) && oy0.f.a(this.f413000y, vz3Var.f413000y) && oy0.f.a(Integer.valueOf(this.f413001z), Integer.valueOf(vz3Var.f413001z)) && oy0.f.a(this.A, vz3Var.A) && oy0.f.a(this.B, vz3Var.B) && oy0.f.a(this.C, vz3Var.C) && oy0.f.a(this.D, vz3Var.D) && oy0.f.a(this.E, vz3Var.E) && oy0.f.a(this.F, vz3Var.F);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412982d);
            aVar.e(2, this.f412983e);
            aVar.e(3, this.f412984f);
            aVar.e(4, this.f412985g);
            aVar.e(5, this.f412986h);
            aVar.e(6, this.f412987i);
            aVar.e(7, this.f412988m);
            aVar.e(8, this.f412989n);
            aVar.e(9, this.f412990o);
            aVar.e(10, this.f412991p);
            aVar.e(11, this.f412992q);
            aVar.e(12, this.f412993r);
            aVar.e(13, this.f412994s);
            aVar.e(14, this.f412995t);
            aVar.e(15, this.f412996u);
            aVar.e(16, this.f412997v);
            fm6 fm6Var = this.f412998w;
            if (fm6Var != null) {
                aVar.i(23, fm6Var.computeSize());
                this.f412998w.writeFields(aVar);
            }
            fm6 fm6Var2 = this.f412999x;
            if (fm6Var2 != null) {
                aVar.i(24, fm6Var2.computeSize());
                this.f412999x.writeFields(aVar);
            }
            fm6 fm6Var3 = this.f413000y;
            if (fm6Var3 != null) {
                aVar.i(25, fm6Var3.computeSize());
                this.f413000y.writeFields(aVar);
            }
            aVar.e(26, this.f413001z);
            fm6 fm6Var4 = this.A;
            if (fm6Var4 != null) {
                aVar.i(27, fm6Var4.computeSize());
                this.A.writeFields(aVar);
            }
            fm6 fm6Var5 = this.B;
            if (fm6Var5 != null) {
                aVar.i(29, fm6Var5.computeSize());
                this.B.writeFields(aVar);
            }
            fm6 fm6Var6 = this.C;
            if (fm6Var6 != null) {
                aVar.i(30, fm6Var6.computeSize());
                this.C.writeFields(aVar);
            }
            fm6 fm6Var7 = this.D;
            if (fm6Var7 != null) {
                aVar.i(31, fm6Var7.computeSize());
                this.D.writeFields(aVar);
            }
            fm6 fm6Var8 = this.E;
            if (fm6Var8 != null) {
                aVar.i(32, fm6Var8.computeSize());
                this.E.writeFields(aVar);
            }
            fm6 fm6Var9 = this.F;
            if (fm6Var9 != null) {
                aVar.i(33, fm6Var9.computeSize());
                this.F.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412982d) + 0 + gl5.a.e(2, this.f412983e) + gl5.a.e(3, this.f412984f) + gl5.a.e(4, this.f412985g) + gl5.a.e(5, this.f412986h) + gl5.a.e(6, this.f412987i) + gl5.a.e(7, this.f412988m) + gl5.a.e(8, this.f412989n) + gl5.a.e(9, this.f412990o) + gl5.a.e(10, this.f412991p) + gl5.a.e(11, this.f412992q) + gl5.a.e(12, this.f412993r) + gl5.a.e(13, this.f412994s) + gl5.a.e(14, this.f412995t) + gl5.a.e(15, this.f412996u) + gl5.a.e(16, this.f412997v);
            fm6 fm6Var10 = this.f412998w;
            if (fm6Var10 != null) {
                iE += gl5.a.i(23, fm6Var10.computeSize());
            }
            fm6 fm6Var11 = this.f412999x;
            if (fm6Var11 != null) {
                iE += gl5.a.i(24, fm6Var11.computeSize());
            }
            fm6 fm6Var12 = this.f413000y;
            if (fm6Var12 != null) {
                iE += gl5.a.i(25, fm6Var12.computeSize());
            }
            int iE2 = iE + gl5.a.e(26, this.f413001z);
            fm6 fm6Var13 = this.A;
            if (fm6Var13 != null) {
                iE2 += gl5.a.i(27, fm6Var13.computeSize());
            }
            fm6 fm6Var14 = this.B;
            if (fm6Var14 != null) {
                iE2 += gl5.a.i(29, fm6Var14.computeSize());
            }
            fm6 fm6Var15 = this.C;
            if (fm6Var15 != null) {
                iE2 += gl5.a.i(30, fm6Var15.computeSize());
            }
            fm6 fm6Var16 = this.D;
            if (fm6Var16 != null) {
                iE2 += gl5.a.i(31, fm6Var16.computeSize());
            }
            fm6 fm6Var17 = this.E;
            if (fm6Var17 != null) {
                iE2 += gl5.a.i(32, fm6Var17.computeSize());
            }
            fm6 fm6Var18 = this.F;
            return fm6Var18 != null ? iE2 + gl5.a.i(33, fm6Var18.computeSize()) : iE2;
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
        vz3 vz3Var = (vz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vz3Var.f412982d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vz3Var.f412983e = aVar3.g(iIntValue);
                return 0;
            case 3:
                vz3Var.f412984f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vz3Var.f412985g = aVar3.g(iIntValue);
                return 0;
            case 5:
                vz3Var.f412986h = aVar3.g(iIntValue);
                return 0;
            case 6:
                vz3Var.f412987i = aVar3.g(iIntValue);
                return 0;
            case 7:
                vz3Var.f412988m = aVar3.g(iIntValue);
                return 0;
            case 8:
                vz3Var.f412989n = aVar3.g(iIntValue);
                return 0;
            case 9:
                vz3Var.f412990o = aVar3.g(iIntValue);
                return 0;
            case 10:
                vz3Var.f412991p = aVar3.g(iIntValue);
                return 0;
            case 11:
                vz3Var.f412992q = aVar3.g(iIntValue);
                return 0;
            case 12:
                vz3Var.f412993r = aVar3.g(iIntValue);
                return 0;
            case 13:
                vz3Var.f412994s = aVar3.g(iIntValue);
                return 0;
            case 14:
                vz3Var.f412995t = aVar3.g(iIntValue);
                return 0;
            case 15:
                vz3Var.f412996u = aVar3.g(iIntValue);
                return 0;
            case 16:
                vz3Var.f412997v = aVar3.g(iIntValue);
                return 0;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 28:
            default:
                return -1;
            case 23:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fm6 fm6Var19 = new fm6();
                    if (bArr != null && bArr.length > 0) {
                        fm6Var19.parseFrom(bArr);
                    }
                    vz3Var.f412998w = fm6Var19;
                }
                return 0;
            case 24:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fm6 fm6Var20 = new fm6();
                    if (bArr2 != null && bArr2.length > 0) {
                        fm6Var20.parseFrom(bArr2);
                    }
                    vz3Var.f412999x = fm6Var20;
                }
                return 0;
            case 25:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    fm6 fm6Var21 = new fm6();
                    if (bArr3 != null && bArr3.length > 0) {
                        fm6Var21.parseFrom(bArr3);
                    }
                    vz3Var.f413000y = fm6Var21;
                }
                return 0;
            case 26:
                vz3Var.f413001z = aVar3.g(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    fm6 fm6Var22 = new fm6();
                    if (bArr4 != null && bArr4.length > 0) {
                        fm6Var22.parseFrom(bArr4);
                    }
                    vz3Var.A = fm6Var22;
                }
                return 0;
            case 29:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    fm6 fm6Var23 = new fm6();
                    if (bArr5 != null && bArr5.length > 0) {
                        fm6Var23.parseFrom(bArr5);
                    }
                    vz3Var.B = fm6Var23;
                }
                return 0;
            case 30:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    fm6 fm6Var24 = new fm6();
                    if (bArr6 != null && bArr6.length > 0) {
                        fm6Var24.parseFrom(bArr6);
                    }
                    vz3Var.C = fm6Var24;
                }
                return 0;
            case 31:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    fm6 fm6Var25 = new fm6();
                    if (bArr7 != null && bArr7.length > 0) {
                        fm6Var25.parseFrom(bArr7);
                    }
                    vz3Var.D = fm6Var25;
                }
                return 0;
            case 32:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    fm6 fm6Var26 = new fm6();
                    if (bArr8 != null && bArr8.length > 0) {
                        fm6Var26.parseFrom(bArr8);
                    }
                    vz3Var.E = fm6Var26;
                }
                return 0;
            case 33:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    fm6 fm6Var27 = new fm6();
                    if (bArr9 != null && bArr9.length > 0) {
                        fm6Var27.parseFrom(bArr9);
                    }
                    vz3Var.F = fm6Var27;
                }
                return 0;
        }
    }
}
