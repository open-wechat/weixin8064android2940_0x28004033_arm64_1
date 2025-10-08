package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kz4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403624d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f403625e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f403626f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kz4)) {
            return false;
        }
        kz4 kz4Var = (kz4) fVar;
        return oy0.f.a(this.BaseRequest, kz4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f403624d), Integer.valueOf(kz4Var.f403624d)) && oy0.f.a(this.f403625e, kz4Var.f403625e) && oy0.f.a(Integer.valueOf(this.f403626f), Integer.valueOf(kz4Var.f403626f));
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
            aVar.e(2, this.f403624d);
            aVar.g(3, 8, this.f403625e);
            aVar.e(4, this.f403626f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403624d) + gl5.a.g(3, 8, this.f403625e) + gl5.a.e(4, this.f403626f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f403625e.clear();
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
        kz4 kz4Var = (kz4) objArr[1];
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
                kz4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            kz4Var.f403624d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            kz4Var.f403626f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            wh5 wh5Var = new wh5();
            if (bArr3 != null && bArr3.length > 0) {
                wh5Var.parseFrom(bArr3);
            }
            kz4Var.f403625e.add(wh5Var);
        }
        return 0;
    }
}
