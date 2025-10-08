package vv2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class k2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public u3 f386550d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386551e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f386552f;

    /* renamed from: g, reason: collision with root package name */
    public int f386553g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) fVar;
        return oy0.f.a(this.BaseResponse, k2Var.BaseResponse) && oy0.f.a(this.f386550d, k2Var.f386550d) && oy0.f.a(this.f386551e, k2Var.f386551e) && oy0.f.a(Boolean.valueOf(this.f386552f), Boolean.valueOf(k2Var.f386552f)) && oy0.f.a(Integer.valueOf(this.f386553g), Integer.valueOf(k2Var.f386553g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386551e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            u3 u3Var = this.f386550d;
            if (u3Var != null) {
                aVar.i(2, u3Var.computeSize());
                this.f386550d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            aVar.a(4, this.f386552f);
            aVar.e(5, this.f386553g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            u3 u3Var2 = this.f386550d;
            if (u3Var2 != null) {
                i17 += gl5.a.i(2, u3Var2.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList) + gl5.a.a(4, this.f386552f) + gl5.a.e(5, this.f386553g);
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
        k2 k2Var = (k2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                k2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                u3 u3Var3 = new u3();
                if (bArr3 != null && bArr3.length > 0) {
                    u3Var3.parseFrom(bArr3);
                }
                k2Var.f386550d = u3Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                k2Var.f386552f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            k2Var.f386553g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            f fVar = new f();
            if (bArr4 != null && bArr4.length > 0) {
                fVar.parseFrom(bArr4);
            }
            k2Var.f386551e.add(fVar);
        }
        return 0;
    }
}
