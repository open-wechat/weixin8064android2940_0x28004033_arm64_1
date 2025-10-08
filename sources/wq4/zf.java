package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zf extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f415963d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415964e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zf)) {
            return false;
        }
        zf zfVar = (zf) fVar;
        return oy0.f.a(this.BaseRequest, zfVar.BaseRequest) && oy0.f.a(Long.valueOf(this.f415963d), Long.valueOf(zfVar.f415963d)) && oy0.f.a(this.f415964e, zfVar.f415964e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.h(2, this.f415963d);
            com.tencent.mm.protobuf.g gVar = this.f415964e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f415963d);
            com.tencent.mm.protobuf.g gVar2 = this.f415964e;
            return gVar2 != null ? i17 + gl5.a.b(3, gVar2) : i17;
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
        zf zfVar = (zf) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                zfVar.f415963d = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            zfVar.f415964e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            zfVar.BaseRequest = jdVar3;
        }
        return 0;
    }
}
