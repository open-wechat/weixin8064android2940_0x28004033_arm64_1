package js1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f283844d;

    /* renamed from: e, reason: collision with root package name */
    public u f283845e;

    /* renamed from: f, reason: collision with root package name */
    public h f283846f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Boolean.valueOf(this.f283844d), Boolean.valueOf(cVar.f283844d)) && oy0.f.a(this.f283845e, cVar.f283845e) && oy0.f.a(this.f283846f, cVar.f283846f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f283844d);
            u uVar = this.f283845e;
            if (uVar != null) {
                aVar.i(2, uVar.computeSize());
                this.f283845e.writeFields(aVar);
            }
            h hVar = this.f283846f;
            if (hVar != null) {
                aVar.i(3, hVar.computeSize());
                this.f283846f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f283844d) + 0;
            u uVar2 = this.f283845e;
            if (uVar2 != null) {
                iA += gl5.a.i(2, uVar2.computeSize());
            }
            h hVar2 = this.f283846f;
            return hVar2 != null ? iA + gl5.a.i(3, hVar2.computeSize()) : iA;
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
            cVar.f283844d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                u uVar3 = new u();
                if (bArr != null && bArr.length > 0) {
                    uVar3.parseFrom(bArr);
                }
                cVar.f283845e = uVar3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            h hVar3 = new h();
            if (bArr2 != null && bArr2.length > 0) {
                hVar3.parseFrom(bArr2);
            }
            cVar.f283846f = hVar3;
        }
        return 0;
    }
}
