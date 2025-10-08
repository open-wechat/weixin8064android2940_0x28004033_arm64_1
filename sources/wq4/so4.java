package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class so4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f410051d;

    /* renamed from: e, reason: collision with root package name */
    public l24 f410052e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof so4)) {
            return false;
        }
        so4 so4Var = (so4) fVar;
        return oy0.f.a(Long.valueOf(this.f410051d), Long.valueOf(so4Var.f410051d)) && oy0.f.a(this.f410052e, so4Var.f410052e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f410051d);
            l24 l24Var = this.f410052e;
            if (l24Var != null) {
                aVar.i(2, l24Var.computeSize());
                this.f410052e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f410051d) + 0;
            l24 l24Var2 = this.f410052e;
            return l24Var2 != null ? iH + gl5.a.i(2, l24Var2.computeSize()) : iH;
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
        so4 so4Var = (so4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            so4Var.f410051d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            l24 l24Var3 = new l24();
            if (bArr != null && bArr.length > 0) {
                l24Var3.parseFrom(bArr);
            }
            so4Var.f410052e = l24Var3;
        }
        return 0;
    }
}
