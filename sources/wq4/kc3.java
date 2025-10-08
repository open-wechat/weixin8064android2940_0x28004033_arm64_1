package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kc3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f403031d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f403032e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f403033f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kc3)) {
            return false;
        }
        kc3 kc3Var = (kc3) fVar;
        return oy0.f.a(this.BaseResponse, kc3Var.BaseResponse) && oy0.f.a(this.f403031d, kc3Var.f403031d) && oy0.f.a(this.f403032e, kc3Var.f403032e) && oy0.f.a(this.f403033f, kc3Var.f403033f);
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
            nh5 nh5Var = this.f403031d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f403031d.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f403032e;
            if (nh5Var2 != null) {
                aVar.i(3, nh5Var2.computeSize());
                this.f403032e.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f403033f;
            if (nh5Var3 != null) {
                aVar.i(4, nh5Var3.computeSize());
                this.f403033f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var4 = this.f403031d;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(2, nh5Var4.computeSize());
            }
            nh5 nh5Var5 = this.f403032e;
            if (nh5Var5 != null) {
                i17 += gl5.a.i(3, nh5Var5.computeSize());
            }
            nh5 nh5Var6 = this.f403033f;
            return nh5Var6 != null ? i17 + gl5.a.i(4, nh5Var6.computeSize()) : i17;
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
        kc3 kc3Var = (kc3) objArr[1];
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
                kc3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                nh5 nh5Var7 = new nh5();
                if (bArr2 != null && bArr2.length > 0) {
                    nh5Var7.b(bArr2);
                }
                kc3Var.f403031d = nh5Var7;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                nh5 nh5Var8 = new nh5();
                if (bArr3 != null && bArr3.length > 0) {
                    nh5Var8.b(bArr3);
                }
                kc3Var.f403032e = nh5Var8;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            nh5 nh5Var9 = new nh5();
            if (bArr4 != null && bArr4.length > 0) {
                nh5Var9.b(bArr4);
            }
            kc3Var.f403033f = nh5Var9;
        }
        return 0;
    }
}
