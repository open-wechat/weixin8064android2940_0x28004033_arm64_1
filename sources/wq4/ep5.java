package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ep5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398366d;

    /* renamed from: e, reason: collision with root package name */
    public int f398367e;

    /* renamed from: f, reason: collision with root package name */
    public yi f398368f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ep5)) {
            return false;
        }
        ep5 ep5Var = (ep5) fVar;
        return oy0.f.a(this.BaseRequest, ep5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f398366d), Integer.valueOf(ep5Var.f398366d)) && oy0.f.a(Integer.valueOf(this.f398367e), Integer.valueOf(ep5Var.f398367e)) && oy0.f.a(this.f398368f, ep5Var.f398368f);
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
            aVar.e(2, this.f398366d);
            aVar.e(3, this.f398367e);
            yi yiVar = this.f398368f;
            if (yiVar != null) {
                aVar.i(4, yiVar.computeSize());
                this.f398368f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398366d) + gl5.a.e(3, this.f398367e);
            yi yiVar2 = this.f398368f;
            return yiVar2 != null ? i17 + gl5.a.i(4, yiVar2.computeSize()) : i17;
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
        ep5 ep5Var = (ep5) objArr[1];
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
                ep5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ep5Var.f398366d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ep5Var.f398367e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            yi yiVar3 = new yi();
            if (bArr2 != null && bArr2.length > 0) {
                yiVar3.parseFrom(bArr2);
            }
            ep5Var.f398368f = yiVar3;
        }
        return 0;
    }
}
