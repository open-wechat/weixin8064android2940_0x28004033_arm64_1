package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class re3 extends yf5 {

    /* renamed from: d */
    public gm6 f408988d;

    /* renamed from: e */
    public int f408989e;

    /* renamed from: f */
    public vs5 f408990f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof re3)) {
            return false;
        }
        re3 re3Var = (re3) fVar;
        return oy0.f.a(this.BaseResponse, re3Var.BaseResponse) && oy0.f.a(this.f408988d, re3Var.f408988d) && oy0.f.a(Integer.valueOf(this.f408989e), Integer.valueOf(re3Var.f408989e)) && oy0.f.a(this.f408990f, re3Var.f408990f);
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
            gm6 gm6Var = this.f408988d;
            if (gm6Var != null) {
                aVar.i(2, gm6Var.computeSize());
                this.f408988d.writeFields(aVar);
            }
            aVar.e(3, this.f408989e);
            vs5 vs5Var = this.f408990f;
            if (vs5Var != null) {
                aVar.i(4, vs5Var.computeSize());
                this.f408990f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            gm6 gm6Var2 = this.f408988d;
            if (gm6Var2 != null) {
                i17 += gl5.a.i(2, gm6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f408989e);
            vs5 vs5Var2 = this.f408990f;
            return vs5Var2 != null ? iE + gl5.a.i(4, vs5Var2.computeSize()) : iE;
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
        re3 re3Var = (re3) objArr[1];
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
                re3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                gm6 gm6Var3 = new gm6();
                if (bArr2 != null && bArr2.length > 0) {
                    gm6Var3.parseFrom(bArr2);
                }
                re3Var.f408988d = gm6Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            re3Var.f408989e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            vs5 vs5Var3 = new vs5();
            if (bArr3 != null && bArr3.length > 0) {
                vs5Var3.parseFrom(bArr3);
            }
            re3Var.f408990f = vs5Var3;
        }
        return 0;
    }
}
