package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class u13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public do3 f411222d;

    /* renamed from: e, reason: collision with root package name */
    public String f411223e;

    /* renamed from: f, reason: collision with root package name */
    public ao3 f411224f;

    /* renamed from: g, reason: collision with root package name */
    public int f411225g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u13)) {
            return false;
        }
        u13 u13Var = (u13) fVar;
        return oy0.f.a(this.BaseResponse, u13Var.BaseResponse) && oy0.f.a(this.f411222d, u13Var.f411222d) && oy0.f.a(this.f411223e, u13Var.f411223e) && oy0.f.a(this.f411224f, u13Var.f411224f) && oy0.f.a(Integer.valueOf(this.f411225g), Integer.valueOf(u13Var.f411225g));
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
            do3 do3Var = this.f411222d;
            if (do3Var != null) {
                aVar.i(2, do3Var.computeSize());
                this.f411222d.writeFields(aVar);
            }
            String str = this.f411223e;
            if (str != null) {
                aVar.j(3, str);
            }
            ao3 ao3Var = this.f411224f;
            if (ao3Var != null) {
                aVar.i(4, ao3Var.computeSize());
                this.f411224f.writeFields(aVar);
            }
            aVar.e(5, this.f411225g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            do3 do3Var2 = this.f411222d;
            if (do3Var2 != null) {
                i17 += gl5.a.i(2, do3Var2.computeSize());
            }
            String str2 = this.f411223e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            ao3 ao3Var2 = this.f411224f;
            if (ao3Var2 != null) {
                i17 += gl5.a.i(4, ao3Var2.computeSize());
            }
            return i17 + gl5.a.e(5, this.f411225g);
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
        u13 u13Var = (u13) objArr[1];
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
                u13Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                do3 do3Var3 = new do3();
                if (bArr2 != null && bArr2.length > 0) {
                    do3Var3.parseFrom(bArr2);
                }
                u13Var.f411222d = do3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            u13Var.f411223e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            u13Var.f411225g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            ao3 ao3Var3 = new ao3();
            if (bArr3 != null && bArr3.length > 0) {
                ao3Var3.parseFrom(bArr3);
            }
            u13Var.f411224f = ao3Var3;
        }
        return 0;
    }
}
