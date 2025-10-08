package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c75 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f396212d;

    /* renamed from: e, reason: collision with root package name */
    public x65 f396213e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c75)) {
            return false;
        }
        c75 c75Var = (c75) fVar;
        return oy0.f.a(Integer.valueOf(this.f396212d), Integer.valueOf(c75Var.f396212d)) && oy0.f.a(this.f396213e, c75Var.f396213e) && oy0.f.a(this.BaseResponse, c75Var.BaseResponse);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396212d);
            x65 x65Var = this.f396213e;
            if (x65Var != null) {
                aVar.i(2, x65Var.computeSize());
                this.f396213e.writeFields(aVar);
            }
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(3, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396212d) + 0;
            x65 x65Var2 = this.f396213e;
            if (x65Var2 != null) {
                iE += gl5.a.i(2, x65Var2.computeSize());
            }
            kd kdVar2 = this.BaseResponse;
            return kdVar2 != null ? iE + gl5.a.i(3, kdVar2.computeSize()) : iE;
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
        c75 c75Var = (c75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c75Var.f396212d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                x65 x65Var3 = new x65();
                if (bArr != null && bArr.length > 0) {
                    x65Var3.parseFrom(bArr);
                }
                c75Var.f396213e = x65Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            kd kdVar3 = new kd();
            if (bArr2 != null && bArr2.length > 0) {
                kdVar3.parseFrom(bArr2);
            }
            c75Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
