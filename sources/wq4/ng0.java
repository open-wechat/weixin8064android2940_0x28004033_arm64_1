package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ng0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public og0 f405635d;

    /* renamed from: e, reason: collision with root package name */
    public mg0 f405636e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ng0)) {
            return false;
        }
        ng0 ng0Var = (ng0) fVar;
        return oy0.f.a(this.f405635d, ng0Var.f405635d) && oy0.f.a(this.f405636e, ng0Var.f405636e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            og0 og0Var = this.f405635d;
            if (og0Var != null) {
                aVar.i(1, og0Var.computeSize());
                this.f405635d.writeFields(aVar);
            }
            mg0 mg0Var = this.f405636e;
            if (mg0Var != null) {
                aVar.i(2, mg0Var.computeSize());
                this.f405636e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            og0 og0Var2 = this.f405635d;
            int i17 = og0Var2 != null ? 0 + gl5.a.i(1, og0Var2.computeSize()) : 0;
            mg0 mg0Var2 = this.f405636e;
            return mg0Var2 != null ? i17 + gl5.a.i(2, mg0Var2.computeSize()) : i17;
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
        ng0 ng0Var = (ng0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                og0 og0Var3 = new og0();
                if (bArr != null && bArr.length > 0) {
                    og0Var3.parseFrom(bArr);
                }
                ng0Var.f405635d = og0Var3;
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
            mg0 mg0Var3 = new mg0();
            if (bArr2 != null && bArr2.length > 0) {
                mg0Var3.parseFrom(bArr2);
            }
            ng0Var.f405636e = mg0Var3;
        }
        return 0;
    }
}
