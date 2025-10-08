package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j00 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402004d;

    /* renamed from: e, reason: collision with root package name */
    public String f402005e;

    /* renamed from: f, reason: collision with root package name */
    public int f402006f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j00)) {
            return false;
        }
        j00 j00Var = (j00) fVar;
        return oy0.f.a(this.BaseResponse, j00Var.BaseResponse) && oy0.f.a(this.f402004d, j00Var.f402004d) && oy0.f.a(this.f402005e, j00Var.f402005e) && oy0.f.a(Integer.valueOf(this.f402006f), Integer.valueOf(j00Var.f402006f));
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
            String str = this.f402004d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402005e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f402006f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f402004d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f402005e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f402006f);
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
        j00 j00Var = (j00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                j00Var.f402004d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                j00Var.f402005e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            j00Var.f402006f = aVar3.g(iIntValue);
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
            j00Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
