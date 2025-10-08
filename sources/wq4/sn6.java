package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sn6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410044d;

    /* renamed from: e, reason: collision with root package name */
    public int f410045e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f410046f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f410047g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sn6)) {
            return false;
        }
        sn6 sn6Var = (sn6) fVar;
        return oy0.f.a(this.BaseResponse, sn6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410044d), Integer.valueOf(sn6Var.f410044d)) && oy0.f.a(Integer.valueOf(this.f410045e), Integer.valueOf(sn6Var.f410045e)) && oy0.f.a(this.f410046f, sn6Var.f410046f) && oy0.f.a(this.f410047g, sn6Var.f410047g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410046f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f410044d);
            aVar.e(3, this.f410045e);
            aVar.g(4, 8, linkedList);
            String str = this.f410047g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410044d) + gl5.a.e(3, this.f410045e) + gl5.a.g(4, 8, linkedList);
            String str2 = this.f410047g;
            return str2 != null ? i17 + gl5.a.j(5, str2) : i17;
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
        sn6 sn6Var = (sn6) objArr[1];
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
                sn6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            sn6Var.f410044d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            sn6Var.f410045e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            sn6Var.f410047g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            oh5 oh5Var = new oh5();
            if (bArr3 != null && bArr3.length > 0) {
                oh5Var.b(bArr3);
            }
            sn6Var.f410046f.add(oh5Var);
        }
        return 0;
    }
}
