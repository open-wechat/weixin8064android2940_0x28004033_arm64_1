package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xw5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414700d;

    /* renamed from: f, reason: collision with root package name */
    public int f414702f;

    /* renamed from: g, reason: collision with root package name */
    public int f414703g;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f414701e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f414704h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xw5)) {
            return false;
        }
        xw5 xw5Var = (xw5) fVar;
        return oy0.f.a(this.BaseResponse, xw5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f414700d), Integer.valueOf(xw5Var.f414700d)) && oy0.f.a(this.f414701e, xw5Var.f414701e) && oy0.f.a(Integer.valueOf(this.f414702f), Integer.valueOf(xw5Var.f414702f)) && oy0.f.a(Integer.valueOf(this.f414703g), Integer.valueOf(xw5Var.f414703g)) && oy0.f.a(this.f414704h, xw5Var.f414704h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414704h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f414700d);
            aVar.k(3, 2, this.f414701e);
            aVar.e(4, this.f414702f);
            aVar.e(5, this.f414703g);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414700d) + gl5.a.k(3, 2, this.f414701e) + gl5.a.e(4, this.f414702f) + gl5.a.e(5, this.f414703g) + gl5.a.g(6, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f414701e.clear();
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
        xw5 xw5Var = (xw5) objArr[1];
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
                    xw5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                xw5Var.f414700d = aVar3.g(iIntValue);
                return 0;
            case 3:
                byte[] bArr3 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr3, 0, bArr3.length);
                LinkedList linkedList2 = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList2.add(Integer.valueOf(aVar4.f()));
                }
                xw5Var.f414701e = linkedList2;
                return 0;
            case 4:
                xw5Var.f414702f = aVar3.g(iIntValue);
                return 0;
            case 5:
                xw5Var.f414703g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr4 = (byte[]) linkedListJ2.get(i18);
                    az5 az5Var = new az5();
                    if (bArr4 != null && bArr4.length > 0) {
                        az5Var.parseFrom(bArr4);
                    }
                    xw5Var.f414704h.add(az5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
