package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yh5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f415201d;

    /* renamed from: e, reason: collision with root package name */
    public ca4 f415202e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yh5)) {
            return false;
        }
        yh5 yh5Var = (yh5) fVar;
        return oy0.f.a(Boolean.valueOf(this.f415201d), Boolean.valueOf(yh5Var.f415201d)) && oy0.f.a(this.f415202e, yh5Var.f415202e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f415201d);
            ca4 ca4Var = this.f415202e;
            if (ca4Var != null) {
                aVar.i(2, ca4Var.computeSize());
                this.f415202e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f415201d) + 0;
            ca4 ca4Var2 = this.f415202e;
            return ca4Var2 != null ? iA + gl5.a.i(2, ca4Var2.computeSize()) : iA;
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
        yh5 yh5Var = (yh5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yh5Var.f415201d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ca4 ca4Var3 = new ca4();
            if (bArr != null && bArr.length > 0) {
                ca4Var3.parseFrom(bArr);
            }
            yh5Var.f415202e = ca4Var3;
        }
        return 0;
    }
}
