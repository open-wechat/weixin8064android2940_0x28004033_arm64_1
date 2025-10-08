package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f409762d;

    /* renamed from: e, reason: collision with root package name */
    public lc0 f409763e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sb)) {
            return false;
        }
        sb sbVar = (sb) fVar;
        return oy0.f.a(this.f409762d, sbVar.f409762d) && oy0.f.a(this.f409763e, sbVar.f409763e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nh5 nh5Var = this.f409762d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f409762d.writeFields(aVar);
            }
            lc0 lc0Var = this.f409763e;
            if (lc0Var != null) {
                aVar.i(3, lc0Var.computeSize());
                this.f409763e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            nh5 nh5Var2 = this.f409762d;
            int i17 = nh5Var2 != null ? 0 + gl5.a.i(2, nh5Var2.computeSize()) : 0;
            lc0 lc0Var2 = this.f409763e;
            return lc0Var2 != null ? i17 + gl5.a.i(3, lc0Var2.computeSize()) : i17;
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
        sb sbVar = (sb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                nh5 nh5Var3 = new nh5();
                if (bArr != null && bArr.length > 0) {
                    nh5Var3.b(bArr);
                }
                sbVar.f409762d = nh5Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            lc0 lc0Var3 = new lc0();
            if (bArr2 != null && bArr2.length > 0) {
                lc0Var3.parseFrom(bArr2);
            }
            sbVar.f409763e = lc0Var3;
        }
        return 0;
    }
}
