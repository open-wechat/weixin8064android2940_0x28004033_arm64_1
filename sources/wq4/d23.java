package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d23 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public f65 f396982d;

    /* renamed from: e, reason: collision with root package name */
    public ri f396983e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d23)) {
            return false;
        }
        d23 d23Var = (d23) fVar;
        return oy0.f.a(this.BaseResponse, d23Var.BaseResponse) && oy0.f.a(this.f396982d, d23Var.f396982d) && oy0.f.a(this.f396983e, d23Var.f396983e);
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
            f65 f65Var = this.f396982d;
            if (f65Var != null) {
                aVar.i(2, f65Var.computeSize());
                this.f396982d.writeFields(aVar);
            }
            ri riVar = this.f396983e;
            if (riVar != null) {
                aVar.i(3, riVar.computeSize());
                this.f396983e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            f65 f65Var2 = this.f396982d;
            if (f65Var2 != null) {
                i17 += gl5.a.i(2, f65Var2.computeSize());
            }
            ri riVar2 = this.f396983e;
            return riVar2 != null ? i17 + gl5.a.i(3, riVar2.computeSize()) : i17;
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
        d23 d23Var = (d23) objArr[1];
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
                d23Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                f65 f65Var3 = new f65();
                if (bArr2 != null && bArr2.length > 0) {
                    f65Var3.parseFrom(bArr2);
                }
                d23Var.f396982d = f65Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            ri riVar3 = new ri();
            if (bArr3 != null && bArr3.length > 0) {
                riVar3.parseFrom(bArr3);
            }
            d23Var.f396983e = riVar3;
        }
        return 0;
    }
}
