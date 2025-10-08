package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e26 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f397864d;

    /* renamed from: e, reason: collision with root package name */
    public int f397865e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f397866f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e26)) {
            return false;
        }
        e26 e26Var = (e26) fVar;
        return oy0.f.a(Long.valueOf(this.f397864d), Long.valueOf(e26Var.f397864d)) && oy0.f.a(Integer.valueOf(this.f397865e), Integer.valueOf(e26Var.f397865e)) && oy0.f.a(this.f397866f, e26Var.f397866f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f397864d);
            aVar.e(2, this.f397865e);
            nh5 nh5Var = this.f397866f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f397866f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f397864d) + 0 + gl5.a.e(2, this.f397865e);
            nh5 nh5Var2 = this.f397866f;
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
        e26 e26Var = (e26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e26Var.f397864d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e26Var.f397865e = aVar3.g(iIntValue);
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
            e26Var.f397866f = nh5Var3;
        }
        return 0;
    }
}
