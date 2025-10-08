package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gv2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400322d;

    /* renamed from: e, reason: collision with root package name */
    public String f400323e;

    /* renamed from: f, reason: collision with root package name */
    public t50 f400324f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gv2)) {
            return false;
        }
        gv2 gv2Var = (gv2) fVar;
        return oy0.f.a(this.BaseResponse, gv2Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400322d), Integer.valueOf(gv2Var.f400322d)) && oy0.f.a(this.f400323e, gv2Var.f400323e) && oy0.f.a(this.f400324f, gv2Var.f400324f);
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
            aVar.e(2, this.f400322d);
            String str = this.f400323e;
            if (str != null) {
                aVar.j(3, str);
            }
            t50 t50Var = this.f400324f;
            if (t50Var != null) {
                aVar.i(4, t50Var.computeSize());
                this.f400324f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400322d);
            String str2 = this.f400323e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            t50 t50Var2 = this.f400324f;
            return t50Var2 != null ? i17 + gl5.a.i(4, t50Var2.computeSize()) : i17;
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
        gv2 gv2Var = (gv2) objArr[1];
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
                gv2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            gv2Var.f400322d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gv2Var.f400323e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            t50 t50Var3 = new t50();
            if (bArr2 != null && bArr2.length > 0) {
                t50Var3.parseFrom(bArr2);
            }
            gv2Var.f400324f = t50Var3;
        }
        return 0;
    }
}
