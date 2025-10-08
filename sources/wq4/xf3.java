package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xf3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414272d;

    /* renamed from: e, reason: collision with root package name */
    public String f414273e;

    /* renamed from: f, reason: collision with root package name */
    public vc6 f414274f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xf3)) {
            return false;
        }
        xf3 xf3Var = (xf3) fVar;
        return oy0.f.a(this.BaseResponse, xf3Var.BaseResponse) && oy0.f.a(this.f414272d, xf3Var.f414272d) && oy0.f.a(this.f414273e, xf3Var.f414273e) && oy0.f.a(this.f414274f, xf3Var.f414274f);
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
            String str = this.f414272d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414273e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            vc6 vc6Var = this.f414274f;
            if (vc6Var != null) {
                aVar.i(4, vc6Var.computeSize());
                this.f414274f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f414272d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f414273e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            vc6 vc6Var2 = this.f414274f;
            return vc6Var2 != null ? i17 + gl5.a.i(4, vc6Var2.computeSize()) : i17;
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
        xf3 xf3Var = (xf3) objArr[1];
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
                xf3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            xf3Var.f414272d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xf3Var.f414273e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            vc6 vc6Var3 = new vc6();
            if (bArr2 != null && bArr2.length > 0) {
                vc6Var3.parseFrom(bArr2);
            }
            xf3Var.f414274f = vc6Var3;
        }
        return 0;
    }
}
