package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400890d;

    /* renamed from: e, reason: collision with root package name */
    public t50 f400891e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hl5)) {
            return false;
        }
        hl5 hl5Var = (hl5) fVar;
        return oy0.f.a(this.f400890d, hl5Var.f400890d) && oy0.f.a(this.f400891e, hl5Var.f400891e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400890d;
            if (str != null) {
                aVar.j(1, str);
            }
            t50 t50Var = this.f400891e;
            if (t50Var != null) {
                aVar.i(2, t50Var.computeSize());
                this.f400891e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f400890d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            t50 t50Var2 = this.f400891e;
            return t50Var2 != null ? iJ + gl5.a.i(2, t50Var2.computeSize()) : iJ;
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
        hl5 hl5Var = (hl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hl5Var.f400890d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            t50 t50Var3 = new t50();
            if (bArr != null && bArr.length > 0) {
                t50Var3.parseFrom(bArr);
            }
            hl5Var.f400891e = t50Var3;
        }
        return 0;
    }
}
