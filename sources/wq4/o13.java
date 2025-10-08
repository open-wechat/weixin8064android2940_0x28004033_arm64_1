package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406181d;

    /* renamed from: e, reason: collision with root package name */
    public String f406182e;

    /* renamed from: f, reason: collision with root package name */
    public sc f406183f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o13)) {
            return false;
        }
        o13 o13Var = (o13) fVar;
        return oy0.f.a(this.BaseResponse, o13Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406181d), Integer.valueOf(o13Var.f406181d)) && oy0.f.a(this.f406182e, o13Var.f406182e) && oy0.f.a(this.f406183f, o13Var.f406183f);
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
            aVar.e(2, this.f406181d);
            String str = this.f406182e;
            if (str != null) {
                aVar.j(3, str);
            }
            sc scVar = this.f406183f;
            if (scVar != null) {
                aVar.i(4, scVar.computeSize());
                this.f406183f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406181d);
            String str2 = this.f406182e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            sc scVar2 = this.f406183f;
            return scVar2 != null ? i17 + gl5.a.i(4, scVar2.computeSize()) : i17;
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
        o13 o13Var = (o13) objArr[1];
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
                o13Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            o13Var.f406181d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o13Var.f406182e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            sc scVar3 = new sc();
            if (bArr2 != null && bArr2.length > 0) {
                scVar3.parseFrom(bArr2);
            }
            o13Var.f406183f = scVar3;
        }
        return 0;
    }
}
