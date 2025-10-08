package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r55 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408777d;

    /* renamed from: e, reason: collision with root package name */
    public String f408778e;

    /* renamed from: f, reason: collision with root package name */
    public pe6 f408779f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r55)) {
            return false;
        }
        r55 r55Var = (r55) fVar;
        return oy0.f.a(this.BaseResponse, r55Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408777d), Integer.valueOf(r55Var.f408777d)) && oy0.f.a(this.f408778e, r55Var.f408778e) && oy0.f.a(this.f408779f, r55Var.f408779f);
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
            aVar.e(2, this.f408777d);
            String str = this.f408778e;
            if (str != null) {
                aVar.j(3, str);
            }
            pe6 pe6Var = this.f408779f;
            if (pe6Var != null) {
                aVar.i(4, pe6Var.computeSize());
                this.f408779f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408777d);
            String str2 = this.f408778e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            pe6 pe6Var2 = this.f408779f;
            return pe6Var2 != null ? i17 + gl5.a.i(4, pe6Var2.computeSize()) : i17;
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
        r55 r55Var = (r55) objArr[1];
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
                r55Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            r55Var.f408777d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            r55Var.f408778e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            pe6 pe6Var3 = new pe6();
            if (bArr2 != null && bArr2.length > 0) {
                pe6Var3.parseFrom(bArr2);
            }
            r55Var.f408779f = pe6Var3;
        }
        return 0;
    }
}
