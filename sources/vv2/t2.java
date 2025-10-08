package vv2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class t2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public b f386783d;

    /* renamed from: e, reason: collision with root package name */
    public p3 f386784e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) fVar;
        return oy0.f.a(this.BaseResponse, t2Var.BaseResponse) && oy0.f.a(this.f386783d, t2Var.f386783d) && oy0.f.a(this.f386784e, t2Var.f386784e);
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
            b bVar = this.f386783d;
            if (bVar != null) {
                aVar.i(2, bVar.computeSize());
                this.f386783d.writeFields(aVar);
            }
            p3 p3Var = this.f386784e;
            if (p3Var != null) {
                aVar.i(3, p3Var.computeSize());
                this.f386784e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            b bVar2 = this.f386783d;
            if (bVar2 != null) {
                i17 += gl5.a.i(2, bVar2.computeSize());
            }
            p3 p3Var2 = this.f386784e;
            return p3Var2 != null ? i17 + gl5.a.i(3, p3Var2.computeSize()) : i17;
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
        t2 t2Var = (t2) objArr[1];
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
                t2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                b bVar3 = new b();
                if (bArr2 != null && bArr2.length > 0) {
                    bVar3.parseFrom(bArr2);
                }
                t2Var.f386783d = bVar3;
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
            p3 p3Var3 = new p3();
            if (bArr3 != null && bArr3.length > 0) {
                p3Var3.parseFrom(bArr3);
            }
            t2Var.f386784e = p3Var3;
        }
        return 0;
    }
}
