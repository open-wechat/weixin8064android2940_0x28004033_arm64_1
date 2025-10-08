package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ji f402720d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f402721e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jw2)) {
            return false;
        }
        jw2 jw2Var = (jw2) fVar;
        return oy0.f.a(this.f402720d, jw2Var.f402720d) && oy0.f.a(this.f402721e, jw2Var.f402721e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ji jiVar = this.f402720d;
            if (jiVar != null) {
                aVar.i(1, jiVar.computeSize());
                this.f402720d.writeFields(aVar);
            }
            aVar.g(2, 8, this.f402721e);
            return 0;
        }
        if (i16 == 1) {
            ji jiVar2 = this.f402720d;
            return (jiVar2 != null ? 0 + gl5.a.i(1, jiVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.f402721e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402721e.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        jw2 jw2Var = (jw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ji jiVar3 = new ji();
                if (bArr2 != null && bArr2.length > 0) {
                    jiVar3.parseFrom(bArr2);
                }
                jw2Var.f402720d = jiVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            mi miVar = new mi();
            if (bArr3 != null && bArr3.length > 0) {
                miVar.parseFrom(bArr3);
            }
            jw2Var.f402721e.add(miVar);
        }
        return 0;
    }
}
