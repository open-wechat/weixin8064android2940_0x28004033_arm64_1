package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xm5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414479d;

    /* renamed from: e, reason: collision with root package name */
    public String f414480e;

    /* renamed from: f, reason: collision with root package name */
    public long f414481f;

    /* renamed from: g, reason: collision with root package name */
    public int f414482g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xm5)) {
            return false;
        }
        xm5 xm5Var = (xm5) fVar;
        return oy0.f.a(this.BaseResponse, xm5Var.BaseResponse) && oy0.f.a(this.f414479d, xm5Var.f414479d) && oy0.f.a(this.f414480e, xm5Var.f414480e) && oy0.f.a(Long.valueOf(this.f414481f), Long.valueOf(xm5Var.f414481f)) && oy0.f.a(Integer.valueOf(this.f414482g), Integer.valueOf(xm5Var.f414482g));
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
            String str = this.f414479d;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414480e;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f414481f);
            aVar.e(6, this.f414482g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f414479d;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f414480e;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.h(5, this.f414481f) + gl5.a.e(6, this.f414482g);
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
        xm5 xm5Var = (xm5) objArr[1];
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
                xm5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            xm5Var.f414479d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            xm5Var.f414480e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            xm5Var.f414481f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        xm5Var.f414482g = aVar3.g(iIntValue);
        return 0;
    }
}
