package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class gf4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q96 f399857d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f399858e;

    /* renamed from: f, reason: collision with root package name */
    public long f399859f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gf4)) {
            return false;
        }
        gf4 gf4Var = (gf4) fVar;
        return oy0.f.a(this.f399857d, gf4Var.f399857d) && oy0.f.a(Boolean.valueOf(this.f399858e), Boolean.valueOf(gf4Var.f399858e)) && oy0.f.a(Long.valueOf(this.f399859f), Long.valueOf(gf4Var.f399859f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q96 q96Var = this.f399857d;
            if (q96Var != null) {
                aVar.i(1, q96Var.computeSize());
                this.f399857d.writeFields(aVar);
            }
            aVar.a(2, this.f399858e);
            aVar.h(3, this.f399859f);
            return 0;
        }
        if (i16 == 1) {
            q96 q96Var2 = this.f399857d;
            return (q96Var2 != null ? 0 + gl5.a.i(1, q96Var2.computeSize()) : 0) + gl5.a.a(2, this.f399858e) + gl5.a.h(3, this.f399859f);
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
        gf4 gf4Var = (gf4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                gf4Var.f399858e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            gf4Var.f399859f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            q96 q96Var3 = new q96();
            if (bArr != null && bArr.length > 0) {
                q96Var3.parseFrom(bArr);
            }
            gf4Var.f399857d = q96Var3;
        }
        return 0;
    }
}
