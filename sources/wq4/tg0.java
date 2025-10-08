package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ug0 f410738d;

    /* renamed from: e, reason: collision with root package name */
    public sg0 f410739e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tg0)) {
            return false;
        }
        tg0 tg0Var = (tg0) fVar;
        return oy0.f.a(this.f410738d, tg0Var.f410738d) && oy0.f.a(this.f410739e, tg0Var.f410739e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ug0 ug0Var = this.f410738d;
            if (ug0Var != null) {
                aVar.i(1, ug0Var.computeSize());
                this.f410738d.writeFields(aVar);
            }
            sg0 sg0Var = this.f410739e;
            if (sg0Var != null) {
                aVar.i(2, sg0Var.computeSize());
                this.f410739e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ug0 ug0Var2 = this.f410738d;
            int i17 = ug0Var2 != null ? 0 + gl5.a.i(1, ug0Var2.computeSize()) : 0;
            sg0 sg0Var2 = this.f410739e;
            return sg0Var2 != null ? i17 + gl5.a.i(2, sg0Var2.computeSize()) : i17;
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
        tg0 tg0Var = (tg0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ug0 ug0Var3 = new ug0();
                if (bArr != null && bArr.length > 0) {
                    ug0Var3.parseFrom(bArr);
                }
                tg0Var.f410738d = ug0Var3;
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
            sg0 sg0Var3 = new sg0();
            if (bArr2 != null && bArr2.length > 0) {
                sg0Var3.parseFrom(bArr2);
            }
            tg0Var.f410739e = sg0Var3;
        }
        return 0;
    }
}
