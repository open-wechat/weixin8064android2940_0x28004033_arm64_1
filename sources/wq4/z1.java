package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class z1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public a2 f415676d;

    /* renamed from: e, reason: collision with root package name */
    public a2 f415677e;

    /* renamed from: f, reason: collision with root package name */
    public a2 f415678f;

    /* renamed from: g, reason: collision with root package name */
    public a2 f415679g;

    /* renamed from: h, reason: collision with root package name */
    public a2 f415680h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) fVar;
        return oy0.f.a(this.f415676d, z1Var.f415676d) && oy0.f.a(this.f415677e, z1Var.f415677e) && oy0.f.a(this.f415678f, z1Var.f415678f) && oy0.f.a(this.f415679g, z1Var.f415679g) && oy0.f.a(this.f415680h, z1Var.f415680h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            a2 a2Var = this.f415676d;
            if (a2Var != null) {
                aVar.i(1, a2Var.computeSize());
                this.f415676d.writeFields(aVar);
            }
            a2 a2Var2 = this.f415677e;
            if (a2Var2 != null) {
                aVar.i(2, a2Var2.computeSize());
                this.f415677e.writeFields(aVar);
            }
            a2 a2Var3 = this.f415678f;
            if (a2Var3 != null) {
                aVar.i(3, a2Var3.computeSize());
                this.f415678f.writeFields(aVar);
            }
            a2 a2Var4 = this.f415679g;
            if (a2Var4 != null) {
                aVar.i(4, a2Var4.computeSize());
                this.f415679g.writeFields(aVar);
            }
            a2 a2Var5 = this.f415680h;
            if (a2Var5 != null) {
                aVar.i(5, a2Var5.computeSize());
                this.f415680h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            a2 a2Var6 = this.f415676d;
            int i17 = a2Var6 != null ? 0 + gl5.a.i(1, a2Var6.computeSize()) : 0;
            a2 a2Var7 = this.f415677e;
            if (a2Var7 != null) {
                i17 += gl5.a.i(2, a2Var7.computeSize());
            }
            a2 a2Var8 = this.f415678f;
            if (a2Var8 != null) {
                i17 += gl5.a.i(3, a2Var8.computeSize());
            }
            a2 a2Var9 = this.f415679g;
            if (a2Var9 != null) {
                i17 += gl5.a.i(4, a2Var9.computeSize());
            }
            a2 a2Var10 = this.f415680h;
            return a2Var10 != null ? i17 + gl5.a.i(5, a2Var10.computeSize()) : i17;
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
        z1 z1Var = (z1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                a2 a2Var11 = new a2();
                if (bArr != null && bArr.length > 0) {
                    a2Var11.parseFrom(bArr);
                }
                z1Var.f415676d = a2Var11;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                a2 a2Var12 = new a2();
                if (bArr2 != null && bArr2.length > 0) {
                    a2Var12.parseFrom(bArr2);
                }
                z1Var.f415677e = a2Var12;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                a2 a2Var13 = new a2();
                if (bArr3 != null && bArr3.length > 0) {
                    a2Var13.parseFrom(bArr3);
                }
                z1Var.f415678f = a2Var13;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                a2 a2Var14 = new a2();
                if (bArr4 != null && bArr4.length > 0) {
                    a2Var14.parseFrom(bArr4);
                }
                z1Var.f415679g = a2Var14;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            a2 a2Var15 = new a2();
            if (bArr5 != null && bArr5.length > 0) {
                a2Var15.parseFrom(bArr5);
            }
            z1Var.f415680h = a2Var15;
        }
        return 0;
    }
}
