package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class z43 extends yf5 {

    /* renamed from: d */
    public String f415729d;

    /* renamed from: e */
    public String f415730e;

    /* renamed from: f */
    public String f415731f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z43)) {
            return false;
        }
        z43 z43Var = (z43) fVar;
        return oy0.f.a(this.BaseResponse, z43Var.BaseResponse) && oy0.f.a(this.f415729d, z43Var.f415729d) && oy0.f.a(this.f415730e, z43Var.f415730e) && oy0.f.a(this.f415731f, z43Var.f415731f);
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
            String str = this.f415729d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415730e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f415731f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f415729d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f415730e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f415731f;
            return str6 != null ? i17 + gl5.a.j(4, str6) : i17;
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
        z43 z43Var = (z43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                z43Var.f415729d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                z43Var.f415730e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            z43Var.f415731f = aVar3.k(iIntValue);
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
            z43Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
