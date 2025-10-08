package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j46 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402077d;

    /* renamed from: e, reason: collision with root package name */
    public int f402078e;

    /* renamed from: f, reason: collision with root package name */
    public String f402079f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j46)) {
            return false;
        }
        j46 j46Var = (j46) fVar;
        return oy0.f.a(this.BaseResponse, j46Var.BaseResponse) && oy0.f.a(this.f402077d, j46Var.f402077d) && oy0.f.a(Integer.valueOf(this.f402078e), Integer.valueOf(j46Var.f402078e)) && oy0.f.a(this.f402079f, j46Var.f402079f);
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
            String str = this.f402077d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f402078e);
            String str2 = this.f402079f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f402077d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f402078e);
            String str4 = this.f402079f;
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
        j46 j46Var = (j46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                j46Var.f402077d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                j46Var.f402078e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            j46Var.f402079f = aVar3.k(iIntValue);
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
            j46Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
