package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class nc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public oc0 f242760d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f242761e;

    /* renamed from: f */
    public final boolean[] f242762f = new boolean[3];

    static {
        new nc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nc0)) {
            return false;
        }
        nc0 nc0Var = (nc0) fVar;
        return oy0.f.a(this.f242760d, nc0Var.f242760d) && oy0.f.a(this.f242761e, nc0Var.f242761e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242762f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oc0 oc0Var = this.f242760d;
            if (oc0Var != null && zArr[1]) {
                aVar.i(1, oc0Var.computeSize());
                this.f242760d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f242761e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            oc0 oc0Var2 = this.f242760d;
            if (oc0Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, oc0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242761e;
            return (gVar2 == null || !zArr[2]) ? i17 : i17 + gl5.a.b(2, gVar2);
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
            this.f242761e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            oc0 oc0Var3 = new oc0();
            if (bArr != null && bArr.length > 0) {
                oc0Var3.parseFrom(bArr);
            }
            this.f242760d = oc0Var3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (nc0) super.parseFrom(bArr);
    }
}
