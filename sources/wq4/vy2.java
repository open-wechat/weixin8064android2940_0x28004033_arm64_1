package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vy2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412961d;

    /* renamed from: e, reason: collision with root package name */
    public String f412962e;

    /* renamed from: f, reason: collision with root package name */
    public int f412963f;

    /* renamed from: g, reason: collision with root package name */
    public String f412964g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vy2)) {
            return false;
        }
        vy2 vy2Var = (vy2) fVar;
        return oy0.f.a(this.BaseResponse, vy2Var.BaseResponse) && oy0.f.a(this.f412961d, vy2Var.f412961d) && oy0.f.a(this.f412962e, vy2Var.f412962e) && oy0.f.a(Integer.valueOf(this.f412963f), Integer.valueOf(vy2Var.f412963f)) && oy0.f.a(this.f412964g, vy2Var.f412964g);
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
            String str = this.f412961d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412962e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f412963f);
            String str3 = this.f412964g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f412961d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f412962e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f412963f);
            String str6 = this.f412964g;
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
        vy2 vy2Var = (vy2) objArr[1];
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
                vy2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            vy2Var.f412961d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vy2Var.f412962e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            vy2Var.f412963f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        vy2Var.f412964g = aVar3.k(iIntValue);
        return 0;
    }
}
