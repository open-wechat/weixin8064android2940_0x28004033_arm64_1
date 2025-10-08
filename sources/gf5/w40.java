package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class w40 extends yf5 {

    /* renamed from: d */
    public x5 f245726d;

    /* renamed from: e */
    public final boolean[] f245727e = new boolean[3];

    static {
        new w40();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w40)) {
            return false;
        }
        w40 w40Var = (w40) fVar;
        return oy0.f.a(this.BaseResponse, w40Var.BaseResponse) && oy0.f.a(this.f245726d, w40Var.f245726d);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f245727e[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245727e;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            x5 x5Var = this.f245726d;
            if (x5Var != null && zArr[2]) {
                aVar.i(2, x5Var.computeSize());
                this.f245726d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            x5 x5Var2 = this.f245726d;
            return (x5Var2 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, x5Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                wq4.kd kdVar3 = new wq4.kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                this.BaseResponse = kdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            x5 x5Var3 = new x5();
            if (bArr2 != null && bArr2.length > 0) {
                x5Var3.parseFrom(bArr2);
            }
            this.f245726d = x5Var3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (w40) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f245727e[1] = true;
        return this;
    }
}
