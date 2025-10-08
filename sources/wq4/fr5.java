package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fr5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399337d;

    /* renamed from: e, reason: collision with root package name */
    public int f399338e;

    /* renamed from: f, reason: collision with root package name */
    public String f399339f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fr5)) {
            return false;
        }
        fr5 fr5Var = (fr5) fVar;
        return oy0.f.a(this.BaseResponse, fr5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399337d), Integer.valueOf(fr5Var.f399337d)) && oy0.f.a(Integer.valueOf(this.f399338e), Integer.valueOf(fr5Var.f399338e)) && oy0.f.a(this.f399339f, fr5Var.f399339f);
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
            aVar.e(2, this.f399337d);
            aVar.e(3, this.f399338e);
            String str = this.f399339f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399337d) + gl5.a.e(3, this.f399338e);
            String str2 = this.f399339f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        fr5 fr5Var = (fr5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                fr5Var.f399337d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                fr5Var.f399338e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            fr5Var.f399339f = aVar3.k(iIntValue);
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
            fr5Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
