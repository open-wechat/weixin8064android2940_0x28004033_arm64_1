package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kg extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403089d;

    /* renamed from: e, reason: collision with root package name */
    public String f403090e;

    /* renamed from: f, reason: collision with root package name */
    public dy4 f403091f;

    /* renamed from: g, reason: collision with root package name */
    public cq4 f403092g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kg)) {
            return false;
        }
        kg kgVar = (kg) fVar;
        return oy0.f.a(this.BaseResponse, kgVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403089d), Integer.valueOf(kgVar.f403089d)) && oy0.f.a(this.f403090e, kgVar.f403090e) && oy0.f.a(this.f403091f, kgVar.f403091f) && oy0.f.a(this.f403092g, kgVar.f403092g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f403089d);
            String str = this.f403090e;
            if (str != null) {
                aVar.j(3, str);
            }
            dy4 dy4Var = this.f403091f;
            if (dy4Var != null) {
                aVar.i(6, dy4Var.computeSize());
                this.f403091f.writeFields(aVar);
            }
            cq4 cq4Var = this.f403092g;
            if (cq4Var != null) {
                aVar.i(7, cq4Var.computeSize());
                this.f403092g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403089d);
            String str2 = this.f403090e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            dy4 dy4Var2 = this.f403091f;
            if (dy4Var2 != null) {
                i17 += gl5.a.i(6, dy4Var2.computeSize());
            }
            cq4 cq4Var2 = this.f403092g;
            return cq4Var2 != null ? i17 + gl5.a.i(7, cq4Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        kg kgVar = (kg) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                kgVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            kgVar.f403089d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kgVar.f403090e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 6) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                dy4 dy4Var3 = new dy4();
                if (bArr2 != null && bArr2.length > 0) {
                    dy4Var3.parseFrom(bArr2);
                }
                kgVar.f403091f = dy4Var3;
            }
            return 0;
        }
        if (iIntValue != 7) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            cq4 cq4Var3 = new cq4();
            if (bArr3 != null && bArr3.length > 0) {
                cq4Var3.parseFrom(bArr3);
            }
            kgVar.f403092g = cq4Var3;
        }
        return 0;
    }
}
