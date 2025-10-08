package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h73 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400589d;

    /* renamed from: e, reason: collision with root package name */
    public zw3 f400590e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h73)) {
            return false;
        }
        h73 h73Var = (h73) fVar;
        return oy0.f.a(this.BaseResponse, h73Var.BaseResponse) && oy0.f.a(this.f400589d, h73Var.f400589d) && oy0.f.a(this.f400590e, h73Var.f400590e);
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
            String str = this.f400589d;
            if (str != null) {
                aVar.j(2, str);
            }
            zw3 zw3Var = this.f400590e;
            if (zw3Var != null) {
                aVar.i(3, zw3Var.computeSize());
                this.f400590e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f400589d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            zw3 zw3Var2 = this.f400590e;
            return zw3Var2 != null ? i17 + gl5.a.i(3, zw3Var2.computeSize()) : i17;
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
        h73 h73Var = (h73) objArr[1];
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
                h73Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            h73Var.f400589d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            zw3 zw3Var3 = new zw3();
            if (bArr2 != null && bArr2.length > 0) {
                zw3Var3.parseFrom(bArr2);
            }
            h73Var.f400590e = zw3Var3;
        }
        return 0;
    }
}
