package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y74 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414978d;

    /* renamed from: e, reason: collision with root package name */
    public int f414979e;

    /* renamed from: f, reason: collision with root package name */
    public String f414980f;

    /* renamed from: g, reason: collision with root package name */
    public String f414981g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y74)) {
            return false;
        }
        y74 y74Var = (y74) fVar;
        return oy0.f.a(this.BaseResponse, y74Var.BaseResponse) && oy0.f.a(this.f414978d, y74Var.f414978d) && oy0.f.a(Integer.valueOf(this.f414979e), Integer.valueOf(y74Var.f414979e)) && oy0.f.a(this.f414980f, y74Var.f414980f) && oy0.f.a(this.f414981g, y74Var.f414981g);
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
            String str = this.f414978d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414979e);
            String str2 = this.f414980f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f414981g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f414978d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f414979e);
            String str5 = this.f414980f;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f414981g;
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
        y74 y74Var = (y74) objArr[1];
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
                y74Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            y74Var.f414978d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y74Var.f414979e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            y74Var.f414980f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        y74Var.f414981g = aVar3.k(iIntValue);
        return 0;
    }
}
