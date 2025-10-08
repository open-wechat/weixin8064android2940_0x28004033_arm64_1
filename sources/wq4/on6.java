package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class on6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nn6 f406691d;

    /* renamed from: e, reason: collision with root package name */
    public int f406692e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof on6)) {
            return false;
        }
        on6 on6Var = (on6) fVar;
        return oy0.f.a(this.f406691d, on6Var.f406691d) && oy0.f.a(Integer.valueOf(this.f406692e), Integer.valueOf(on6Var.f406692e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nn6 nn6Var = this.f406691d;
            if (nn6Var != null) {
                aVar.i(1, nn6Var.computeSize());
                this.f406691d.writeFields(aVar);
            }
            aVar.e(2, this.f406692e);
            return 0;
        }
        if (i16 == 1) {
            nn6 nn6Var2 = this.f406691d;
            return (nn6Var2 != null ? 0 + gl5.a.i(1, nn6Var2.computeSize()) : 0) + gl5.a.e(2, this.f406692e);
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
        on6 on6Var = (on6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            on6Var.f406692e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nn6 nn6Var3 = new nn6();
            if (bArr != null && bArr.length > 0) {
                nn6Var3.parseFrom(bArr);
            }
            on6Var.f406691d = nn6Var3;
        }
        return 0;
    }
}
