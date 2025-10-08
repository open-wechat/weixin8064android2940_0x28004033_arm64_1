package xt2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class b extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f427608d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f427609e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f427610f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f427611g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.BaseResponse, bVar.BaseResponse) && oy0.f.a(this.f427608d, bVar.f427608d) && oy0.f.a(this.f427609e, bVar.f427609e) && oy0.f.a(this.f427610f, bVar.f427610f) && oy0.f.a(Boolean.valueOf(this.f427611g), Boolean.valueOf(bVar.f427611g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f427609e;
        LinkedList linkedList2 = this.f427608d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f427610f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.a(5, this.f427611g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f427610f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            return i17 + gl5.a.a(5, this.f427611g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                bVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                f fVar = new f();
                if (bArr3 != null && bArr3.length > 0) {
                    fVar.parseFrom(bArr3);
                }
                bVar.f427608d.add(fVar);
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                bVar.f427610f = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            bVar.f427611g = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            f fVar2 = new f();
            if (bArr4 != null && bArr4.length > 0) {
                fVar2.parseFrom(bArr4);
            }
            bVar.f427609e.add(fVar2);
        }
        return 0;
    }
}
