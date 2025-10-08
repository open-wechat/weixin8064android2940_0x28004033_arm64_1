package ew2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f224369d;

    /* renamed from: e */
    public long f224370e;

    /* renamed from: f */
    public m f224371f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Long.valueOf(this.f224369d), Long.valueOf(cVar.f224369d)) && oy0.f.a(Long.valueOf(this.f224370e), Long.valueOf(cVar.f224370e)) && oy0.f.a(this.f224371f, cVar.f224371f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f224369d);
            aVar.h(2, this.f224370e);
            m mVar = this.f224371f;
            if (mVar != null) {
                aVar.i(3, mVar.computeSize());
                this.f224371f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f224369d) + 0 + gl5.a.h(2, this.f224370e);
            m mVar2 = this.f224371f;
            return mVar2 != null ? iH + gl5.a.i(3, mVar2.computeSize()) : iH;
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cVar.f224369d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cVar.f224370e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            m mVar3 = new m();
            if (bArr != null && bArr.length > 0) {
                mVar3.parseFrom(bArr);
            }
            cVar.f224371f = mVar3;
        }
        return 0;
    }
}
