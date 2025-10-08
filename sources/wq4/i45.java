package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401325d;

    /* renamed from: e, reason: collision with root package name */
    public String f401326e;

    /* renamed from: f, reason: collision with root package name */
    public String f401327f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f401328g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i45)) {
            return false;
        }
        i45 i45Var = (i45) fVar;
        return oy0.f.a(this.BaseResponse, i45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f401325d), Integer.valueOf(i45Var.f401325d)) && oy0.f.a(this.f401326e, i45Var.f401326e) && oy0.f.a(this.f401327f, i45Var.f401327f) && oy0.f.a(this.f401328g, i45Var.f401328g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401328g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f401325d);
            String str = this.f401326e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f401327f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401325d);
            String str3 = this.f401326e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f401327f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.g(5, 8, linkedList);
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
        i45 i45Var = (i45) objArr[1];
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
                i45Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            i45Var.f401325d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i45Var.f401326e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            i45Var.f401327f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            lw4 lw4Var = new lw4();
            if (bArr3 != null && bArr3.length > 0) {
                lw4Var.parseFrom(bArr3);
            }
            i45Var.f401328g.add(lw4Var);
        }
        return 0;
    }
}
