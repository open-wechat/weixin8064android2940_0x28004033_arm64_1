package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jf extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402321d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f402322e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f402323f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jf)) {
            return false;
        }
        jf jfVar = (jf) fVar;
        return oy0.f.a(this.BaseResponse, jfVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402321d), Integer.valueOf(jfVar.f402321d)) && oy0.f.a(this.f402322e, jfVar.f402322e) && oy0.f.a(this.f402323f, jfVar.f402323f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402323f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f402321d);
            aVar.k(3, 2, this.f402322e);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402321d) + gl5.a.k(3, 2, this.f402322e) + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402322e.clear();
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
        jf jfVar = (jf) objArr[1];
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
                jfVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            jfVar.f402321d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            byte[] bArr3 = aVar3.d(iIntValue).f181696a;
            jl5.a aVar4 = new jl5.a(bArr3, 0, bArr3.length);
            LinkedList linkedList2 = new LinkedList();
            while (aVar4.f280927c < aVar4.f280926b) {
                linkedList2.add(Integer.valueOf(aVar4.f()));
            }
            jfVar.f402322e = linkedList2;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr4 = (byte[]) linkedListJ2.get(i18);
            fm0 fm0Var = new fm0();
            if (bArr4 != null && bArr4.length > 0) {
                fm0Var.parseFrom(bArr4);
            }
            jfVar.f402323f.add(fm0Var);
        }
        return 0;
    }
}
