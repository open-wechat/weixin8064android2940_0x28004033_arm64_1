package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241868d;

    /* renamed from: e, reason: collision with root package name */
    public x5 f241869e;

    /* renamed from: f, reason: collision with root package name */
    public x5 f241870f;

    /* renamed from: g, reason: collision with root package name */
    public x5 f241871g;

    /* renamed from: h, reason: collision with root package name */
    public x5 f241872h;

    /* renamed from: i, reason: collision with root package name */
    public x5 f241873i;

    /* renamed from: m, reason: collision with root package name */
    public x5 f241874m;

    /* renamed from: n, reason: collision with root package name */
    public x5 f241875n;

    /* renamed from: o, reason: collision with root package name */
    public x5 f241876o;

    /* renamed from: p, reason: collision with root package name */
    public int f241877p;

    /* renamed from: q, reason: collision with root package name */
    public int f241878q;

    /* renamed from: r, reason: collision with root package name */
    public int f241879r;

    /* renamed from: s, reason: collision with root package name */
    public int f241880s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f241881t = new boolean[14];

    static {
        new l6();
    }

    public x5 b() {
        return this.f241881t[2] ? this.f241869e : new x5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public l6 parseFrom(byte[] bArr) {
        return (l6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l6)) {
            return false;
        }
        l6 l6Var = (l6) fVar;
        return oy0.f.a(Integer.valueOf(this.f241868d), Integer.valueOf(l6Var.f241868d)) && oy0.f.a(this.f241869e, l6Var.f241869e) && oy0.f.a(this.f241870f, l6Var.f241870f) && oy0.f.a(this.f241871g, l6Var.f241871g) && oy0.f.a(this.f241872h, l6Var.f241872h) && oy0.f.a(this.f241873i, l6Var.f241873i) && oy0.f.a(this.f241874m, l6Var.f241874m) && oy0.f.a(this.f241875n, l6Var.f241875n) && oy0.f.a(this.f241876o, l6Var.f241876o) && oy0.f.a(Integer.valueOf(this.f241877p), Integer.valueOf(l6Var.f241877p)) && oy0.f.a(Integer.valueOf(this.f241878q), Integer.valueOf(l6Var.f241878q)) && oy0.f.a(Integer.valueOf(this.f241879r), Integer.valueOf(l6Var.f241879r)) && oy0.f.a(Integer.valueOf(this.f241880s), Integer.valueOf(l6Var.f241880s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241881t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241868d);
            }
            x5 x5Var = this.f241869e;
            if (x5Var != null && zArr[2]) {
                aVar.i(2, x5Var.computeSize());
                this.f241869e.writeFields(aVar);
            }
            x5 x5Var2 = this.f241870f;
            if (x5Var2 != null && zArr[3]) {
                aVar.i(3, x5Var2.computeSize());
                this.f241870f.writeFields(aVar);
            }
            x5 x5Var3 = this.f241871g;
            if (x5Var3 != null && zArr[4]) {
                aVar.i(4, x5Var3.computeSize());
                this.f241871g.writeFields(aVar);
            }
            x5 x5Var4 = this.f241872h;
            if (x5Var4 != null && zArr[5]) {
                aVar.i(5, x5Var4.computeSize());
                this.f241872h.writeFields(aVar);
            }
            x5 x5Var5 = this.f241873i;
            if (x5Var5 != null && zArr[6]) {
                aVar.i(6, x5Var5.computeSize());
                this.f241873i.writeFields(aVar);
            }
            x5 x5Var6 = this.f241874m;
            if (x5Var6 != null && zArr[7]) {
                aVar.i(7, x5Var6.computeSize());
                this.f241874m.writeFields(aVar);
            }
            x5 x5Var7 = this.f241875n;
            if (x5Var7 != null && zArr[8]) {
                aVar.i(8, x5Var7.computeSize());
                this.f241875n.writeFields(aVar);
            }
            x5 x5Var8 = this.f241876o;
            if (x5Var8 != null && zArr[9]) {
                aVar.i(9, x5Var8.computeSize());
                this.f241876o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241877p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f241878q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f241879r);
            }
            if (!zArr[13]) {
                return 0;
            }
            aVar.e(13, this.f241880s);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241868d) : 0;
            x5 x5Var9 = this.f241869e;
            if (x5Var9 != null && zArr[2]) {
                iE += gl5.a.i(2, x5Var9.computeSize());
            }
            x5 x5Var10 = this.f241870f;
            if (x5Var10 != null && zArr[3]) {
                iE += gl5.a.i(3, x5Var10.computeSize());
            }
            x5 x5Var11 = this.f241871g;
            if (x5Var11 != null && zArr[4]) {
                iE += gl5.a.i(4, x5Var11.computeSize());
            }
            x5 x5Var12 = this.f241872h;
            if (x5Var12 != null && zArr[5]) {
                iE += gl5.a.i(5, x5Var12.computeSize());
            }
            x5 x5Var13 = this.f241873i;
            if (x5Var13 != null && zArr[6]) {
                iE += gl5.a.i(6, x5Var13.computeSize());
            }
            x5 x5Var14 = this.f241874m;
            if (x5Var14 != null && zArr[7]) {
                iE += gl5.a.i(7, x5Var14.computeSize());
            }
            x5 x5Var15 = this.f241875n;
            if (x5Var15 != null && zArr[8]) {
                iE += gl5.a.i(8, x5Var15.computeSize());
            }
            x5 x5Var16 = this.f241876o;
            if (x5Var16 != null && zArr[9]) {
                iE += gl5.a.i(9, x5Var16.computeSize());
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f241877p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f241878q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f241879r);
            }
            return zArr[13] ? iE + gl5.a.e(13, this.f241880s) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f241868d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    x5 x5Var17 = new x5();
                    if (bArr != null && bArr.length > 0) {
                        x5Var17.parseFrom(bArr);
                    }
                    this.f241869e = x5Var17;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    x5 x5Var18 = new x5();
                    if (bArr2 != null && bArr2.length > 0) {
                        x5Var18.parseFrom(bArr2);
                    }
                    this.f241870f = x5Var18;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    x5 x5Var19 = new x5();
                    if (bArr3 != null && bArr3.length > 0) {
                        x5Var19.parseFrom(bArr3);
                    }
                    this.f241871g = x5Var19;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    x5 x5Var20 = new x5();
                    if (bArr4 != null && bArr4.length > 0) {
                        x5Var20.parseFrom(bArr4);
                    }
                    this.f241872h = x5Var20;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    x5 x5Var21 = new x5();
                    if (bArr5 != null && bArr5.length > 0) {
                        x5Var21.parseFrom(bArr5);
                    }
                    this.f241873i = x5Var21;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    x5 x5Var22 = new x5();
                    if (bArr6 != null && bArr6.length > 0) {
                        x5Var22.parseFrom(bArr6);
                    }
                    this.f241874m = x5Var22;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    x5 x5Var23 = new x5();
                    if (bArr7 != null && bArr7.length > 0) {
                        x5Var23.parseFrom(bArr7);
                    }
                    this.f241875n = x5Var23;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    x5 x5Var24 = new x5();
                    if (bArr8 != null && bArr8.length > 0) {
                        x5Var24.parseFrom(bArr8);
                    }
                    this.f241876o = x5Var24;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f241877p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241878q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241879r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f241880s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
