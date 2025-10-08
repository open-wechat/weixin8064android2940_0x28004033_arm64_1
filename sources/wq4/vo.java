package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vo extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f412686d;

    /* renamed from: e, reason: collision with root package name */
    public long f412687e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412688f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public boolean f412689g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vo)) {
            return false;
        }
        vo voVar = (vo) fVar;
        return oy0.f.a(this.BaseResponse, voVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412686d), Integer.valueOf(voVar.f412686d)) && oy0.f.a(Long.valueOf(this.f412687e), Long.valueOf(voVar.f412687e)) && oy0.f.a(this.f412688f, voVar.f412688f) && oy0.f.a(Boolean.valueOf(this.f412689g), Boolean.valueOf(voVar.f412689g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412688f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f412686d);
            aVar.h(3, this.f412687e);
            aVar.g(4, 8, linkedList);
            aVar.a(5, this.f412689g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412686d) + gl5.a.h(3, this.f412687e) + gl5.a.g(4, 8, linkedList) + gl5.a.a(5, this.f412689g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        vo voVar = (vo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                voVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            voVar.f412686d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            voVar.f412687e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            voVar.f412689g = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            to toVar = new to();
            if (bArr3 != null && bArr3.length > 0) {
                toVar.parseFrom(bArr3);
            }
            voVar.f412688f.add(toVar);
        }
        return 0;
    }
}
