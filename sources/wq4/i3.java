package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public kc5 f401303d;

    /* renamed from: e, reason: collision with root package name */
    public kc5 f401304e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) fVar;
        return oy0.f.a(this.f401303d, i3Var.f401303d) && oy0.f.a(this.f401304e, i3Var.f401304e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kc5 kc5Var = this.f401303d;
            if (kc5Var != null) {
                aVar.i(1, kc5Var.computeSize());
                this.f401303d.writeFields(aVar);
            }
            kc5 kc5Var2 = this.f401304e;
            if (kc5Var2 != null) {
                aVar.i(2, kc5Var2.computeSize());
                this.f401304e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kc5 kc5Var3 = this.f401303d;
            int i17 = kc5Var3 != null ? 0 + gl5.a.i(1, kc5Var3.computeSize()) : 0;
            kc5 kc5Var4 = this.f401304e;
            return kc5Var4 != null ? i17 + gl5.a.i(2, kc5Var4.computeSize()) : i17;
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
        i3 i3Var = (i3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kc5 kc5Var5 = new kc5();
                if (bArr != null && bArr.length > 0) {
                    kc5Var5.parseFrom(bArr);
                }
                i3Var.f401303d = kc5Var5;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            kc5 kc5Var6 = new kc5();
            if (bArr2 != null && bArr2.length > 0) {
                kc5Var6.parseFrom(bArr2);
            }
            i3Var.f401304e = kc5Var6;
        }
        return 0;
    }
}
