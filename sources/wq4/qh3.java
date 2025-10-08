package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qh3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public go6 f408273d;

    /* renamed from: e, reason: collision with root package name */
    public n55 f408274e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qh3)) {
            return false;
        }
        qh3 qh3Var = (qh3) fVar;
        return oy0.f.a(this.BaseResponse, qh3Var.BaseResponse) && oy0.f.a(this.f408273d, qh3Var.f408273d) && oy0.f.a(this.f408274e, qh3Var.f408274e);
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
            go6 go6Var = this.f408273d;
            if (go6Var != null) {
                aVar.i(2, go6Var.computeSize());
                this.f408273d.writeFields(aVar);
            }
            n55 n55Var = this.f408274e;
            if (n55Var != null) {
                aVar.i(3, n55Var.computeSize());
                this.f408274e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            go6 go6Var2 = this.f408273d;
            if (go6Var2 != null) {
                i17 += gl5.a.i(2, go6Var2.computeSize());
            }
            n55 n55Var2 = this.f408274e;
            return n55Var2 != null ? i17 + gl5.a.i(3, n55Var2.computeSize()) : i17;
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
        qh3 qh3Var = (qh3) objArr[1];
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
                qh3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                go6 go6Var3 = new go6();
                if (bArr2 != null && bArr2.length > 0) {
                    go6Var3.parseFrom(bArr2);
                }
                qh3Var.f408273d = go6Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            n55 n55Var3 = new n55();
            if (bArr3 != null && bArr3.length > 0) {
                n55Var3.parseFrom(bArr3);
            }
            qh3Var.f408274e = n55Var3;
        }
        return 0;
    }
}
