package wt2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class b extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f417167d;

    /* renamed from: e, reason: collision with root package name */
    public long f417168e;

    /* renamed from: f, reason: collision with root package name */
    public ks1.g f417169f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.BaseResponse, bVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f417167d), Integer.valueOf(bVar.f417167d)) && oy0.f.a(Long.valueOf(this.f417168e), Long.valueOf(bVar.f417168e)) && oy0.f.a(this.f417169f, bVar.f417169f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f417167d);
            aVar.h(3, this.f417168e);
            ks1.g gVar = this.f417169f;
            if (gVar != null) {
                aVar.i(4, gVar.computeSize());
                this.f417169f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f417167d) + gl5.a.h(3, this.f417168e);
            ks1.g gVar2 = this.f417169f;
            return gVar2 != null ? i17 + gl5.a.i(4, gVar2.computeSize()) : i17;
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                bVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            bVar.f417167d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bVar.f417168e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ks1.g gVar3 = new ks1.g();
            if (bArr2 != null && bArr2.length > 0) {
                gVar3.parseFrom(bArr2);
            }
            bVar.f417169f = gVar3;
        }
        return 0;
    }
}
