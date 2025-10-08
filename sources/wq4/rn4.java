package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rn4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409182d;

    /* renamed from: e, reason: collision with root package name */
    public int f409183e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f409184f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rn4)) {
            return false;
        }
        rn4 rn4Var = (rn4) fVar;
        return oy0.f.a(this.BaseRequest, rn4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409182d), Integer.valueOf(rn4Var.f409182d)) && oy0.f.a(Integer.valueOf(this.f409183e), Integer.valueOf(rn4Var.f409183e)) && oy0.f.a(this.f409184f, rn4Var.f409184f);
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
            aVar.e(2, this.f409182d);
            aVar.e(3, this.f409183e);
            aVar.g(4, 8, this.f409184f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409182d) + gl5.a.e(3, this.f409183e) + gl5.a.g(4, 8, this.f409184f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409184f.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        rn4 rn4Var = (rn4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                rn4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rn4Var.f409182d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rn4Var.f409183e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            bo6 bo6Var = new bo6();
            if (bArr3 != null && bArr3.length > 0) {
                bo6Var.parseFrom(bArr3);
            }
            rn4Var.f409184f.add(bo6Var);
        }
        return 0;
    }
}
