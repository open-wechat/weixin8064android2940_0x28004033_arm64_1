package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403783d;

    /* renamed from: e, reason: collision with root package name */
    public ko f403784e;

    /* renamed from: f, reason: collision with root package name */
    public ko f403785f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l6)) {
            return false;
        }
        l6 l6Var = (l6) fVar;
        return oy0.f.a(this.f403783d, l6Var.f403783d) && oy0.f.a(this.f403784e, l6Var.f403784e) && oy0.f.a(this.f403785f, l6Var.f403785f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403783d;
            if (str != null) {
                aVar.j(1, str);
            }
            ko koVar = this.f403784e;
            if (koVar != null) {
                aVar.i(2, koVar.computeSize());
                this.f403784e.writeFields(aVar);
            }
            ko koVar2 = this.f403785f;
            if (koVar2 != null) {
                aVar.i(3, koVar2.computeSize());
                this.f403785f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f403783d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            ko koVar3 = this.f403784e;
            if (koVar3 != null) {
                iJ += gl5.a.i(2, koVar3.computeSize());
            }
            ko koVar4 = this.f403785f;
            return koVar4 != null ? iJ + gl5.a.i(3, koVar4.computeSize()) : iJ;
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
        l6 l6Var = (l6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l6Var.f403783d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ko koVar5 = new ko();
                if (bArr != null && bArr.length > 0) {
                    koVar5.parseFrom(bArr);
                }
                l6Var.f403784e = koVar5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ko koVar6 = new ko();
            if (bArr2 != null && bArr2.length > 0) {
                koVar6.parseFrom(bArr2);
            }
            l6Var.f403785f = koVar6;
        }
        return 0;
    }
}
