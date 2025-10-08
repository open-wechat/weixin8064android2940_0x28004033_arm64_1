package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rx5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409383d;

    /* renamed from: e, reason: collision with root package name */
    public String f409384e;

    /* renamed from: f, reason: collision with root package name */
    public int f409385f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f409386g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f409387h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rx5)) {
            return false;
        }
        rx5 rx5Var = (rx5) fVar;
        return oy0.f.a(this.BaseResponse, rx5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409383d), Integer.valueOf(rx5Var.f409383d)) && oy0.f.a(this.f409384e, rx5Var.f409384e) && oy0.f.a(Integer.valueOf(this.f409385f), Integer.valueOf(rx5Var.f409385f)) && oy0.f.a(this.f409386g, rx5Var.f409386g) && oy0.f.a(Integer.valueOf(this.f409387h), Integer.valueOf(rx5Var.f409387h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409386g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f409383d);
            String str = this.f409384e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f409385f);
            aVar.g(5, 8, linkedList);
            aVar.e(6, this.f409387h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409383d);
            String str2 = this.f409384e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f409385f) + gl5.a.g(5, 8, linkedList) + gl5.a.e(6, this.f409387h);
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
        rx5 rx5Var = (rx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    rx5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                rx5Var.f409383d = aVar3.g(iIntValue);
                return 0;
            case 3:
                rx5Var.f409384e = aVar3.k(iIntValue);
                return 0;
            case 4:
                rx5Var.f409385f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    px5 px5Var = new px5();
                    if (bArr3 != null && bArr3.length > 0) {
                        px5Var.parseFrom(bArr3);
                    }
                    rx5Var.f409386g.add(px5Var);
                }
                return 0;
            case 6:
                rx5Var.f409387h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
