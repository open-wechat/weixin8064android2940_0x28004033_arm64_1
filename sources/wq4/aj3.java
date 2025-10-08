package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class aj3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public xz6 f394831d;

    /* renamed from: e, reason: collision with root package name */
    public v20 f394832e;

    /* renamed from: f, reason: collision with root package name */
    public int f394833f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aj3)) {
            return false;
        }
        aj3 aj3Var = (aj3) fVar;
        return oy0.f.a(this.BaseResponse, aj3Var.BaseResponse) && oy0.f.a(this.f394831d, aj3Var.f394831d) && oy0.f.a(this.f394832e, aj3Var.f394832e) && oy0.f.a(Integer.valueOf(this.f394833f), Integer.valueOf(aj3Var.f394833f));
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
            xz6 xz6Var = this.f394831d;
            if (xz6Var != null) {
                aVar.i(2, xz6Var.computeSize());
                this.f394831d.writeFields(aVar);
            }
            v20 v20Var = this.f394832e;
            if (v20Var != null) {
                aVar.i(3, v20Var.computeSize());
                this.f394832e.writeFields(aVar);
            }
            aVar.e(4, this.f394833f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xz6 xz6Var2 = this.f394831d;
            if (xz6Var2 != null) {
                i17 += gl5.a.i(2, xz6Var2.computeSize());
            }
            v20 v20Var2 = this.f394832e;
            if (v20Var2 != null) {
                i17 += gl5.a.i(3, v20Var2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f394833f);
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
        aj3 aj3Var = (aj3) objArr[1];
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
                aj3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                xz6 xz6Var3 = new xz6();
                if (bArr2 != null && bArr2.length > 0) {
                    xz6Var3.parseFrom(bArr2);
                }
                aj3Var.f394831d = xz6Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            aj3Var.f394833f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            v20 v20Var3 = new v20();
            if (bArr3 != null && bArr3.length > 0) {
                v20Var3.parseFrom(bArr3);
            }
            aj3Var.f394832e = v20Var3;
        }
        return 0;
    }
}
