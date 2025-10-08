package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k45 extends yf5 {

    /* renamed from: d */
    public int f402877d;

    /* renamed from: e */
    public String f402878e;

    /* renamed from: f */
    public String f402879f;

    /* renamed from: g */
    public final LinkedList f402880g = new LinkedList();

    /* renamed from: h */
    public dy4 f402881h;

    /* renamed from: i */
    public String f402882i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k45)) {
            return false;
        }
        k45 k45Var = (k45) fVar;
        return oy0.f.a(this.BaseResponse, k45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402877d), Integer.valueOf(k45Var.f402877d)) && oy0.f.a(this.f402878e, k45Var.f402878e) && oy0.f.a(this.f402879f, k45Var.f402879f) && oy0.f.a(this.f402880g, k45Var.f402880g) && oy0.f.a(this.f402881h, k45Var.f402881h) && oy0.f.a(this.f402882i, k45Var.f402882i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402880g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f402877d);
            String str = this.f402878e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402879f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList);
            dy4 dy4Var = this.f402881h;
            if (dy4Var != null) {
                aVar.i(6, dy4Var.computeSize());
                this.f402881h.writeFields(aVar);
            }
            String str3 = this.f402882i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402877d);
            String str4 = this.f402878e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f402879f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iG = i17 + gl5.a.g(5, 8, linkedList);
            dy4 dy4Var2 = this.f402881h;
            if (dy4Var2 != null) {
                iG += gl5.a.i(6, dy4Var2.computeSize());
            }
            String str6 = this.f402882i;
            return str6 != null ? iG + gl5.a.j(7, str6) : iG;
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
        k45 k45Var = (k45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    k45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                k45Var.f402877d = aVar3.g(iIntValue);
                return 0;
            case 3:
                k45Var.f402878e = aVar3.k(iIntValue);
                return 0;
            case 4:
                k45Var.f402879f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    qc qcVar = new qc();
                    if (bArr3 != null && bArr3.length > 0) {
                        qcVar.parseFrom(bArr3);
                    }
                    k45Var.f402880g.add(qcVar);
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    dy4 dy4Var3 = new dy4();
                    if (bArr4 != null && bArr4.length > 0) {
                        dy4Var3.parseFrom(bArr4);
                    }
                    k45Var.f402881h = dy4Var3;
                }
                return 0;
            case 7:
                k45Var.f402882i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
