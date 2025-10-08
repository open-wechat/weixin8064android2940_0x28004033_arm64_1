package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f405622d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public lf f405623e;

    /* renamed from: f, reason: collision with root package name */
    public int f405624f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nf)) {
            return false;
        }
        nf nfVar = (nf) fVar;
        return oy0.f.a(this.f405622d, nfVar.f405622d) && oy0.f.a(this.f405623e, nfVar.f405623e) && oy0.f.a(Integer.valueOf(this.f405624f), Integer.valueOf(nfVar.f405624f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f405622d);
            lf lfVar = this.f405623e;
            if (lfVar != null) {
                aVar.i(2, lfVar.computeSize());
                this.f405623e.writeFields(aVar);
            }
            aVar.e(3, this.f405624f);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f405622d) + 0;
            lf lfVar2 = this.f405623e;
            if (lfVar2 != null) {
                iG += gl5.a.i(2, lfVar2.computeSize());
            }
            return iG + gl5.a.e(3, this.f405624f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405622d.clear();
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
        nf nfVar = (nf) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                mf mfVar = new mf();
                if (bArr2 != null && bArr2.length > 0) {
                    mfVar.parseFrom(bArr2);
                }
                nfVar.f405622d.add(mfVar);
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            nfVar.f405624f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            lf lfVar3 = new lf();
            if (bArr3 != null && bArr3.length > 0) {
                lfVar3.parseFrom(bArr3);
            }
            nfVar.f405623e = lfVar3;
        }
        return 0;
    }
}
