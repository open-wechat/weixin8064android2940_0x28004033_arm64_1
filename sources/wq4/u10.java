package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u10 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411218d;

    /* renamed from: e, reason: collision with root package name */
    public String f411219e;

    /* renamed from: f, reason: collision with root package name */
    public e34 f411220f;

    /* renamed from: g, reason: collision with root package name */
    public String f411221g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u10)) {
            return false;
        }
        u10 u10Var = (u10) fVar;
        return oy0.f.a(this.BaseResponse, u10Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411218d), Integer.valueOf(u10Var.f411218d)) && oy0.f.a(this.f411219e, u10Var.f411219e) && oy0.f.a(this.f411220f, u10Var.f411220f) && oy0.f.a(this.f411221g, u10Var.f411221g);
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
            aVar.e(2, this.f411218d);
            String str = this.f411219e;
            if (str != null) {
                aVar.j(3, str);
            }
            e34 e34Var = this.f411220f;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.f411220f.writeFields(aVar);
            }
            String str2 = this.f411221g;
            if (str2 != null) {
                aVar.j(100, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411218d);
            String str3 = this.f411219e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            e34 e34Var2 = this.f411220f;
            if (e34Var2 != null) {
                i17 += gl5.a.i(99, e34Var2.computeSize());
            }
            String str4 = this.f411221g;
            return str4 != null ? i17 + gl5.a.j(100, str4) : i17;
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
        u10 u10Var = (u10) objArr[1];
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
                u10Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            u10Var.f411218d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            u10Var.f411219e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 99) {
            if (iIntValue != 100) {
                return -1;
            }
            u10Var.f411221g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            e34 e34Var3 = new e34();
            if (bArr2 != null && bArr2.length > 0) {
                e34Var3.parseFrom(bArr2);
            }
            u10Var.f411220f = e34Var3;
        }
        return 0;
    }
}
