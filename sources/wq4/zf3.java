package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zf3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415987d;

    /* renamed from: e, reason: collision with root package name */
    public String f415988e;

    /* renamed from: f, reason: collision with root package name */
    public String f415989f;

    /* renamed from: g, reason: collision with root package name */
    public String f415990g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zf3)) {
            return false;
        }
        zf3 zf3Var = (zf3) fVar;
        return oy0.f.a(this.BaseResponse, zf3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415987d), Integer.valueOf(zf3Var.f415987d)) && oy0.f.a(this.f415988e, zf3Var.f415988e) && oy0.f.a(this.f415989f, zf3Var.f415989f) && oy0.f.a(this.f415990g, zf3Var.f415990g);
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
            aVar.e(2, this.f415987d);
            String str = this.f415988e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f415989f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f415990g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f415987d);
            String str4 = this.f415988e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f415989f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f415990g;
            return str6 != null ? i17 + gl5.a.j(5, str6) : i17;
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
        zf3 zf3Var = (zf3) objArr[1];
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
                zf3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            zf3Var.f415987d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zf3Var.f415988e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            zf3Var.f415989f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        zf3Var.f415990g = aVar3.k(iIntValue);
        return 0;
    }
}
