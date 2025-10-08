package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w93 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413214d;

    /* renamed from: e, reason: collision with root package name */
    public ko6 f413215e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w93)) {
            return false;
        }
        w93 w93Var = (w93) fVar;
        return oy0.f.a(this.f413214d, w93Var.f413214d) && oy0.f.a(this.f413215e, w93Var.f413215e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413214d;
            if (str != null) {
                aVar.j(1, str);
            }
            ko6 ko6Var = this.f413215e;
            if (ko6Var != null) {
                aVar.i(2, ko6Var.computeSize());
                this.f413215e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f413214d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            ko6 ko6Var2 = this.f413215e;
            return ko6Var2 != null ? iJ + gl5.a.i(2, ko6Var2.computeSize()) : iJ;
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
        w93 w93Var = (w93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w93Var.f413214d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ko6 ko6Var3 = new ko6();
            if (bArr != null && bArr.length > 0) {
                ko6Var3.parseFrom(bArr);
            }
            w93Var.f413215e = ko6Var3;
        }
        return 0;
    }
}
