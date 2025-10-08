package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a84 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394524d;

    /* renamed from: e, reason: collision with root package name */
    public int f394525e;

    /* renamed from: f, reason: collision with root package name */
    public int f394526f;

    /* renamed from: g, reason: collision with root package name */
    public long f394527g;

    /* renamed from: h, reason: collision with root package name */
    public int f394528h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f394529i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a84)) {
            return false;
        }
        a84 a84Var = (a84) fVar;
        return oy0.f.a(this.BaseResponse, a84Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f394524d), Integer.valueOf(a84Var.f394524d)) && oy0.f.a(Integer.valueOf(this.f394525e), Integer.valueOf(a84Var.f394525e)) && oy0.f.a(Integer.valueOf(this.f394526f), Integer.valueOf(a84Var.f394526f)) && oy0.f.a(Long.valueOf(this.f394527g), Long.valueOf(a84Var.f394527g)) && oy0.f.a(Integer.valueOf(this.f394528h), Integer.valueOf(a84Var.f394528h)) && oy0.f.a(this.f394529i, a84Var.f394529i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394529i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f394524d);
            aVar.e(3, this.f394525e);
            aVar.e(4, this.f394526f);
            aVar.h(5, this.f394527g);
            aVar.e(6, this.f394528h);
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394524d) + gl5.a.e(3, this.f394525e) + gl5.a.e(4, this.f394526f) + gl5.a.h(5, this.f394527g) + gl5.a.e(6, this.f394528h) + gl5.a.g(7, 8, linkedList);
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
        a84 a84Var = (a84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    a84Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                a84Var.f394524d = aVar3.g(iIntValue);
                return 0;
            case 3:
                a84Var.f394525e = aVar3.g(iIntValue);
                return 0;
            case 4:
                a84Var.f394526f = aVar3.g(iIntValue);
                return 0;
            case 5:
                a84Var.f394527g = aVar3.i(iIntValue);
                return 0;
            case 6:
                a84Var.f394528h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ik4 ik4Var = new ik4();
                    if (bArr3 != null && bArr3.length > 0) {
                        ik4Var.parseFrom(bArr3);
                    }
                    a84Var.f394529i.add(ik4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
