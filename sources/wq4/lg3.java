package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lg3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public pi6 f404041d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404042e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404043f;

    /* renamed from: g, reason: collision with root package name */
    public int f404044g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lg3)) {
            return false;
        }
        lg3 lg3Var = (lg3) fVar;
        return oy0.f.a(this.BaseResponse, lg3Var.BaseResponse) && oy0.f.a(this.f404041d, lg3Var.f404041d) && oy0.f.a(this.f404042e, lg3Var.f404042e) && oy0.f.a(this.f404043f, lg3Var.f404043f) && oy0.f.a(Integer.valueOf(this.f404044g), Integer.valueOf(lg3Var.f404044g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404042e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            pi6 pi6Var = this.f404041d;
            if (pi6Var != null) {
                aVar.i(2, pi6Var.computeSize());
                this.f404041d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f404043f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f404044g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            pi6 pi6Var2 = this.f404041d;
            if (pi6Var2 != null) {
                i17 += gl5.a.i(2, pi6Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f404043f;
            if (gVar2 != null) {
                iG += gl5.a.b(4, gVar2);
            }
            return iG + gl5.a.e(5, this.f404044g);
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
        lg3 lg3Var = (lg3) objArr[1];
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
                lg3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                pi6 pi6Var3 = new pi6();
                if (bArr3 != null && bArr3.length > 0) {
                    pi6Var3.parseFrom(bArr3);
                }
                lg3Var.f404041d = pi6Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                lg3Var.f404043f = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            lg3Var.f404044g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            ni6 ni6Var = new ni6();
            if (bArr4 != null && bArr4.length > 0) {
                ni6Var.parseFrom(bArr4);
            }
            lg3Var.f404042e.add(ni6Var);
        }
        return 0;
    }
}
