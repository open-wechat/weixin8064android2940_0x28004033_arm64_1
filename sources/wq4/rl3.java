package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rl3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bp3 f409154d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f409155e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rl3)) {
            return false;
        }
        rl3 rl3Var = (rl3) fVar;
        return oy0.f.a(this.f409154d, rl3Var.f409154d) && oy0.f.a(this.f409155e, rl3Var.f409155e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bp3 bp3Var = this.f409154d;
            if (bp3Var != null) {
                aVar.i(1, bp3Var.computeSize());
                this.f409154d.writeFields(aVar);
            }
            g86 g86Var = this.f409155e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f409155e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bp3 bp3Var2 = this.f409154d;
            int i17 = bp3Var2 != null ? 0 + gl5.a.i(1, bp3Var2.computeSize()) : 0;
            g86 g86Var2 = this.f409155e;
            return g86Var2 != null ? i17 + gl5.a.i(2, g86Var2.computeSize()) : i17;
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
        rl3 rl3Var = (rl3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                bp3 bp3Var3 = new bp3();
                if (bArr != null && bArr.length > 0) {
                    bp3Var3.parseFrom(bArr);
                }
                rl3Var.f409154d = bp3Var3;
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
            g86 g86Var3 = new g86();
            if (bArr2 != null && bArr2.length > 0) {
                g86Var3.parseFrom(bArr2);
            }
            rl3Var.f409155e = g86Var3;
        }
        return 0;
    }
}
