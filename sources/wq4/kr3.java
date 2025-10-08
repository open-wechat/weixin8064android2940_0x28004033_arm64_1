package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kr3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403392d;

    /* renamed from: e, reason: collision with root package name */
    public int f403393e;

    /* renamed from: f, reason: collision with root package name */
    public int f403394f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kr3)) {
            return false;
        }
        kr3 kr3Var = (kr3) fVar;
        return oy0.f.a(this.BaseRequest, kr3Var.BaseRequest) && oy0.f.a(this.f403392d, kr3Var.f403392d) && oy0.f.a(Integer.valueOf(this.f403393e), Integer.valueOf(kr3Var.f403393e)) && oy0.f.a(Integer.valueOf(this.f403394f), Integer.valueOf(kr3Var.f403394f));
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
            String str = this.f403392d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f403393e);
            aVar.e(4, this.f403394f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f403392d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f403393e) + gl5.a.e(4, this.f403394f);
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
        kr3 kr3Var = (kr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                kr3Var.f403392d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                kr3Var.f403393e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            kr3Var.f403394f = aVar3.g(iIntValue);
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
            kr3Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
