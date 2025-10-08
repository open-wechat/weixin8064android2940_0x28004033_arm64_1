package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400429d;

    /* renamed from: e */
    public h f400430e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(this.f400429d, h0Var.f400429d) && oy0.f.a(this.f400430e, h0Var.f400430e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400429d;
            if (str != null) {
                aVar.j(1, str);
            }
            h hVar = this.f400430e;
            if (hVar != null) {
                aVar.i(2, hVar.computeSize());
                this.f400430e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f400429d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            h hVar2 = this.f400430e;
            return hVar2 != null ? iJ + gl5.a.i(2, hVar2.computeSize()) : iJ;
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
        h0 h0Var = (h0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h0Var.f400429d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            h hVar3 = new h();
            if (bArr != null && bArr.length > 0) {
                hVar3.parseFrom(bArr);
            }
            h0Var.f400430e = hVar3;
        }
        return 0;
    }
}
