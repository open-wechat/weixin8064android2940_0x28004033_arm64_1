package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407916d;

    /* renamed from: e, reason: collision with root package name */
    public String f407917e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f407918f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f407919g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q13)) {
            return false;
        }
        q13 q13Var = (q13) fVar;
        return oy0.f.a(this.BaseResponse, q13Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407916d), Integer.valueOf(q13Var.f407916d)) && oy0.f.a(this.f407917e, q13Var.f407917e) && oy0.f.a(this.f407918f, q13Var.f407918f) && oy0.f.a(this.f407919g, q13Var.f407919g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407919g;
        LinkedList linkedList2 = this.f407918f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f407916d);
            String str = this.f407917e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407916d);
            String str2 = this.f407917e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        q13 q13Var = (q13) objArr[1];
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
                q13Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            q13Var.f407916d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            q13Var.f407917e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                sc scVar = new sc();
                if (bArr3 != null && bArr3.length > 0) {
                    scVar.parseFrom(bArr3);
                }
                q13Var.f407918f.add(scVar);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            sc scVar2 = new sc();
            if (bArr4 != null && bArr4.length > 0) {
                scVar2.parseFrom(bArr4);
            }
            q13Var.f407919g.add(scVar2);
        }
        return 0;
    }
}
