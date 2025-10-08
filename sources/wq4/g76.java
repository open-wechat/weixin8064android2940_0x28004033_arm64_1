package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g76 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399671d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f399672e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g76)) {
            return false;
        }
        g76 g76Var = (g76) fVar;
        return oy0.f.a(Integer.valueOf(this.f399671d), Integer.valueOf(g76Var.f399671d)) && oy0.f.a(this.f399672e, g76Var.f399672e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399671d);
            oh5 oh5Var = this.f399672e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f399672e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399671d) + 0;
            oh5 oh5Var2 = this.f399672e;
            return oh5Var2 != null ? iE + gl5.a.i(2, oh5Var2.computeSize()) : iE;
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
        g76 g76Var = (g76) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g76Var.f399671d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var3 = new oh5();
            if (bArr != null && bArr.length > 0) {
                oh5Var3.b(bArr);
            }
            g76Var.f399672e = oh5Var3;
        }
        return 0;
    }
}
