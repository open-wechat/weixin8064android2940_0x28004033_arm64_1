package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sw5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f410251d;

    /* renamed from: e, reason: collision with root package name */
    public int f410252e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f410253f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sw5)) {
            return false;
        }
        sw5 sw5Var = (sw5) fVar;
        return oy0.f.a(Long.valueOf(this.f410251d), Long.valueOf(sw5Var.f410251d)) && oy0.f.a(Integer.valueOf(this.f410252e), Integer.valueOf(sw5Var.f410252e)) && oy0.f.a(this.f410253f, sw5Var.f410253f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f410251d);
            aVar.e(2, this.f410252e);
            nh5 nh5Var = this.f410253f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f410253f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f410251d) + 0 + gl5.a.e(2, this.f410252e);
            nh5 nh5Var2 = this.f410253f;
            return nh5Var2 != null ? iH + gl5.a.i(3, nh5Var2.computeSize()) : iH;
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
        sw5 sw5Var = (sw5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sw5Var.f410251d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sw5Var.f410252e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            sw5Var.f410253f = nh5Var3;
        }
        return 0;
    }
}
