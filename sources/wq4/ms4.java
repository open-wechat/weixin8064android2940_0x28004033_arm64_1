package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ms4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f405126d;

    /* renamed from: e */
    public ls4 f405127e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ms4)) {
            return false;
        }
        ms4 ms4Var = (ms4) fVar;
        return oy0.f.a(this.f405126d, ms4Var.f405126d) && oy0.f.a(this.f405127e, ms4Var.f405127e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405126d;
            if (str != null) {
                aVar.j(1, str);
            }
            ls4 ls4Var = this.f405127e;
            if (ls4Var != null) {
                aVar.i(2, ls4Var.computeSize());
                this.f405127e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f405126d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            ls4 ls4Var2 = this.f405127e;
            return ls4Var2 != null ? iJ + gl5.a.i(2, ls4Var2.computeSize()) : iJ;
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
        ms4 ms4Var = (ms4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ms4Var.f405126d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ls4 ls4Var3 = new ls4();
            if (bArr != null && bArr.length > 0) {
                ls4Var3.parseFrom(bArr);
            }
            ms4Var.f405127e = ls4Var3;
        }
        return 0;
    }
}
