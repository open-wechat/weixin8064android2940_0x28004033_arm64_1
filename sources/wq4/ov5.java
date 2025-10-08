package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ov5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public SnsObject f406841d;

    /* renamed from: e, reason: collision with root package name */
    public zx5 f406842e;

    /* renamed from: f, reason: collision with root package name */
    public int f406843f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ov5)) {
            return false;
        }
        ov5 ov5Var = (ov5) fVar;
        return oy0.f.a(this.BaseResponse, ov5Var.BaseResponse) && oy0.f.a(this.f406841d, ov5Var.f406841d) && oy0.f.a(this.f406842e, ov5Var.f406842e) && oy0.f.a(Integer.valueOf(this.f406843f), Integer.valueOf(ov5Var.f406843f));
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
            SnsObject snsObject = this.f406841d;
            if (snsObject != null) {
                aVar.i(2, snsObject.computeSize());
                this.f406841d.writeFields(aVar);
            }
            zx5 zx5Var = this.f406842e;
            if (zx5Var != null) {
                aVar.i(3, zx5Var.computeSize());
                this.f406842e.writeFields(aVar);
            }
            aVar.e(4, this.f406843f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            SnsObject snsObject2 = this.f406841d;
            if (snsObject2 != null) {
                i17 += gl5.a.i(2, snsObject2.computeSize());
            }
            zx5 zx5Var2 = this.f406842e;
            if (zx5Var2 != null) {
                i17 += gl5.a.i(3, zx5Var2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f406843f);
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
        ov5 ov5Var = (ov5) objArr[1];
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
                ov5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                SnsObject snsObject3 = new SnsObject();
                if (bArr2 != null && bArr2.length > 0) {
                    snsObject3.parseFrom(bArr2);
                }
                ov5Var.f406841d = snsObject3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            ov5Var.f406843f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            zx5 zx5Var3 = new zx5();
            if (bArr3 != null && bArr3.length > 0) {
                zx5Var3.parseFrom(bArr3);
            }
            ov5Var.f406842e = zx5Var3;
        }
        return 0;
    }
}
