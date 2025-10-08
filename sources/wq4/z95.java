package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class z95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415858d;

    /* renamed from: e, reason: collision with root package name */
    public String f415859e;

    /* renamed from: f, reason: collision with root package name */
    public g86 f415860f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z95)) {
            return false;
        }
        z95 z95Var = (z95) fVar;
        return oy0.f.a(Integer.valueOf(this.f415858d), Integer.valueOf(z95Var.f415858d)) && oy0.f.a(this.f415859e, z95Var.f415859e) && oy0.f.a(this.f415860f, z95Var.f415860f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415858d);
            String str = this.f415859e;
            if (str != null) {
                aVar.j(2, str);
            }
            g86 g86Var = this.f415860f;
            if (g86Var != null) {
                aVar.i(3, g86Var.computeSize());
                this.f415860f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415858d) + 0;
            String str2 = this.f415859e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            g86 g86Var2 = this.f415860f;
            return g86Var2 != null ? iE + gl5.a.i(3, g86Var2.computeSize()) : iE;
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
        z95 z95Var = (z95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z95Var.f415858d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            z95Var.f415859e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            g86 g86Var3 = new g86();
            if (bArr != null && bArr.length > 0) {
                g86Var3.parseFrom(bArr);
            }
            z95Var.f415860f = g86Var3;
        }
        return 0;
    }
}
