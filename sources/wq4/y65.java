package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class y65 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414954d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f414955e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f414956f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f414957g;

    /* renamed from: h, reason: collision with root package name */
    public oh5 f414958h;

    /* renamed from: i, reason: collision with root package name */
    public oh5 f414959i;

    /* renamed from: m, reason: collision with root package name */
    public oh5 f414960m;

    /* renamed from: n, reason: collision with root package name */
    public oh5 f414961n;

    /* renamed from: o, reason: collision with root package name */
    public oh5 f414962o;

    /* renamed from: p, reason: collision with root package name */
    public oh5 f414963p;

    /* renamed from: q, reason: collision with root package name */
    public oh5 f414964q;

    /* renamed from: r, reason: collision with root package name */
    public oh5 f414965r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y65)) {
            return false;
        }
        y65 y65Var = (y65) fVar;
        return oy0.f.a(Integer.valueOf(this.f414954d), Integer.valueOf(y65Var.f414954d)) && oy0.f.a(this.f414955e, y65Var.f414955e) && oy0.f.a(this.f414956f, y65Var.f414956f) && oy0.f.a(this.f414957g, y65Var.f414957g) && oy0.f.a(this.f414958h, y65Var.f414958h) && oy0.f.a(this.f414959i, y65Var.f414959i) && oy0.f.a(this.f414960m, y65Var.f414960m) && oy0.f.a(this.f414961n, y65Var.f414961n) && oy0.f.a(this.f414962o, y65Var.f414962o) && oy0.f.a(this.f414963p, y65Var.f414963p) && oy0.f.a(this.f414964q, y65Var.f414964q) && oy0.f.a(this.f414965r, y65Var.f414965r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414954d);
            oh5 oh5Var = this.f414955e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f414955e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f414956f;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f414956f.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f414957g;
            if (oh5Var3 != null) {
                aVar.i(4, oh5Var3.computeSize());
                this.f414957g.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f414958h;
            if (oh5Var4 != null) {
                aVar.i(5, oh5Var4.computeSize());
                this.f414958h.writeFields(aVar);
            }
            oh5 oh5Var5 = this.f414959i;
            if (oh5Var5 != null) {
                aVar.i(6, oh5Var5.computeSize());
                this.f414959i.writeFields(aVar);
            }
            oh5 oh5Var6 = this.f414960m;
            if (oh5Var6 != null) {
                aVar.i(7, oh5Var6.computeSize());
                this.f414960m.writeFields(aVar);
            }
            oh5 oh5Var7 = this.f414961n;
            if (oh5Var7 != null) {
                aVar.i(8, oh5Var7.computeSize());
                this.f414961n.writeFields(aVar);
            }
            oh5 oh5Var8 = this.f414962o;
            if (oh5Var8 != null) {
                aVar.i(9, oh5Var8.computeSize());
                this.f414962o.writeFields(aVar);
            }
            oh5 oh5Var9 = this.f414963p;
            if (oh5Var9 != null) {
                aVar.i(10, oh5Var9.computeSize());
                this.f414963p.writeFields(aVar);
            }
            oh5 oh5Var10 = this.f414964q;
            if (oh5Var10 != null) {
                aVar.i(11, oh5Var10.computeSize());
                this.f414964q.writeFields(aVar);
            }
            oh5 oh5Var11 = this.f414965r;
            if (oh5Var11 != null) {
                aVar.i(12, oh5Var11.computeSize());
                this.f414965r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414954d) + 0;
            oh5 oh5Var12 = this.f414955e;
            if (oh5Var12 != null) {
                iE += gl5.a.i(2, oh5Var12.computeSize());
            }
            oh5 oh5Var13 = this.f414956f;
            if (oh5Var13 != null) {
                iE += gl5.a.i(3, oh5Var13.computeSize());
            }
            oh5 oh5Var14 = this.f414957g;
            if (oh5Var14 != null) {
                iE += gl5.a.i(4, oh5Var14.computeSize());
            }
            oh5 oh5Var15 = this.f414958h;
            if (oh5Var15 != null) {
                iE += gl5.a.i(5, oh5Var15.computeSize());
            }
            oh5 oh5Var16 = this.f414959i;
            if (oh5Var16 != null) {
                iE += gl5.a.i(6, oh5Var16.computeSize());
            }
            oh5 oh5Var17 = this.f414960m;
            if (oh5Var17 != null) {
                iE += gl5.a.i(7, oh5Var17.computeSize());
            }
            oh5 oh5Var18 = this.f414961n;
            if (oh5Var18 != null) {
                iE += gl5.a.i(8, oh5Var18.computeSize());
            }
            oh5 oh5Var19 = this.f414962o;
            if (oh5Var19 != null) {
                iE += gl5.a.i(9, oh5Var19.computeSize());
            }
            oh5 oh5Var20 = this.f414963p;
            if (oh5Var20 != null) {
                iE += gl5.a.i(10, oh5Var20.computeSize());
            }
            oh5 oh5Var21 = this.f414964q;
            if (oh5Var21 != null) {
                iE += gl5.a.i(11, oh5Var21.computeSize());
            }
            oh5 oh5Var22 = this.f414965r;
            return oh5Var22 != null ? iE + gl5.a.i(12, oh5Var22.computeSize()) : iE;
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
        y65 y65Var = (y65) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y65Var.f414954d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var23 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var23.b(bArr);
                    }
                    y65Var.f414955e = oh5Var23;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    oh5 oh5Var24 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var24.b(bArr2);
                    }
                    y65Var.f414956f = oh5Var24;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    oh5 oh5Var25 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var25.b(bArr3);
                    }
                    y65Var.f414957g = oh5Var25;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    oh5 oh5Var26 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var26.b(bArr4);
                    }
                    y65Var.f414958h = oh5Var26;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    oh5 oh5Var27 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var27.b(bArr5);
                    }
                    y65Var.f414959i = oh5Var27;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    oh5 oh5Var28 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var28.b(bArr6);
                    }
                    y65Var.f414960m = oh5Var28;
                }
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    oh5 oh5Var29 = new oh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oh5Var29.b(bArr7);
                    }
                    y65Var.f414961n = oh5Var29;
                }
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    oh5 oh5Var30 = new oh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        oh5Var30.b(bArr8);
                    }
                    y65Var.f414962o = oh5Var30;
                }
                return 0;
            case 10:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    oh5 oh5Var31 = new oh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        oh5Var31.b(bArr9);
                    }
                    y65Var.f414963p = oh5Var31;
                }
                return 0;
            case 11:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    oh5 oh5Var32 = new oh5();
                    if (bArr10 != null && bArr10.length > 0) {
                        oh5Var32.b(bArr10);
                    }
                    y65Var.f414964q = oh5Var32;
                }
                return 0;
            case 12:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    oh5 oh5Var33 = new oh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        oh5Var33.b(bArr11);
                    }
                    y65Var.f414965r = oh5Var33;
                }
                return 0;
            default:
                return -1;
        }
    }
}
