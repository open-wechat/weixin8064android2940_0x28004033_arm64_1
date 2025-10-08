package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f405368d;

    /* renamed from: e */
    public pa0 f405369e;

    /* renamed from: f */
    public ta0 f405370f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n40)) {
            return false;
        }
        n40 n40Var = (n40) fVar;
        return oy0.f.a(Long.valueOf(this.f405368d), Long.valueOf(n40Var.f405368d)) && oy0.f.a(this.f405369e, n40Var.f405369e) && oy0.f.a(this.f405370f, n40Var.f405370f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405368d);
            pa0 pa0Var = this.f405369e;
            if (pa0Var != null) {
                aVar.i(2, pa0Var.computeSize());
                this.f405369e.writeFields(aVar);
            }
            ta0 ta0Var = this.f405370f;
            if (ta0Var != null) {
                aVar.i(3, ta0Var.computeSize());
                this.f405370f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f405368d) + 0;
            pa0 pa0Var2 = this.f405369e;
            if (pa0Var2 != null) {
                iH += gl5.a.i(2, pa0Var2.computeSize());
            }
            ta0 ta0Var2 = this.f405370f;
            return ta0Var2 != null ? iH + gl5.a.i(3, ta0Var2.computeSize()) : iH;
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
        n40 n40Var = (n40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n40Var.f405368d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                pa0 pa0Var3 = new pa0();
                if (bArr != null && bArr.length > 0) {
                    pa0Var3.parseFrom(bArr);
                }
                n40Var.f405369e = pa0Var3;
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
            ta0 ta0Var3 = new ta0();
            if (bArr2 != null && bArr2.length > 0) {
                ta0Var3.parseFrom(bArr2);
            }
            n40Var.f405370f = ta0Var3;
        }
        return 0;
    }
}
