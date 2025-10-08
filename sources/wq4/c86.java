package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396231d;

    /* renamed from: e, reason: collision with root package name */
    public ve6 f396232e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c86)) {
            return false;
        }
        c86 c86Var = (c86) fVar;
        return oy0.f.a(this.f396231d, c86Var.f396231d) && oy0.f.a(this.f396232e, c86Var.f396232e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396231d;
            if (str != null) {
                aVar.j(1, str);
            }
            ve6 ve6Var = this.f396232e;
            if (ve6Var != null) {
                aVar.i(2, ve6Var.computeSize());
                this.f396232e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396231d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            ve6 ve6Var2 = this.f396232e;
            return ve6Var2 != null ? iJ + gl5.a.i(2, ve6Var2.computeSize()) : iJ;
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
        c86 c86Var = (c86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c86Var.f396231d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ve6 ve6Var3 = new ve6();
            if (bArr != null && bArr.length > 0) {
                ve6Var3.parseFrom(bArr);
            }
            c86Var.f396232e = ve6Var3;
        }
        return 0;
    }
}
