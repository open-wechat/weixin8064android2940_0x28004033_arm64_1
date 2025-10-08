package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ih4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public gh4 f401585d;

    /* renamed from: e, reason: collision with root package name */
    public i72 f401586e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ih4)) {
            return false;
        }
        ih4 ih4Var = (ih4) fVar;
        return oy0.f.a(this.f401585d, ih4Var.f401585d) && oy0.f.a(this.f401586e, ih4Var.f401586e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            gh4 gh4Var = this.f401585d;
            if (gh4Var != null) {
                aVar.i(1, gh4Var.computeSize());
                this.f401585d.writeFields(aVar);
            }
            i72 i72Var = this.f401586e;
            if (i72Var != null) {
                aVar.i(2, i72Var.computeSize());
                this.f401586e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            gh4 gh4Var2 = this.f401585d;
            int i17 = gh4Var2 != null ? 0 + gl5.a.i(1, gh4Var2.computeSize()) : 0;
            i72 i72Var2 = this.f401586e;
            return i72Var2 != null ? i17 + gl5.a.i(2, i72Var2.computeSize()) : i17;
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
        ih4 ih4Var = (ih4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                gh4 gh4Var3 = new gh4();
                if (bArr != null && bArr.length > 0) {
                    gh4Var3.parseFrom(bArr);
                }
                ih4Var.f401585d = gh4Var3;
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
            i72 i72Var3 = new i72();
            if (bArr2 != null && bArr2.length > 0) {
                i72Var3.parseFrom(bArr2);
            }
            ih4Var.f401586e = i72Var3;
        }
        return 0;
    }
}
