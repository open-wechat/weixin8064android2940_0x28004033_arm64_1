package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q60 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408052d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f408053e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f408054f;

    /* renamed from: g, reason: collision with root package name */
    public String f408055g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q60)) {
            return false;
        }
        q60 q60Var = (q60) fVar;
        return oy0.f.a(this.BaseResponse, q60Var.BaseResponse) && oy0.f.a(this.f408052d, q60Var.f408052d) && oy0.f.a(this.f408053e, q60Var.f408053e) && oy0.f.a(this.f408054f, q60Var.f408054f) && oy0.f.a(this.f408055g, q60Var.f408055g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408053e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f408052d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            String str2 = this.f408054f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f408055g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f408052d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            String str5 = this.f408054f;
            if (str5 != null) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f408055g;
            return str6 != null ? iG + gl5.a.j(5, str6) : iG;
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
        q60 q60Var = (q60) objArr[1];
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
                q60Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            q60Var.f408052d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                q60Var.f408054f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            q60Var.f408055g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            eo4 eo4Var = new eo4();
            if (bArr3 != null && bArr3.length > 0) {
                eo4Var.parseFrom(bArr3);
            }
            q60Var.f408053e.add(eo4Var);
        }
        return 0;
    }
}
