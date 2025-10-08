package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ld4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403972d;

    /* renamed from: e, reason: collision with root package name */
    public do4 f403973e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ld4)) {
            return false;
        }
        ld4 ld4Var = (ld4) fVar;
        return oy0.f.a(this.f403972d, ld4Var.f403972d) && oy0.f.a(this.f403973e, ld4Var.f403973e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403972d;
            if (str != null) {
                aVar.j(1, str);
            }
            do4 do4Var = this.f403973e;
            if (do4Var != null) {
                aVar.i(2, do4Var.computeSize());
                this.f403973e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f403972d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            do4 do4Var2 = this.f403973e;
            return do4Var2 != null ? iJ + gl5.a.i(2, do4Var2.computeSize()) : iJ;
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
        ld4 ld4Var = (ld4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ld4Var.f403972d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            do4 do4Var3 = new do4();
            if (bArr != null && bArr.length > 0) {
                do4Var3.parseFrom(bArr);
            }
            ld4Var.f403973e = do4Var3;
        }
        return 0;
    }
}
