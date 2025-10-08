package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class uz3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public vz3 f412114d;

    /* renamed from: e */
    public qz3 f412115e;

    /* renamed from: f */
    public rz3 f412116f;

    /* renamed from: g */
    public final LinkedList f412117g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uz3)) {
            return false;
        }
        uz3 uz3Var = (uz3) fVar;
        return oy0.f.a(this.f412114d, uz3Var.f412114d) && oy0.f.a(this.f412115e, uz3Var.f412115e) && oy0.f.a(this.f412116f, uz3Var.f412116f) && oy0.f.a(this.f412117g, uz3Var.f412117g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412117g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            vz3 vz3Var = this.f412114d;
            if (vz3Var != null) {
                aVar.i(1, vz3Var.computeSize());
                this.f412114d.writeFields(aVar);
            }
            qz3 qz3Var = this.f412115e;
            if (qz3Var != null) {
                aVar.i(2, qz3Var.computeSize());
                this.f412115e.writeFields(aVar);
            }
            rz3 rz3Var = this.f412116f;
            if (rz3Var != null) {
                aVar.i(3, rz3Var.computeSize());
                this.f412116f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            vz3 vz3Var2 = this.f412114d;
            int i17 = vz3Var2 != null ? 0 + gl5.a.i(1, vz3Var2.computeSize()) : 0;
            qz3 qz3Var2 = this.f412115e;
            if (qz3Var2 != null) {
                i17 += gl5.a.i(2, qz3Var2.computeSize());
            }
            rz3 rz3Var2 = this.f412116f;
            if (rz3Var2 != null) {
                i17 += gl5.a.i(3, rz3Var2.computeSize());
            }
            return i17 + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        uz3 uz3Var = (uz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                vz3 vz3Var3 = new vz3();
                if (bArr2 != null && bArr2.length > 0) {
                    vz3Var3.parseFrom(bArr2);
                }
                uz3Var.f412114d = vz3Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                qz3 qz3Var3 = new qz3();
                if (bArr3 != null && bArr3.length > 0) {
                    qz3Var3.parseFrom(bArr3);
                }
                uz3Var.f412115e = qz3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                rz3 rz3Var3 = new rz3();
                if (bArr4 != null && bArr4.length > 0) {
                    rz3Var3.parseFrom(bArr4);
                }
                uz3Var.f412116f = rz3Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
            sz3 sz3Var = new sz3();
            if (bArr5 != null && bArr5.length > 0) {
                sz3Var.parseFrom(bArr5);
            }
            uz3Var.f412117g.add(sz3Var);
        }
        return 0;
    }
}
