package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xl3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f414453d;

    /* renamed from: e, reason: collision with root package name */
    public int f414454e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f414455f;

    /* renamed from: g, reason: collision with root package name */
    public int f414456g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xl3)) {
            return false;
        }
        xl3 xl3Var = (xl3) fVar;
        return oy0.f.a(Long.valueOf(this.f414453d), Long.valueOf(xl3Var.f414453d)) && oy0.f.a(Integer.valueOf(this.f414454e), Integer.valueOf(xl3Var.f414454e)) && oy0.f.a(this.f414455f, xl3Var.f414455f) && oy0.f.a(Integer.valueOf(this.f414456g), Integer.valueOf(xl3Var.f414456g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f414453d);
            aVar.e(2, this.f414454e);
            nh5 nh5Var = this.f414455f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f414455f.writeFields(aVar);
            }
            aVar.e(4, this.f414456g);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f414453d) + 0 + gl5.a.e(2, this.f414454e);
            nh5 nh5Var2 = this.f414455f;
            if (nh5Var2 != null) {
                iH += gl5.a.i(3, nh5Var2.computeSize());
            }
            return iH + gl5.a.e(4, this.f414456g);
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
        xl3 xl3Var = (xl3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xl3Var.f414453d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xl3Var.f414454e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            xl3Var.f414456g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            xl3Var.f414455f = nh5Var3;
        }
        return 0;
    }
}
