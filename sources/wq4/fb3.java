package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fb3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398950d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398951e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f398952f;

    /* renamed from: g, reason: collision with root package name */
    public int f398953g;

    /* renamed from: h, reason: collision with root package name */
    public int f398954h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fb3)) {
            return false;
        }
        fb3 fb3Var = (fb3) fVar;
        return oy0.f.a(this.BaseResponse, fb3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398950d), Integer.valueOf(fb3Var.f398950d)) && oy0.f.a(this.f398951e, fb3Var.f398951e) && oy0.f.a(Integer.valueOf(this.f398952f), Integer.valueOf(fb3Var.f398952f)) && oy0.f.a(Integer.valueOf(this.f398953g), Integer.valueOf(fb3Var.f398953g)) && oy0.f.a(Integer.valueOf(this.f398954h), Integer.valueOf(fb3Var.f398954h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398951e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f398950d);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f398952f);
            aVar.e(5, this.f398953g);
            aVar.e(6, this.f398954h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398950d) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f398952f) + gl5.a.e(5, this.f398953g) + gl5.a.e(6, this.f398954h);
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
        fb3 fb3Var = (fb3) objArr[1];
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
                    fb3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                fb3Var.f398950d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    vr4 vr4Var = new vr4();
                    if (bArr3 != null && bArr3.length > 0) {
                        vr4Var.parseFrom(bArr3);
                    }
                    fb3Var.f398951e.add(vr4Var);
                }
                return 0;
            case 4:
                fb3Var.f398952f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fb3Var.f398953g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fb3Var.f398954h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
