package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class nu6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public ou6 f406032d;

    /* renamed from: e, reason: collision with root package name */
    public ou6 f406033e;

    /* renamed from: f, reason: collision with root package name */
    public ou6 f406034f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nu6)) {
            return false;
        }
        nu6 nu6Var = (nu6) fVar;
        return oy0.f.a(this.BaseResponse, nu6Var.BaseResponse) && oy0.f.a(this.f406032d, nu6Var.f406032d) && oy0.f.a(this.f406033e, nu6Var.f406033e) && oy0.f.a(this.f406034f, nu6Var.f406034f);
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
            ou6 ou6Var = this.f406032d;
            if (ou6Var != null) {
                aVar.i(2, ou6Var.computeSize());
                this.f406032d.writeFields(aVar);
            }
            ou6 ou6Var2 = this.f406033e;
            if (ou6Var2 != null) {
                aVar.i(3, ou6Var2.computeSize());
                this.f406033e.writeFields(aVar);
            }
            ou6 ou6Var3 = this.f406034f;
            if (ou6Var3 != null) {
                aVar.i(4, ou6Var3.computeSize());
                this.f406034f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ou6 ou6Var4 = this.f406032d;
            if (ou6Var4 != null) {
                i17 += gl5.a.i(2, ou6Var4.computeSize());
            }
            ou6 ou6Var5 = this.f406033e;
            if (ou6Var5 != null) {
                i17 += gl5.a.i(3, ou6Var5.computeSize());
            }
            ou6 ou6Var6 = this.f406034f;
            return ou6Var6 != null ? i17 + gl5.a.i(4, ou6Var6.computeSize()) : i17;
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
        nu6 nu6Var = (nu6) objArr[1];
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
                nu6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ou6 ou6Var7 = new ou6();
                if (bArr2 != null && bArr2.length > 0) {
                    ou6Var7.parseFrom(bArr2);
                }
                nu6Var.f406032d = ou6Var7;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                ou6 ou6Var8 = new ou6();
                if (bArr3 != null && bArr3.length > 0) {
                    ou6Var8.parseFrom(bArr3);
                }
                nu6Var.f406033e = ou6Var8;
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
            ou6 ou6Var9 = new ou6();
            if (bArr4 != null && bArr4.length > 0) {
                ou6Var9.parseFrom(bArr4);
            }
            nu6Var.f406034f = ou6Var9;
        }
        return 0;
    }
}
