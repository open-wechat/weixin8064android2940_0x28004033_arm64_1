package xt2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f427623d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f427624e;

    /* renamed from: f, reason: collision with root package name */
    public e f427625f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f427623d, gVar.f427623d) && oy0.f.a(Boolean.valueOf(this.f427624e), Boolean.valueOf(gVar.f427624e)) && oy0.f.a(this.f427625f, gVar.f427625f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f427623d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f427624e);
            e eVar = this.f427625f;
            if (eVar != null) {
                aVar.i(3, eVar.computeSize());
                this.f427625f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f427623d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.a(2, this.f427624e);
            e eVar2 = this.f427625f;
            return eVar2 != null ? iJ + gl5.a.i(3, eVar2.computeSize()) : iJ;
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gVar.f427623d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gVar.f427624e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            e eVar3 = new e();
            if (bArr != null && bArr.length > 0) {
                eVar3.parseFrom(bArr);
            }
            gVar.f427625f = eVar3;
        }
        return 0;
    }
}
