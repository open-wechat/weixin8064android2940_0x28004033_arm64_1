package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397834d;

    /* renamed from: e, reason: collision with root package name */
    public int f397835e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397836f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e13)) {
            return false;
        }
        e13 e13Var = (e13) fVar;
        return oy0.f.a(this.BaseResponse, e13Var.BaseResponse) && oy0.f.a(this.f397834d, e13Var.f397834d) && oy0.f.a(Integer.valueOf(this.f397835e), Integer.valueOf(e13Var.f397835e)) && oy0.f.a(this.f397836f, e13Var.f397836f);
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
            String str = this.f397834d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f397835e);
            com.tencent.mm.protobuf.g gVar = this.f397836f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f397834d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f397835e);
            com.tencent.mm.protobuf.g gVar2 = this.f397836f;
            return gVar2 != null ? iE + gl5.a.b(4, gVar2) : iE;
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
        e13 e13Var = (e13) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                e13Var.f397834d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                e13Var.f397835e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            e13Var.f397836f = aVar3.d(iIntValue);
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
            e13Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
