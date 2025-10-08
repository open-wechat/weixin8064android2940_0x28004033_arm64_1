package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l25 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403688d;

    /* renamed from: e, reason: collision with root package name */
    public long f403689e;

    /* renamed from: f, reason: collision with root package name */
    public long f403690f;

    /* renamed from: g, reason: collision with root package name */
    public long f403691g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l25)) {
            return false;
        }
        l25 l25Var = (l25) fVar;
        return oy0.f.a(this.BaseRequest, l25Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f403688d), Integer.valueOf(l25Var.f403688d)) && oy0.f.a(Long.valueOf(this.f403689e), Long.valueOf(l25Var.f403689e)) && oy0.f.a(Long.valueOf(this.f403690f), Long.valueOf(l25Var.f403690f)) && oy0.f.a(Long.valueOf(this.f403691g), Long.valueOf(l25Var.f403691g));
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
            aVar.e(2, this.f403688d);
            aVar.h(3, this.f403689e);
            aVar.h(4, this.f403690f);
            aVar.h(5, this.f403691g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403688d) + gl5.a.h(3, this.f403689e) + gl5.a.h(4, this.f403690f) + gl5.a.h(5, this.f403691g);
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
        l25 l25Var = (l25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                l25Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            l25Var.f403688d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            l25Var.f403689e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            l25Var.f403690f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        l25Var.f403691g = aVar3.i(iIntValue);
        return 0;
    }
}
