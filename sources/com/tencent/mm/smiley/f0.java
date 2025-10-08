package com.tencent.mm.smiley;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class f0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public LinkedList f182764d = new LinkedList();

    /* renamed from: e */
    public LinkedList f182765e = new LinkedList();

    /* renamed from: f */
    public LinkedList f182766f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(this.f182764d, f0Var.f182764d) && oy0.f.a(this.f182765e, f0Var.f182765e) && oy0.f.a(this.f182766f, f0Var.f182766f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f182764d);
            aVar.g(2, 8, this.f182765e);
            aVar.g(3, 8, this.f182766f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f182764d) + 0 + gl5.a.g(2, 8, this.f182765e) + gl5.a.g(3, 8, this.f182766f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f182764d.clear();
            this.f182765e.clear();
            this.f182766f.clear();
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
        f0 f0Var = (f0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                c cVar = new c();
                if (bArr2 != null && bArr2.length > 0) {
                    cVar.parseFrom(bArr2);
                }
                f0Var.f182764d.add(cVar);
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                z1 z1Var = new z1();
                if (bArr3 != null && bArr3.length > 0) {
                    z1Var.parseFrom(bArr3);
                }
                f0Var.f182765e.add(z1Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            e1 e1Var = new e1();
            if (bArr4 != null && bArr4.length > 0) {
                e1Var.parseFrom(bArr4);
            }
            f0Var.f182766f.add(e1Var);
        }
        return 0;
    }
}
