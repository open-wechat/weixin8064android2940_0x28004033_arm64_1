package of3;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public j f319335d;

    /* renamed from: e, reason: collision with root package name */
    public String f319336e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.f319335d, fVar2.f319335d) && oy0.f.a(this.f319336e, fVar2.f319336e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            j jVar = this.f319335d;
            if (jVar != null) {
                aVar.i(1, jVar.computeSize());
                this.f319335d.writeFields(aVar);
            }
            String str = this.f319336e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            j jVar2 = this.f319335d;
            int i17 = jVar2 != null ? 0 + gl5.a.i(1, jVar2.computeSize()) : 0;
            String str2 = this.f319336e;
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            fVar.f319336e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            j jVar3 = new j();
            if (bArr != null && bArr.length > 0) {
                jVar3.parseFrom(bArr);
            }
            fVar.f319335d = jVar3;
        }
        return 0;
    }
}
