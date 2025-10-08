package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class oq5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406742d;

    /* renamed from: e, reason: collision with root package name */
    public String f406743e;

    /* renamed from: f, reason: collision with root package name */
    public int f406744f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oq5)) {
            return false;
        }
        oq5 oq5Var = (oq5) fVar;
        return oy0.f.a(this.BaseResponse, oq5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406742d), Integer.valueOf(oq5Var.f406742d)) && oy0.f.a(this.f406743e, oq5Var.f406743e) && oy0.f.a(Integer.valueOf(this.f406744f), Integer.valueOf(oq5Var.f406744f));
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
            aVar.e(2, this.f406742d);
            String str = this.f406743e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f406744f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406742d);
            String str2 = this.f406743e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f406744f);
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
        oq5 oq5Var = (oq5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                oq5Var.f406742d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                oq5Var.f406743e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            oq5Var.f406744f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            oq5Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
