package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dr5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f397554d;

    /* renamed from: e, reason: collision with root package name */
    public int f397555e;

    /* renamed from: f, reason: collision with root package name */
    public int f397556f;

    /* renamed from: g, reason: collision with root package name */
    public int f397557g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dr5)) {
            return false;
        }
        dr5 dr5Var = (dr5) fVar;
        return oy0.f.a(this.BaseResponse, dr5Var.BaseResponse) && oy0.f.a(this.f397554d, dr5Var.f397554d) && oy0.f.a(Integer.valueOf(this.f397555e), Integer.valueOf(dr5Var.f397555e)) && oy0.f.a(Integer.valueOf(this.f397556f), Integer.valueOf(dr5Var.f397556f)) && oy0.f.a(Integer.valueOf(this.f397557g), Integer.valueOf(dr5Var.f397557g));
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
            nh5 nh5Var = this.f397554d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f397554d.writeFields(aVar);
            }
            aVar.e(3, this.f397555e);
            aVar.e(4, this.f397556f);
            aVar.e(5, this.f397557g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f397554d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f397555e) + gl5.a.e(4, this.f397556f) + gl5.a.e(5, this.f397557g);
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
        dr5 dr5Var = (dr5) objArr[1];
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
                dr5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                dr5Var.f397555e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                dr5Var.f397556f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            dr5Var.f397557g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            dr5Var.f397554d = nh5Var3;
        }
        return 0;
    }
}
