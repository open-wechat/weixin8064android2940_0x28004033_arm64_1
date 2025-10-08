package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ag3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public vd6 f394759d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394760e;

    static {
        new ag3();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ag3)) {
            return false;
        }
        ag3 ag3Var = (ag3) fVar;
        return oy0.f.a(this.f394759d, ag3Var.f394759d) && oy0.f.a(this.f394760e, ag3Var.f394760e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ag3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            vd6 vd6Var = this.f394759d;
            if (vd6Var != null) {
                aVar.i(1, vd6Var.computeSize());
                this.f394759d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f394760e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            vd6 vd6Var2 = this.f394759d;
            int i17 = vd6Var2 != null ? 0 + gl5.a.i(1, vd6Var2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f394760e;
            return gVar2 != null ? i17 + gl5.a.b(2, gVar2) : i17;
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
            this.f394760e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            vd6 vd6Var3 = new vd6();
            if (bArr != null && bArr.length > 0) {
                vd6Var3.parseFrom(bArr);
            }
            this.f394759d = vd6Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ag3) super.parseFrom(bArr);
    }
}
