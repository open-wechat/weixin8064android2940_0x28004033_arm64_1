package ks1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public i f293908d;

    /* renamed from: e, reason: collision with root package name */
    public i f293909e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.f293908d, hVar.f293908d) && oy0.f.a(this.f293909e, hVar.f293909e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            i iVar = this.f293908d;
            if (iVar != null) {
                aVar.i(1, iVar.computeSize());
                this.f293908d.writeFields(aVar);
            }
            i iVar2 = this.f293909e;
            if (iVar2 != null) {
                aVar.i(2, iVar2.computeSize());
                this.f293909e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            i iVar3 = this.f293908d;
            int i17 = iVar3 != null ? 0 + gl5.a.i(1, iVar3.computeSize()) : 0;
            i iVar4 = this.f293909e;
            return iVar4 != null ? i17 + gl5.a.i(2, iVar4.computeSize()) : i17;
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
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                i iVar5 = new i();
                if (bArr != null && bArr.length > 0) {
                    iVar5.parseFrom(bArr);
                }
                hVar.f293908d = iVar5;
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
            i iVar6 = new i();
            if (bArr2 != null && bArr2.length > 0) {
                iVar6.parseFrom(bArr2);
            }
            hVar.f293909e = iVar6;
        }
        return 0;
    }
}
