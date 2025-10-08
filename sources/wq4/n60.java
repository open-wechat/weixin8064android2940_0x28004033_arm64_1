package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n60 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405413d;

    /* renamed from: e, reason: collision with root package name */
    public String f405414e;

    /* renamed from: f, reason: collision with root package name */
    public kn3 f405415f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) fVar;
        return oy0.f.a(this.BaseResponse, n60Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405413d), Integer.valueOf(n60Var.f405413d)) && oy0.f.a(this.f405414e, n60Var.f405414e) && oy0.f.a(this.f405415f, n60Var.f405415f);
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
            aVar.e(2, this.f405413d);
            String str = this.f405414e;
            if (str != null) {
                aVar.j(3, str);
            }
            kn3 kn3Var = this.f405415f;
            if (kn3Var != null) {
                aVar.i(4, kn3Var.computeSize());
                this.f405415f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405413d);
            String str2 = this.f405414e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            kn3 kn3Var2 = this.f405415f;
            return kn3Var2 != null ? i17 + gl5.a.i(4, kn3Var2.computeSize()) : i17;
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
        n60 n60Var = (n60) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                n60Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            n60Var.f405413d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            n60Var.f405414e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            kn3 kn3Var3 = new kn3();
            if (bArr2 != null && bArr2.length > 0) {
                kn3Var3.parseFrom(bArr2);
            }
            n60Var.f405415f = kn3Var3;
        }
        return 0;
    }
}
