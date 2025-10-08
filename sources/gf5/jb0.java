package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class jb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public mc0 f241285d;

    /* renamed from: e */
    public int f241286e;

    /* renamed from: f */
    public mc0 f241287f;

    /* renamed from: g */
    public mc0 f241288g;

    /* renamed from: h */
    public mc0 f241289h;

    /* renamed from: i */
    public mc0 f241290i;

    /* renamed from: m */
    public mc0 f241291m;

    /* renamed from: n */
    public final boolean[] f241292n = new boolean[8];

    static {
        new jb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jb0)) {
            return false;
        }
        jb0 jb0Var = (jb0) fVar;
        return oy0.f.a(this.f241285d, jb0Var.f241285d) && oy0.f.a(Integer.valueOf(this.f241286e), Integer.valueOf(jb0Var.f241286e)) && oy0.f.a(this.f241287f, jb0Var.f241287f) && oy0.f.a(this.f241288g, jb0Var.f241288g) && oy0.f.a(this.f241289h, jb0Var.f241289h) && oy0.f.a(this.f241290i, jb0Var.f241290i) && oy0.f.a(this.f241291m, jb0Var.f241291m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f241292n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            mc0 mc0Var = this.f241285d;
            if (mc0Var != null && zArr[1]) {
                aVar.i(1, mc0Var.computeSize());
                this.f241285d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241286e);
            }
            mc0 mc0Var2 = this.f241287f;
            if (mc0Var2 != null && zArr[3]) {
                aVar.i(3, mc0Var2.computeSize());
                this.f241287f.writeFields(aVar);
            }
            mc0 mc0Var3 = this.f241288g;
            if (mc0Var3 != null && zArr[4]) {
                aVar.i(4, mc0Var3.computeSize());
                this.f241288g.writeFields(aVar);
            }
            mc0 mc0Var4 = this.f241289h;
            if (mc0Var4 != null && zArr[5]) {
                aVar.i(5, mc0Var4.computeSize());
                this.f241289h.writeFields(aVar);
            }
            mc0 mc0Var5 = this.f241290i;
            if (mc0Var5 != null && zArr[6]) {
                aVar.i(6, mc0Var5.computeSize());
                this.f241290i.writeFields(aVar);
            }
            mc0 mc0Var6 = this.f241291m;
            if (mc0Var6 != null && zArr[7]) {
                aVar.i(7, mc0Var6.computeSize());
                this.f241291m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            mc0 mc0Var7 = this.f241285d;
            if (mc0Var7 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, mc0Var7.computeSize());
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f241286e);
            }
            mc0 mc0Var8 = this.f241287f;
            if (mc0Var8 != null && zArr[3]) {
                i17 += gl5.a.i(3, mc0Var8.computeSize());
            }
            mc0 mc0Var9 = this.f241288g;
            if (mc0Var9 != null && zArr[4]) {
                i17 += gl5.a.i(4, mc0Var9.computeSize());
            }
            mc0 mc0Var10 = this.f241289h;
            if (mc0Var10 != null && zArr[5]) {
                i17 += gl5.a.i(5, mc0Var10.computeSize());
            }
            mc0 mc0Var11 = this.f241290i;
            if (mc0Var11 != null && zArr[6]) {
                i17 += gl5.a.i(6, mc0Var11.computeSize());
            }
            mc0 mc0Var12 = this.f241291m;
            return (mc0Var12 == null || !zArr[7]) ? i17 : i17 + gl5.a.i(7, mc0Var12.computeSize());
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    mc0 mc0Var13 = new mc0();
                    if (bArr != null && bArr.length > 0) {
                        mc0Var13.parseFrom(bArr);
                    }
                    this.f241285d = mc0Var13;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f241286e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    mc0 mc0Var14 = new mc0();
                    if (bArr2 != null && bArr2.length > 0) {
                        mc0Var14.parseFrom(bArr2);
                    }
                    this.f241287f = mc0Var14;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    mc0 mc0Var15 = new mc0();
                    if (bArr3 != null && bArr3.length > 0) {
                        mc0Var15.parseFrom(bArr3);
                    }
                    this.f241288g = mc0Var15;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    mc0 mc0Var16 = new mc0();
                    if (bArr4 != null && bArr4.length > 0) {
                        mc0Var16.parseFrom(bArr4);
                    }
                    this.f241289h = mc0Var16;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    mc0 mc0Var17 = new mc0();
                    if (bArr5 != null && bArr5.length > 0) {
                        mc0Var17.parseFrom(bArr5);
                    }
                    this.f241290i = mc0Var17;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    mc0 mc0Var18 = new mc0();
                    if (bArr6 != null && bArr6.length > 0) {
                        mc0Var18.parseFrom(bArr6);
                    }
                    this.f241291m = mc0Var18;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (jb0) super.parseFrom(bArr);
    }
}
