package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public u20 f243666d;

    /* renamed from: e */
    public long f243667e;

    /* renamed from: f */
    public final boolean[] f243668f = new boolean[3];

    static {
        new qc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qc0)) {
            return false;
        }
        qc0 qc0Var = (qc0) fVar;
        return oy0.f.a(this.f243666d, qc0Var.f243666d) && oy0.f.a(Long.valueOf(this.f243667e), Long.valueOf(qc0Var.f243667e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243668f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u20 u20Var = this.f243666d;
            if (u20Var != null && zArr[1]) {
                aVar.i(1, u20Var.computeSize());
                this.f243666d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f243667e);
            }
            return 0;
        }
        if (i16 == 1) {
            u20 u20Var2 = this.f243666d;
            if (u20Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, u20Var2.computeSize());
            }
            return zArr[2] ? i17 + gl5.a.h(2, this.f243667e) : i17;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            this.f243667e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            u20 u20Var3 = new u20();
            if (bArr != null && bArr.length > 0) {
                u20Var3.parseFrom(bArr);
            }
            this.f243666d = u20Var3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (qc0) super.parseFrom(bArr);
    }
}
