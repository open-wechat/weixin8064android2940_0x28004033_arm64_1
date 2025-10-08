package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x9 extends yf5 {

    /* renamed from: d */
    public int f414113d;

    /* renamed from: e */
    public String f414114e;

    /* renamed from: f */
    public sc f414115f;

    /* renamed from: g */
    public String f414116g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x9)) {
            return false;
        }
        x9 x9Var = (x9) fVar;
        return oy0.f.a(this.BaseResponse, x9Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f414113d), Integer.valueOf(x9Var.f414113d)) && oy0.f.a(this.f414114e, x9Var.f414114e) && oy0.f.a(this.f414115f, x9Var.f414115f) && oy0.f.a(this.f414116g, x9Var.f414116g);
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
            aVar.e(2, this.f414113d);
            String str = this.f414114e;
            if (str != null) {
                aVar.j(3, str);
            }
            sc scVar = this.f414115f;
            if (scVar != null) {
                aVar.i(4, scVar.computeSize());
                this.f414115f.writeFields(aVar);
            }
            String str2 = this.f414116g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414113d);
            String str3 = this.f414114e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            sc scVar2 = this.f414115f;
            if (scVar2 != null) {
                i17 += gl5.a.i(4, scVar2.computeSize());
            }
            String str4 = this.f414116g;
            return str4 != null ? i17 + gl5.a.j(5, str4) : i17;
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
        x9 x9Var = (x9) objArr[1];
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
                x9Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            x9Var.f414113d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            x9Var.f414114e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            x9Var.f414116g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            sc scVar3 = new sc();
            if (bArr2 != null && bArr2.length > 0) {
                scVar3.parseFrom(bArr2);
            }
            x9Var.f414115f = scVar3;
        }
        return 0;
    }
}
