package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class oi5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f406586d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f406587e;

    /* renamed from: f, reason: collision with root package name */
    public String f406588f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oi5)) {
            return false;
        }
        oi5 oi5Var = (oi5) fVar;
        return oy0.f.a(this.BaseResponse, oi5Var.BaseResponse) && oy0.f.a(this.f406586d, oi5Var.f406586d) && oy0.f.a(Boolean.valueOf(this.f406587e), Boolean.valueOf(oi5Var.f406587e)) && oy0.f.a(this.f406588f, oi5Var.f406588f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406586d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f406587e);
            String str = this.f406588f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f406587e);
            String str2 = this.f406588f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        oi5 oi5Var = (oi5) objArr[1];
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
                oi5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                oi5Var.f406587e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            oi5Var.f406588f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            bg5 bg5Var = new bg5();
            if (bArr3 != null && bArr3.length > 0) {
                bg5Var.parseFrom(bArr3);
            }
            oi5Var.f406586d.add(bg5Var);
        }
        return 0;
    }
}
