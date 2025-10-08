package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q95 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public t50 f408144d;

    /* renamed from: e, reason: collision with root package name */
    public int f408145e;

    /* renamed from: f, reason: collision with root package name */
    public String f408146f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q95)) {
            return false;
        }
        q95 q95Var = (q95) fVar;
        return oy0.f.a(this.BaseResponse, q95Var.BaseResponse) && oy0.f.a(this.f408144d, q95Var.f408144d) && oy0.f.a(Integer.valueOf(this.f408145e), Integer.valueOf(q95Var.f408145e)) && oy0.f.a(this.f408146f, q95Var.f408146f);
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
            t50 t50Var = this.f408144d;
            if (t50Var != null) {
                aVar.i(2, t50Var.computeSize());
                this.f408144d.writeFields(aVar);
            }
            aVar.e(3, this.f408145e);
            String str = this.f408146f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            t50 t50Var2 = this.f408144d;
            if (t50Var2 != null) {
                i17 += gl5.a.i(2, t50Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f408145e);
            String str2 = this.f408146f;
            return str2 != null ? iE + gl5.a.j(4, str2) : iE;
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
        q95 q95Var = (q95) objArr[1];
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
                q95Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                q95Var.f408145e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            q95Var.f408146f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            t50 t50Var3 = new t50();
            if (bArr2 != null && bArr2.length > 0) {
                t50Var3.parseFrom(bArr2);
            }
            q95Var.f408144d = t50Var3;
        }
        return 0;
    }
}
