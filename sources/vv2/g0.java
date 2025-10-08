package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public f6 f386402d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f386403e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386404f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(this.f386402d, g0Var.f386402d) && oy0.f.a(Boolean.valueOf(this.f386403e), Boolean.valueOf(g0Var.f386403e)) && oy0.f.a(Boolean.valueOf(this.f386404f), Boolean.valueOf(g0Var.f386404f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f6 f6Var = this.f386402d;
            if (f6Var != null) {
                aVar.i(1, f6Var.computeSize());
                this.f386402d.writeFields(aVar);
            }
            aVar.a(2, this.f386403e);
            aVar.a(4, this.f386404f);
            return 0;
        }
        if (i16 == 1) {
            f6 f6Var2 = this.f386402d;
            return (f6Var2 != null ? 0 + gl5.a.i(1, f6Var2.computeSize()) : 0) + gl5.a.a(2, this.f386403e) + gl5.a.a(4, this.f386404f);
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
        g0 g0Var = (g0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                g0Var.f386403e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            g0Var.f386404f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            f6 f6Var3 = new f6();
            if (bArr != null && bArr.length > 0) {
                f6Var3.parseFrom(bArr);
            }
            g0Var.f386402d = f6Var3;
        }
        return 0;
    }
}
