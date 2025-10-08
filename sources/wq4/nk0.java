package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nk0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405712d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f405713e = true;

    /* renamed from: f, reason: collision with root package name */
    public String f405714f;

    /* renamed from: g, reason: collision with root package name */
    public String f405715g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nk0)) {
            return false;
        }
        nk0 nk0Var = (nk0) fVar;
        return oy0.f.a(this.BaseResponse, nk0Var.BaseResponse) && oy0.f.a(this.f405712d, nk0Var.f405712d) && oy0.f.a(Boolean.valueOf(this.f405713e), Boolean.valueOf(nk0Var.f405713e)) && oy0.f.a(this.f405714f, nk0Var.f405714f) && oy0.f.a(this.f405715g, nk0Var.f405715g);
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
            String str = this.f405712d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f405713e);
            String str2 = this.f405714f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405715g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f405712d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iA = i17 + gl5.a.a(3, this.f405713e);
            String str5 = this.f405714f;
            if (str5 != null) {
                iA += gl5.a.j(4, str5);
            }
            String str6 = this.f405715g;
            return str6 != null ? iA + gl5.a.j(5, str6) : iA;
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
        nk0 nk0Var = (nk0) objArr[1];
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
                nk0Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            nk0Var.f405712d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nk0Var.f405713e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            nk0Var.f405714f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        nk0Var.f405715g = aVar3.k(iIntValue);
        return 0;
    }
}
