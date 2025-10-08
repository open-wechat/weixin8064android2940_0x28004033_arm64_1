package mv0;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f307241d;

    /* renamed from: e, reason: collision with root package name */
    public h0 f307242e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.f307241d, iVar.f307241d) && oy0.f.a(this.f307242e, iVar.f307242e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f307241d;
            if (str != null) {
                aVar.j(1, str);
            }
            h0 h0Var = this.f307242e;
            if (h0Var != null) {
                aVar.i(2, h0Var.computeSize());
                this.f307242e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f307241d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            h0 h0Var2 = this.f307242e;
            return h0Var2 != null ? iJ + gl5.a.i(2, h0Var2.computeSize()) : iJ;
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
        i iVar = (i) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iVar.f307241d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            h0 h0Var3 = new h0();
            if (bArr != null && bArr.length > 0) {
                h0Var3.parseFrom(bArr);
            }
            iVar.f307242e = h0Var3;
        }
        return 0;
    }
}
