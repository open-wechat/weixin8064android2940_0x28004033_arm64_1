package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class up1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f411831d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f411832e;

    /* renamed from: f, reason: collision with root package name */
    public int f411833f;

    /* renamed from: g, reason: collision with root package name */
    public int f411834g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof up1)) {
            return false;
        }
        up1 up1Var = (up1) fVar;
        return oy0.f.a(this.BaseResponse, up1Var.BaseResponse) && oy0.f.a(this.f411831d, up1Var.f411831d) && oy0.f.a(Boolean.valueOf(this.f411832e), Boolean.valueOf(up1Var.f411832e)) && oy0.f.a(Integer.valueOf(this.f411833f), Integer.valueOf(up1Var.f411833f)) && oy0.f.a(Integer.valueOf(this.f411834g), Integer.valueOf(up1Var.f411834g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411831d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f411832e);
            aVar.e(4, this.f411833f);
            aVar.e(5, this.f411834g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f411832e) + gl5.a.e(4, this.f411833f) + gl5.a.e(5, this.f411834g);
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
        up1 up1Var = (up1) objArr[1];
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
                up1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                up1Var.f411832e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                up1Var.f411833f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            up1Var.f411834g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            rl rlVar = new rl();
            if (bArr3 != null && bArr3.length > 0) {
                rlVar.parseFrom(bArr3);
            }
            up1Var.f411831d.add(rlVar);
        }
        return 0;
    }
}
