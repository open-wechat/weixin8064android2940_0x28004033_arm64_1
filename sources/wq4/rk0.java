package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rk0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409109d;

    /* renamed from: e, reason: collision with root package name */
    public int f409110e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f409111f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f409112g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rk0)) {
            return false;
        }
        rk0 rk0Var = (rk0) fVar;
        return oy0.f.a(this.BaseResponse, rk0Var.BaseResponse) && oy0.f.a(this.f409109d, rk0Var.f409109d) && oy0.f.a(Integer.valueOf(this.f409110e), Integer.valueOf(rk0Var.f409110e)) && oy0.f.a(this.f409111f, rk0Var.f409111f) && oy0.f.a(this.f409112g, rk0Var.f409112g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409111f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f409109d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f409110e);
            aVar.g(4, 8, linkedList);
            String str2 = this.f409112g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f409109d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f409110e) + gl5.a.g(4, 8, linkedList);
            String str4 = this.f409112g;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        rk0 rk0Var = (rk0) objArr[1];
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
                rk0Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rk0Var.f409109d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rk0Var.f409110e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            rk0Var.f409112g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            sk0 sk0Var = new sk0();
            if (bArr3 != null && bArr3.length > 0) {
                sk0Var.parseFrom(bArr3);
            }
            rk0Var.f409111f.add(sk0Var);
        }
        return 0;
    }
}
