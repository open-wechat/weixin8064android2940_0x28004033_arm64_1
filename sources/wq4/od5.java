package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class od5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406494d;

    /* renamed from: e, reason: collision with root package name */
    public int f406495e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f406496f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f406497g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof od5)) {
            return false;
        }
        od5 od5Var = (od5) fVar;
        return oy0.f.a(this.BaseResponse, od5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406494d), Integer.valueOf(od5Var.f406494d)) && oy0.f.a(Integer.valueOf(this.f406495e), Integer.valueOf(od5Var.f406495e)) && oy0.f.a(this.f406496f, od5Var.f406496f) && oy0.f.a(this.f406497g, od5Var.f406497g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406497g;
        LinkedList linkedList2 = this.f406496f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f406494d);
            aVar.e(3, this.f406495e);
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406494d) + gl5.a.e(3, this.f406495e) + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 2, linkedList);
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
        od5 od5Var = (od5) objArr[1];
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
                od5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            od5Var.f406494d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            od5Var.f406495e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            od5Var.f406497g.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            hi0 hi0Var = new hi0();
            if (bArr3 != null && bArr3.length > 0) {
                hi0Var.parseFrom(bArr3);
            }
            od5Var.f406496f.add(hi0Var);
        }
        return 0;
    }
}
