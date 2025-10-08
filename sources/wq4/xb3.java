package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xb3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414186d;

    /* renamed from: e, reason: collision with root package name */
    public int f414187e;

    /* renamed from: f, reason: collision with root package name */
    public String f414188f;

    /* renamed from: g, reason: collision with root package name */
    public String f414189g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xb3)) {
            return false;
        }
        xb3 xb3Var = (xb3) fVar;
        return oy0.f.a(this.BaseResponse, xb3Var.BaseResponse) && oy0.f.a(this.f414186d, xb3Var.f414186d) && oy0.f.a(Integer.valueOf(this.f414187e), Integer.valueOf(xb3Var.f414187e)) && oy0.f.a(this.f414188f, xb3Var.f414188f) && oy0.f.a(this.f414189g, xb3Var.f414189g);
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
            String str = this.f414186d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414187e);
            String str2 = this.f414188f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f414189g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f414186d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f414187e);
            String str5 = this.f414188f;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f414189g;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        xb3 xb3Var = (xb3) objArr[1];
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
                xb3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            xb3Var.f414186d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xb3Var.f414187e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            xb3Var.f414188f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        xb3Var.f414189g = aVar3.k(iIntValue);
        return 0;
    }
}
