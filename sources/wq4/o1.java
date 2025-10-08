package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class o1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f406179d;

    /* renamed from: e, reason: collision with root package name */
    public p1 f406180e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) fVar;
        return oy0.f.a(Boolean.valueOf(this.f406179d), Boolean.valueOf(o1Var.f406179d)) && oy0.f.a(this.f406180e, o1Var.f406180e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f406179d);
            p1 p1Var = this.f406180e;
            if (p1Var != null) {
                aVar.i(2, p1Var.computeSize());
                this.f406180e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f406179d) + 0;
            p1 p1Var2 = this.f406180e;
            return p1Var2 != null ? iA + gl5.a.i(2, p1Var2.computeSize()) : iA;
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
        o1 o1Var = (o1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o1Var.f406179d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            p1 p1Var3 = new p1();
            if (bArr != null && bArr.length > 0) {
                p1Var3.parseFrom(bArr);
            }
            o1Var.f406180e = p1Var3;
        }
        return 0;
    }
}
