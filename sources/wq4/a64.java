package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a64 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public y54 f394490d;

    /* renamed from: e, reason: collision with root package name */
    public int f394491e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394492f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a64)) {
            return false;
        }
        a64 a64Var = (a64) fVar;
        return oy0.f.a(this.BaseResponse, a64Var.BaseResponse) && oy0.f.a(this.f394490d, a64Var.f394490d) && oy0.f.a(Integer.valueOf(this.f394491e), Integer.valueOf(a64Var.f394491e)) && oy0.f.a(this.f394492f, a64Var.f394492f);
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
            y54 y54Var = this.f394490d;
            if (y54Var != null) {
                aVar.i(2, y54Var.computeSize());
                this.f394490d.writeFields(aVar);
            }
            aVar.e(3, this.f394491e);
            com.tencent.mm.protobuf.g gVar = this.f394492f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            y54 y54Var2 = this.f394490d;
            if (y54Var2 != null) {
                i17 += gl5.a.i(2, y54Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f394491e);
            com.tencent.mm.protobuf.g gVar2 = this.f394492f;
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
        a64 a64Var = (a64) objArr[1];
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
                a64Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                a64Var.f394491e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            a64Var.f394492f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            y54 y54Var3 = new y54();
            if (bArr2 != null && bArr2.length > 0) {
                y54Var3.parseFrom(bArr2);
            }
            a64Var.f394490d = y54Var3;
        }
        return 0;
    }
}
