package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tu5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411071d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f411072e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tu5)) {
            return false;
        }
        tu5 tu5Var = (tu5) fVar;
        return oy0.f.a(Long.valueOf(this.f411071d), Long.valueOf(tu5Var.f411071d)) && oy0.f.a(this.f411072e, tu5Var.f411072e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411071d);
            oh5 oh5Var = this.f411072e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f411072e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411071d) + 0;
            oh5 oh5Var2 = this.f411072e;
            return oh5Var2 != null ? iH + gl5.a.i(2, oh5Var2.computeSize()) : iH;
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
        tu5 tu5Var = (tu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tu5Var.f411071d = aVar3.i(iIntValue);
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
            tu5Var.f411072e = oh5Var3;
        }
        return 0;
    }
}
