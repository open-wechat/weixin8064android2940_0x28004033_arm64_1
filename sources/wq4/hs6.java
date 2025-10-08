package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class hs6 extends com.tencent.mm.protobuf.f {
    public nh5 A;

    /* renamed from: d, reason: collision with root package name */
    public nh5 f401005d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f401006e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f401007f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f401008g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f401009h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f401010i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f401011m;

    /* renamed from: n, reason: collision with root package name */
    public nh5 f401012n;

    /* renamed from: o, reason: collision with root package name */
    public nh5 f401013o;

    /* renamed from: p, reason: collision with root package name */
    public nh5 f401014p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f401015q;

    /* renamed from: r, reason: collision with root package name */
    public nh5 f401016r;

    /* renamed from: s, reason: collision with root package name */
    public nh5 f401017s;

    /* renamed from: t, reason: collision with root package name */
    public nh5 f401018t;

    /* renamed from: u, reason: collision with root package name */
    public nh5 f401019u;

    /* renamed from: v, reason: collision with root package name */
    public nh5 f401020v;

    /* renamed from: w, reason: collision with root package name */
    public nh5 f401021w;

    /* renamed from: x, reason: collision with root package name */
    public nh5 f401022x;

    /* renamed from: y, reason: collision with root package name */
    public nh5 f401023y;

    /* renamed from: z, reason: collision with root package name */
    public nh5 f401024z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hs6)) {
            return false;
        }
        hs6 hs6Var = (hs6) fVar;
        return oy0.f.a(this.f401005d, hs6Var.f401005d) && oy0.f.a(this.f401006e, hs6Var.f401006e) && oy0.f.a(this.f401007f, hs6Var.f401007f) && oy0.f.a(this.f401008g, hs6Var.f401008g) && oy0.f.a(this.f401009h, hs6Var.f401009h) && oy0.f.a(this.f401010i, hs6Var.f401010i) && oy0.f.a(this.f401011m, hs6Var.f401011m) && oy0.f.a(this.f401012n, hs6Var.f401012n) && oy0.f.a(this.f401013o, hs6Var.f401013o) && oy0.f.a(this.f401014p, hs6Var.f401014p) && oy0.f.a(this.f401015q, hs6Var.f401015q) && oy0.f.a(this.f401016r, hs6Var.f401016r) && oy0.f.a(this.f401017s, hs6Var.f401017s) && oy0.f.a(this.f401018t, hs6Var.f401018t) && oy0.f.a(this.f401019u, hs6Var.f401019u) && oy0.f.a(this.f401020v, hs6Var.f401020v) && oy0.f.a(this.f401021w, hs6Var.f401021w) && oy0.f.a(this.f401022x, hs6Var.f401022x) && oy0.f.a(this.f401023y, hs6Var.f401023y) && oy0.f.a(this.f401024z, hs6Var.f401024z) && oy0.f.a(this.A, hs6Var.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nh5 nh5Var = this.f401005d;
            if (nh5Var != null) {
                aVar.i(1, nh5Var.computeSize());
                this.f401005d.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f401006e;
            if (nh5Var2 != null) {
                aVar.i(2, nh5Var2.computeSize());
                this.f401006e.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f401007f;
            if (nh5Var3 != null) {
                aVar.i(3, nh5Var3.computeSize());
                this.f401007f.writeFields(aVar);
            }
            nh5 nh5Var4 = this.f401008g;
            if (nh5Var4 != null) {
                aVar.i(4, nh5Var4.computeSize());
                this.f401008g.writeFields(aVar);
            }
            nh5 nh5Var5 = this.f401009h;
            if (nh5Var5 != null) {
                aVar.i(5, nh5Var5.computeSize());
                this.f401009h.writeFields(aVar);
            }
            nh5 nh5Var6 = this.f401010i;
            if (nh5Var6 != null) {
                aVar.i(6, nh5Var6.computeSize());
                this.f401010i.writeFields(aVar);
            }
            nh5 nh5Var7 = this.f401011m;
            if (nh5Var7 != null) {
                aVar.i(7, nh5Var7.computeSize());
                this.f401011m.writeFields(aVar);
            }
            nh5 nh5Var8 = this.f401012n;
            if (nh5Var8 != null) {
                aVar.i(8, nh5Var8.computeSize());
                this.f401012n.writeFields(aVar);
            }
            nh5 nh5Var9 = this.f401013o;
            if (nh5Var9 != null) {
                aVar.i(9, nh5Var9.computeSize());
                this.f401013o.writeFields(aVar);
            }
            nh5 nh5Var10 = this.f401014p;
            if (nh5Var10 != null) {
                aVar.i(10, nh5Var10.computeSize());
                this.f401014p.writeFields(aVar);
            }
            nh5 nh5Var11 = this.f401015q;
            if (nh5Var11 != null) {
                aVar.i(11, nh5Var11.computeSize());
                this.f401015q.writeFields(aVar);
            }
            nh5 nh5Var12 = this.f401016r;
            if (nh5Var12 != null) {
                aVar.i(12, nh5Var12.computeSize());
                this.f401016r.writeFields(aVar);
            }
            nh5 nh5Var13 = this.f401017s;
            if (nh5Var13 != null) {
                aVar.i(13, nh5Var13.computeSize());
                this.f401017s.writeFields(aVar);
            }
            nh5 nh5Var14 = this.f401018t;
            if (nh5Var14 != null) {
                aVar.i(14, nh5Var14.computeSize());
                this.f401018t.writeFields(aVar);
            }
            nh5 nh5Var15 = this.f401019u;
            if (nh5Var15 != null) {
                aVar.i(15, nh5Var15.computeSize());
                this.f401019u.writeFields(aVar);
            }
            nh5 nh5Var16 = this.f401020v;
            if (nh5Var16 != null) {
                aVar.i(16, nh5Var16.computeSize());
                this.f401020v.writeFields(aVar);
            }
            nh5 nh5Var17 = this.f401021w;
            if (nh5Var17 != null) {
                aVar.i(17, nh5Var17.computeSize());
                this.f401021w.writeFields(aVar);
            }
            nh5 nh5Var18 = this.f401022x;
            if (nh5Var18 != null) {
                aVar.i(18, nh5Var18.computeSize());
                this.f401022x.writeFields(aVar);
            }
            nh5 nh5Var19 = this.f401023y;
            if (nh5Var19 != null) {
                aVar.i(19, nh5Var19.computeSize());
                this.f401023y.writeFields(aVar);
            }
            nh5 nh5Var20 = this.f401024z;
            if (nh5Var20 != null) {
                aVar.i(20, nh5Var20.computeSize());
                this.f401024z.writeFields(aVar);
            }
            nh5 nh5Var21 = this.A;
            if (nh5Var21 != null) {
                aVar.i(21, nh5Var21.computeSize());
                this.A.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            nh5 nh5Var22 = this.f401005d;
            int i17 = nh5Var22 != null ? gl5.a.i(1, nh5Var22.computeSize()) + 0 : 0;
            nh5 nh5Var23 = this.f401006e;
            if (nh5Var23 != null) {
                i17 += gl5.a.i(2, nh5Var23.computeSize());
            }
            nh5 nh5Var24 = this.f401007f;
            if (nh5Var24 != null) {
                i17 += gl5.a.i(3, nh5Var24.computeSize());
            }
            nh5 nh5Var25 = this.f401008g;
            if (nh5Var25 != null) {
                i17 += gl5.a.i(4, nh5Var25.computeSize());
            }
            nh5 nh5Var26 = this.f401009h;
            if (nh5Var26 != null) {
                i17 += gl5.a.i(5, nh5Var26.computeSize());
            }
            nh5 nh5Var27 = this.f401010i;
            if (nh5Var27 != null) {
                i17 += gl5.a.i(6, nh5Var27.computeSize());
            }
            nh5 nh5Var28 = this.f401011m;
            if (nh5Var28 != null) {
                i17 += gl5.a.i(7, nh5Var28.computeSize());
            }
            nh5 nh5Var29 = this.f401012n;
            if (nh5Var29 != null) {
                i17 += gl5.a.i(8, nh5Var29.computeSize());
            }
            nh5 nh5Var30 = this.f401013o;
            if (nh5Var30 != null) {
                i17 += gl5.a.i(9, nh5Var30.computeSize());
            }
            nh5 nh5Var31 = this.f401014p;
            if (nh5Var31 != null) {
                i17 += gl5.a.i(10, nh5Var31.computeSize());
            }
            nh5 nh5Var32 = this.f401015q;
            if (nh5Var32 != null) {
                i17 += gl5.a.i(11, nh5Var32.computeSize());
            }
            nh5 nh5Var33 = this.f401016r;
            if (nh5Var33 != null) {
                i17 += gl5.a.i(12, nh5Var33.computeSize());
            }
            nh5 nh5Var34 = this.f401017s;
            if (nh5Var34 != null) {
                i17 += gl5.a.i(13, nh5Var34.computeSize());
            }
            nh5 nh5Var35 = this.f401018t;
            if (nh5Var35 != null) {
                i17 += gl5.a.i(14, nh5Var35.computeSize());
            }
            nh5 nh5Var36 = this.f401019u;
            if (nh5Var36 != null) {
                i17 += gl5.a.i(15, nh5Var36.computeSize());
            }
            nh5 nh5Var37 = this.f401020v;
            if (nh5Var37 != null) {
                i17 += gl5.a.i(16, nh5Var37.computeSize());
            }
            nh5 nh5Var38 = this.f401021w;
            if (nh5Var38 != null) {
                i17 += gl5.a.i(17, nh5Var38.computeSize());
            }
            nh5 nh5Var39 = this.f401022x;
            if (nh5Var39 != null) {
                i17 += gl5.a.i(18, nh5Var39.computeSize());
            }
            nh5 nh5Var40 = this.f401023y;
            if (nh5Var40 != null) {
                i17 += gl5.a.i(19, nh5Var40.computeSize());
            }
            nh5 nh5Var41 = this.f401024z;
            if (nh5Var41 != null) {
                i17 += gl5.a.i(20, nh5Var41.computeSize());
            }
            nh5 nh5Var42 = this.A;
            return nh5Var42 != null ? i17 + gl5.a.i(21, nh5Var42.computeSize()) : i17;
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
        hs6 hs6Var = (hs6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    nh5 nh5Var43 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var43.b(bArr);
                    }
                    hs6Var.f401005d = nh5Var43;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var44 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var44.b(bArr2);
                    }
                    hs6Var.f401006e = nh5Var44;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var45 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var45.b(bArr3);
                    }
                    hs6Var.f401007f = nh5Var45;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var46 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var46.b(bArr4);
                    }
                    hs6Var.f401008g = nh5Var46;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var47 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var47.b(bArr5);
                    }
                    hs6Var.f401009h = nh5Var47;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var48 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var48.b(bArr6);
                    }
                    hs6Var.f401010i = nh5Var48;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var49 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var49.b(bArr7);
                    }
                    hs6Var.f401011m = nh5Var49;
                }
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    nh5 nh5Var50 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var50.b(bArr8);
                    }
                    hs6Var.f401012n = nh5Var50;
                }
                return 0;
            case 9:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    nh5 nh5Var51 = new nh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        nh5Var51.b(bArr9);
                    }
                    hs6Var.f401013o = nh5Var51;
                }
                return 0;
            case 10:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    nh5 nh5Var52 = new nh5();
                    if (bArr10 != null && bArr10.length > 0) {
                        nh5Var52.b(bArr10);
                    }
                    hs6Var.f401014p = nh5Var52;
                }
                return 0;
            case 11:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    nh5 nh5Var53 = new nh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        nh5Var53.b(bArr11);
                    }
                    hs6Var.f401015q = nh5Var53;
                }
                return 0;
            case 12:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    nh5 nh5Var54 = new nh5();
                    if (bArr12 != null && bArr12.length > 0) {
                        nh5Var54.b(bArr12);
                    }
                    hs6Var.f401016r = nh5Var54;
                }
                return 0;
            case 13:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    nh5 nh5Var55 = new nh5();
                    if (bArr13 != null && bArr13.length > 0) {
                        nh5Var55.b(bArr13);
                    }
                    hs6Var.f401017s = nh5Var55;
                }
                return 0;
            case 14:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    nh5 nh5Var56 = new nh5();
                    if (bArr14 != null && bArr14.length > 0) {
                        nh5Var56.b(bArr14);
                    }
                    hs6Var.f401018t = nh5Var56;
                }
                return 0;
            case 15:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    nh5 nh5Var57 = new nh5();
                    if (bArr15 != null && bArr15.length > 0) {
                        nh5Var57.b(bArr15);
                    }
                    hs6Var.f401019u = nh5Var57;
                }
                return 0;
            case 16:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    nh5 nh5Var58 = new nh5();
                    if (bArr16 != null && bArr16.length > 0) {
                        nh5Var58.b(bArr16);
                    }
                    hs6Var.f401020v = nh5Var58;
                }
                return 0;
            case 17:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                    nh5 nh5Var59 = new nh5();
                    if (bArr17 != null && bArr17.length > 0) {
                        nh5Var59.b(bArr17);
                    }
                    hs6Var.f401021w = nh5Var59;
                }
                return 0;
            case 18:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i59);
                    nh5 nh5Var60 = new nh5();
                    if (bArr18 != null && bArr18.length > 0) {
                        nh5Var60.b(bArr18);
                    }
                    hs6Var.f401022x = nh5Var60;
                }
                return 0;
            case 19:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i66);
                    nh5 nh5Var61 = new nh5();
                    if (bArr19 != null && bArr19.length > 0) {
                        nh5Var61.b(bArr19);
                    }
                    hs6Var.f401023y = nh5Var61;
                }
                return 0;
            case 20:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i67 = 0; i67 < size20; i67++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i67);
                    nh5 nh5Var62 = new nh5();
                    if (bArr20 != null && bArr20.length > 0) {
                        nh5Var62.b(bArr20);
                    }
                    hs6Var.f401024z = nh5Var62;
                }
                return 0;
            case 21:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i68 = 0; i68 < size21; i68++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i68);
                    nh5 nh5Var63 = new nh5();
                    if (bArr21 != null && bArr21.length > 0) {
                        nh5Var63.b(bArr21);
                    }
                    hs6Var.A = nh5Var63;
                }
                return 0;
            default:
                return -1;
        }
    }
}
