package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class u46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f411330d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f411331e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u46)) {
            return false;
        }
        u46 u46Var = (u46) fVar;
        return oy0.f.a(this.f411330d, u46Var.f411330d) && oy0.f.a(this.f411331e, u46Var.f411331e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f411330d);
            aVar.g(2, 8, this.f411331e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f411330d) + 0 + gl5.a.g(2, 8, this.f411331e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411330d.clear();
            this.f411331e.clear();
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
        u46 u46Var = (u46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                v46 v46Var = new v46();
                if (bArr2 != null && bArr2.length > 0) {
                    v46Var.parseFrom(bArr2);
                }
                u46Var.f411330d.add(v46Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            v46 v46Var2 = new v46();
            if (bArr3 != null && bArr3.length > 0) {
                v46Var2.parseFrom(bArr3);
            }
            u46Var.f411331e.add(v46Var2);
        }
        return 0;
    }
}
