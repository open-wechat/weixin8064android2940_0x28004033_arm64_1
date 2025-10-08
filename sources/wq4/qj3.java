package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qj3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408329d;

    /* renamed from: e, reason: collision with root package name */
    public int f408330e;

    /* renamed from: f, reason: collision with root package name */
    public String f408331f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qj3)) {
            return false;
        }
        qj3 qj3Var = (qj3) fVar;
        return oy0.f.a(this.BaseResponse, qj3Var.BaseResponse) && oy0.f.a(this.f408329d, qj3Var.f408329d) && oy0.f.a(Integer.valueOf(this.f408330e), Integer.valueOf(qj3Var.f408330e)) && oy0.f.a(this.f408331f, qj3Var.f408331f);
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
            String str = this.f408329d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f408330e);
            String str2 = this.f408331f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f408329d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f408330e);
            String str4 = this.f408331f;
            return str4 != null ? iE + gl5.a.j(4, str4) : iE;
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
        qj3 qj3Var = (qj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                qj3Var.f408329d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                qj3Var.f408330e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            qj3Var.f408331f = aVar3.k(iIntValue);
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
            qj3Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
