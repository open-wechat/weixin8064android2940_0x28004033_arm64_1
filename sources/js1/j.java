package js1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public e f283858d;

    /* renamed from: e, reason: collision with root package name */
    public String f283859e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.f283858d, jVar.f283858d) && oy0.f.a(this.f283859e, jVar.f283859e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            e eVar = this.f283858d;
            if (eVar != null) {
                aVar.i(1, eVar.computeSize());
                this.f283858d.writeFields(aVar);
            }
            String str = this.f283859e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            e eVar2 = this.f283858d;
            int i17 = eVar2 != null ? 0 + gl5.a.i(1, eVar2.computeSize()) : 0;
            String str2 = this.f283859e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            jVar.f283859e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            e eVar3 = new e();
            if (bArr != null && bArr.length > 0) {
                eVar3.parseFrom(bArr);
            }
            jVar.f283858d = eVar3;
        }
        return 0;
    }
}
