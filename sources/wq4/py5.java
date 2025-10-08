package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class py5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f407791d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public long f407792e;

    /* renamed from: f, reason: collision with root package name */
    public long f407793f;

    /* renamed from: g, reason: collision with root package name */
    public int f407794g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof py5)) {
            return false;
        }
        py5 py5Var = (py5) fVar;
        return oy0.f.a(this.BaseResponse, py5Var.BaseResponse) && oy0.f.a(this.f407791d, py5Var.f407791d) && oy0.f.a(Long.valueOf(this.f407792e), Long.valueOf(py5Var.f407792e)) && oy0.f.a(Long.valueOf(this.f407793f), Long.valueOf(py5Var.f407793f)) && oy0.f.a(Integer.valueOf(this.f407794g), Integer.valueOf(py5Var.f407794g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407791d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.h(3, this.f407792e);
            aVar.h(4, this.f407793f);
            aVar.e(5, this.f407794g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.h(3, this.f407792e) + gl5.a.h(4, this.f407793f) + gl5.a.e(5, this.f407794g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        py5 py5Var = (py5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                py5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                py5Var.f407792e = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                py5Var.f407793f = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            py5Var.f407794g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            SnsObject snsObject = new SnsObject();
            if (bArr3 != null && bArr3.length > 0) {
                snsObject.parseFrom(bArr3);
            }
            py5Var.f407791d.add(snsObject);
        }
        return 0;
    }
}
