package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ui4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411647d;

    /* renamed from: f, reason: collision with root package name */
    public int f411649f;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f411648e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f411650g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ui4)) {
            return false;
        }
        ui4 ui4Var = (ui4) fVar;
        return oy0.f.a(this.BaseResponse, ui4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411647d), Integer.valueOf(ui4Var.f411647d)) && oy0.f.a(this.f411648e, ui4Var.f411648e) && oy0.f.a(Integer.valueOf(this.f411649f), Integer.valueOf(ui4Var.f411649f)) && oy0.f.a(this.f411650g, ui4Var.f411650g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411650g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f411647d);
            aVar.g(3, 8, this.f411648e);
            aVar.e(4, this.f411649f);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411647d) + gl5.a.g(3, 8, this.f411648e) + gl5.a.e(4, this.f411649f) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411648e.clear();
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
        ui4 ui4Var = (ui4) objArr[1];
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
                ui4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ui4Var.f411647d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                xi4 xi4Var = new xi4();
                if (bArr3 != null && bArr3.length > 0) {
                    xi4Var.parseFrom(bArr3);
                }
                ui4Var.f411648e.add(xi4Var);
            }
            return 0;
        }
        if (iIntValue == 4) {
            ui4Var.f411649f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            dw2 dw2Var = new dw2();
            if (bArr4 != null && bArr4.length > 0) {
                dw2Var.parseFrom(bArr4);
            }
            ui4Var.f411650g.add(dw2Var);
        }
        return 0;
    }
}
