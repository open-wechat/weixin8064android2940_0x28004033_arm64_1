package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bj3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f395611d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f395612e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f395613f = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bj3)) {
            return false;
        }
        bj3 bj3Var = (bj3) fVar;
        return oy0.f.a(this.BaseRequest, bj3Var.BaseRequest) && oy0.f.a(this.f395611d, bj3Var.f395611d) && oy0.f.a(Boolean.valueOf(this.f395612e), Boolean.valueOf(bj3Var.f395612e)) && oy0.f.a(Integer.valueOf(this.f395613f), Integer.valueOf(bj3Var.f395613f));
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
            String str = this.f395611d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f395612e);
            aVar.e(4, this.f395613f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f395611d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.a(3, this.f395612e) + gl5.a.e(4, this.f395613f);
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
        bj3 bj3Var = (bj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                bj3Var.f395611d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                bj3Var.f395612e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            bj3Var.f395613f = aVar3.g(iIntValue);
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
            bj3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
