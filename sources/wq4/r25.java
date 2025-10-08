package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r25 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408666d;

    /* renamed from: e, reason: collision with root package name */
    public long f408667e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f408668f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f408669g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r25)) {
            return false;
        }
        r25 r25Var = (r25) fVar;
        return oy0.f.a(this.BaseResponse, r25Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408666d), Integer.valueOf(r25Var.f408666d)) && oy0.f.a(Long.valueOf(this.f408667e), Long.valueOf(r25Var.f408667e)) && oy0.f.a(this.f408668f, r25Var.f408668f) && oy0.f.a(this.f408669g, r25Var.f408669g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408669g;
        LinkedList linkedList2 = this.f408668f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f408666d);
            aVar.h(3, this.f408667e);
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408666d) + gl5.a.h(3, this.f408667e) + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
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
        r25 r25Var = (r25) objArr[1];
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
                r25Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            r25Var.f408666d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            r25Var.f408667e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                g25 g25Var = new g25();
                if (bArr3 != null && bArr3.length > 0) {
                    g25Var.parseFrom(bArr3);
                }
                r25Var.f408668f.add(g25Var);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            g25 g25Var2 = new g25();
            if (bArr4 != null && bArr4.length > 0) {
                g25Var2.parseFrom(bArr4);
            }
            r25Var.f408669g.add(g25Var2);
        }
        return 0;
    }
}
