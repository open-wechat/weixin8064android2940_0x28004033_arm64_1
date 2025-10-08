package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class x34 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413974d;

    /* renamed from: e, reason: collision with root package name */
    public s34 f413975e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x34)) {
            return false;
        }
        x34 x34Var = (x34) fVar;
        return oy0.f.a(this.BaseRequest, x34Var.BaseRequest) && oy0.f.a(this.f413974d, x34Var.f413974d) && oy0.f.a(this.f413975e, x34Var.f413975e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f413974d;
            if (str != null) {
                aVar.j(10, str);
            }
            s34 s34Var = this.f413975e;
            if (s34Var != null) {
                aVar.i(20, s34Var.computeSize());
                this.f413975e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f413974d;
            if (str2 != null) {
                i17 += gl5.a.j(10, str2);
            }
            s34 s34Var2 = this.f413975e;
            return s34Var2 != null ? i17 + gl5.a.i(20, s34Var2.computeSize()) : i17;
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
        x34 x34Var = (x34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                x34Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 10) {
            x34Var.f413974d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 20) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            s34 s34Var3 = new s34();
            if (bArr2 != null && bArr2.length > 0) {
                s34Var3.parseFrom(bArr2);
            }
            x34Var.f413975e = s34Var3;
        }
        return 0;
    }
}
