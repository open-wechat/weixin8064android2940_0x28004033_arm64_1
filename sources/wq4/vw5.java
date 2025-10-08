package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vw5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412929d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f412930e;

    /* renamed from: f, reason: collision with root package name */
    public int f412931f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vw5)) {
            return false;
        }
        vw5 vw5Var = (vw5) fVar;
        return oy0.f.a(Integer.valueOf(this.f412929d), Integer.valueOf(vw5Var.f412929d)) && oy0.f.a(this.f412930e, vw5Var.f412930e) && oy0.f.a(Integer.valueOf(this.f412931f), Integer.valueOf(vw5Var.f412931f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412929d);
            oh5 oh5Var = this.f412930e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f412930e.writeFields(aVar);
            }
            aVar.e(3, this.f412931f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412929d) + 0;
            oh5 oh5Var2 = this.f412930e;
            if (oh5Var2 != null) {
                iE += gl5.a.i(2, oh5Var2.computeSize());
            }
            return iE + gl5.a.e(3, this.f412931f);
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
        vw5 vw5Var = (vw5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vw5Var.f412929d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            vw5Var.f412931f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var3 = new oh5();
            if (bArr != null && bArr.length > 0) {
                oh5Var3.b(bArr);
            }
            vw5Var.f412930e = oh5Var3;
        }
        return 0;
    }
}
