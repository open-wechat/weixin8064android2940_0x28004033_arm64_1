package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zr5 extends yf5 {

    /* renamed from: d */
    public xr5 f416353d;

    /* renamed from: e */
    public String f416354e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zr5)) {
            return false;
        }
        zr5 zr5Var = (zr5) fVar;
        return oy0.f.a(this.BaseResponse, zr5Var.BaseResponse) && oy0.f.a(this.f416353d, zr5Var.f416353d) && oy0.f.a(this.f416354e, zr5Var.f416354e);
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
            xr5 xr5Var = this.f416353d;
            if (xr5Var != null) {
                aVar.i(2, xr5Var.computeSize());
                this.f416353d.writeFields(aVar);
            }
            String str = this.f416354e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xr5 xr5Var2 = this.f416353d;
            if (xr5Var2 != null) {
                i17 += gl5.a.i(2, xr5Var2.computeSize());
            }
            String str2 = this.f416354e;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        zr5 zr5Var = (zr5) objArr[1];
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
                zr5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            zr5Var.f416354e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            xr5 xr5Var3 = new xr5();
            if (bArr2 != null && bArr2.length > 0) {
                xr5Var3.parseFrom(bArr2);
            }
            zr5Var.f416353d = xr5Var3;
        }
        return 0;
    }
}
