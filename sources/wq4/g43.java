package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g43 extends yf5 {

    /* renamed from: d */
    public String f399607d;

    /* renamed from: e */
    public String f399608e;

    /* renamed from: f */
    public int f399609f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g43)) {
            return false;
        }
        g43 g43Var = (g43) fVar;
        return oy0.f.a(this.BaseResponse, g43Var.BaseResponse) && oy0.f.a(this.f399607d, g43Var.f399607d) && oy0.f.a(this.f399608e, g43Var.f399608e) && oy0.f.a(Integer.valueOf(this.f399609f), Integer.valueOf(g43Var.f399609f));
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
            String str = this.f399607d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399608e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f399609f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f399607d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f399608e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f399609f);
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
        g43 g43Var = (g43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                g43Var.f399607d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                g43Var.f399608e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            g43Var.f399609f = aVar3.g(iIntValue);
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
            g43Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
