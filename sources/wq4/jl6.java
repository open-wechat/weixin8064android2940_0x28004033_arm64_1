package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jl6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public xn6 f402526d;

    /* renamed from: e, reason: collision with root package name */
    public int f402527e;

    /* renamed from: f, reason: collision with root package name */
    public int f402528f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jl6)) {
            return false;
        }
        jl6 jl6Var = (jl6) fVar;
        return oy0.f.a(this.BaseResponse, jl6Var.BaseResponse) && oy0.f.a(this.f402526d, jl6Var.f402526d) && oy0.f.a(Integer.valueOf(this.f402527e), Integer.valueOf(jl6Var.f402527e)) && oy0.f.a(Integer.valueOf(this.f402528f), Integer.valueOf(jl6Var.f402528f));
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
            xn6 xn6Var = this.f402526d;
            if (xn6Var != null) {
                aVar.i(2, xn6Var.computeSize());
                this.f402526d.writeFields(aVar);
            }
            aVar.e(3, this.f402527e);
            aVar.e(4, this.f402528f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xn6 xn6Var2 = this.f402526d;
            if (xn6Var2 != null) {
                i17 += gl5.a.i(2, xn6Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f402527e) + gl5.a.e(4, this.f402528f);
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
        jl6 jl6Var = (jl6) objArr[1];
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
                jl6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                jl6Var.f402527e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            jl6Var.f402528f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            xn6 xn6Var3 = new xn6();
            if (bArr2 != null && bArr2.length > 0) {
                xn6Var3.parseFrom(bArr2);
            }
            jl6Var.f402526d = xn6Var3;
        }
        return 0;
    }
}
