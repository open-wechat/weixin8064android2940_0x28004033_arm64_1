package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vs0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ts0 f412780d;

    /* renamed from: e, reason: collision with root package name */
    public f61 f412781e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vs0)) {
            return false;
        }
        vs0 vs0Var = (vs0) fVar;
        return oy0.f.a(this.f412780d, vs0Var.f412780d) && oy0.f.a(this.f412781e, vs0Var.f412781e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ts0 ts0Var = this.f412780d;
            if (ts0Var != null) {
                aVar.i(1, ts0Var.computeSize());
                this.f412780d.writeFields(aVar);
            }
            f61 f61Var = this.f412781e;
            if (f61Var != null) {
                aVar.i(2, f61Var.computeSize());
                this.f412781e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ts0 ts0Var2 = this.f412780d;
            int i17 = ts0Var2 != null ? 0 + gl5.a.i(1, ts0Var2.computeSize()) : 0;
            f61 f61Var2 = this.f412781e;
            return f61Var2 != null ? i17 + gl5.a.i(2, f61Var2.computeSize()) : i17;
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
        vs0 vs0Var = (vs0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ts0 ts0Var3 = new ts0();
                if (bArr != null && bArr.length > 0) {
                    ts0Var3.parseFrom(bArr);
                }
                vs0Var.f412780d = ts0Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            f61 f61Var3 = new f61();
            if (bArr2 != null && bArr2.length > 0) {
                f61Var3.parseFrom(bArr2);
            }
            vs0Var.f412781e = f61Var3;
        }
        return 0;
    }
}
