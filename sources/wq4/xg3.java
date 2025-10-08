package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xg3 extends df5 {

    /* renamed from: d */
    public String f414305d;

    /* renamed from: e */
    public int f414306e;

    /* renamed from: f */
    public boolean f414307f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xg3)) {
            return false;
        }
        xg3 xg3Var = (xg3) fVar;
        return oy0.f.a(this.BaseRequest, xg3Var.BaseRequest) && oy0.f.a(this.f414305d, xg3Var.f414305d) && oy0.f.a(Integer.valueOf(this.f414306e), Integer.valueOf(xg3Var.f414306e)) && oy0.f.a(Boolean.valueOf(this.f414307f), Boolean.valueOf(xg3Var.f414307f));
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
            String str = this.f414305d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414306e);
            aVar.a(4, this.f414307f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f414305d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f414306e) + gl5.a.a(4, this.f414307f);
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
        xg3 xg3Var = (xg3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                xg3Var.f414305d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                xg3Var.f414306e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            xg3Var.f414307f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            xg3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
