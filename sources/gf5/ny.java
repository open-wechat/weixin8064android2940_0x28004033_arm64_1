package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ny extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public dx f242851d;

    /* renamed from: e */
    public s20 f242852e;

    /* renamed from: f */
    public p20 f242853f;

    /* renamed from: g */
    public o10 f242854g;

    /* renamed from: h */
    public r20 f242855h;

    /* renamed from: i */
    public final boolean[] f242856i = new boolean[6];

    static {
        new ny();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ny parseFrom(byte[] bArr) {
        return (ny) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ny)) {
            return false;
        }
        ny nyVar = (ny) fVar;
        return oy0.f.a(this.f242851d, nyVar.f242851d) && oy0.f.a(this.f242852e, nyVar.f242852e) && oy0.f.a(this.f242853f, nyVar.f242853f) && oy0.f.a(this.f242854g, nyVar.f242854g) && oy0.f.a(this.f242855h, nyVar.f242855h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ny();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242856i;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            dx dxVar = this.f242851d;
            if (dxVar != null && zArr[1]) {
                aVar.i(1, dxVar.computeSize());
                this.f242851d.writeFields(aVar);
            }
            s20 s20Var = this.f242852e;
            if (s20Var != null && zArr[2]) {
                aVar.i(2, s20Var.computeSize());
                this.f242852e.writeFields(aVar);
            }
            p20 p20Var = this.f242853f;
            if (p20Var != null && zArr[3]) {
                aVar.i(3, p20Var.computeSize());
                this.f242853f.writeFields(aVar);
            }
            o10 o10Var = this.f242854g;
            if (o10Var != null && zArr[4]) {
                aVar.i(4, o10Var.computeSize());
                this.f242854g.writeFields(aVar);
            }
            r20 r20Var = this.f242855h;
            if (r20Var != null && zArr[5]) {
                aVar.i(5, r20Var.computeSize());
                this.f242855h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            dx dxVar2 = this.f242851d;
            if (dxVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, dxVar2.computeSize());
            }
            s20 s20Var2 = this.f242852e;
            if (s20Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, s20Var2.computeSize());
            }
            p20 p20Var2 = this.f242853f;
            if (p20Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, p20Var2.computeSize());
            }
            o10 o10Var2 = this.f242854g;
            if (o10Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, o10Var2.computeSize());
            }
            r20 r20Var2 = this.f242855h;
            return (r20Var2 == null || !zArr[5]) ? i17 : i17 + gl5.a.i(5, r20Var2.computeSize());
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                dx dxVar3 = new dx();
                if (bArr != null && bArr.length > 0) {
                    dxVar3.parseFrom(bArr);
                }
                this.f242851d = dxVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                s20 s20Var3 = new s20();
                if (bArr2 != null && bArr2.length > 0) {
                    s20Var3.parseFrom(bArr2);
                }
                this.f242852e = s20Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                p20 p20Var3 = new p20();
                if (bArr3 != null && bArr3.length > 0) {
                    p20Var3.parseFrom(bArr3);
                }
                this.f242853f = p20Var3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                o10 o10Var3 = new o10();
                if (bArr4 != null && bArr4.length > 0) {
                    o10Var3.parseFrom(bArr4);
                }
                this.f242854g = o10Var3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            r20 r20Var3 = new r20();
            if (bArr5 != null && bArr5.length > 0) {
                r20Var3.parseFrom(bArr5);
            }
            this.f242855h = r20Var3;
        }
        zArr[5] = true;
        return 0;
    }
}
