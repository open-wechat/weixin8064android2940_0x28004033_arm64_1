package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class qk5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public ok5 f408365d;

    /* renamed from: e, reason: collision with root package name */
    public String f408366e;

    /* renamed from: f, reason: collision with root package name */
    public String f408367f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qk5)) {
            return false;
        }
        qk5 qk5Var = (qk5) fVar;
        return oy0.f.a(this.BaseResponse, qk5Var.BaseResponse) && oy0.f.a(this.f408365d, qk5Var.f408365d) && oy0.f.a(this.f408366e, qk5Var.f408366e) && oy0.f.a(this.f408367f, qk5Var.f408367f);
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
            ok5 ok5Var = this.f408365d;
            if (ok5Var != null) {
                aVar.i(2, ok5Var.computeSize());
                this.f408365d.writeFields(aVar);
            }
            String str = this.f408366e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f408367f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ok5 ok5Var2 = this.f408365d;
            if (ok5Var2 != null) {
                i17 += gl5.a.i(2, ok5Var2.computeSize());
            }
            String str3 = this.f408366e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f408367f;
            return str4 != null ? i17 + gl5.a.j(4, str4) : i17;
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
        qk5 qk5Var = (qk5) objArr[1];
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
                qk5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                qk5Var.f408366e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            qk5Var.f408367f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ok5 ok5Var3 = new ok5();
            if (bArr2 != null && bArr2.length > 0) {
                ok5Var3.parseFrom(bArr2);
            }
            qk5Var.f408365d = ok5Var3;
        }
        return 0;
    }
}
