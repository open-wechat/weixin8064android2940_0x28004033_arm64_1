package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wg6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413382d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f413383e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f413384f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wg6)) {
            return false;
        }
        wg6 wg6Var = (wg6) fVar;
        return oy0.f.a(this.BaseRequest, wg6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f413382d), Integer.valueOf(wg6Var.f413382d)) && oy0.f.a(this.f413383e, wg6Var.f413383e) && oy0.f.a(Integer.valueOf(this.f413384f), Integer.valueOf(wg6Var.f413384f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413383e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f413382d);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f413384f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413382d) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f413384f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        wg6 wg6Var = (wg6) objArr[1];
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
                wg6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            wg6Var.f413382d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            wg6Var.f413384f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            jf0 jf0Var = new jf0();
            if (bArr3 != null && bArr3.length > 0) {
                jf0Var.parseFrom(bArr3);
            }
            wg6Var.f413383e.add(jf0Var);
        }
        return 0;
    }
}
