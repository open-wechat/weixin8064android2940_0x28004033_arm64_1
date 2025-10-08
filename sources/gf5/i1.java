package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public j1 f240843d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f240844e = new boolean[2];

    static {
        new i1();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof i1) && oy0.f.a(this.f240843d, ((i1) fVar).f240843d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240844e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            j1 j1Var = this.f240843d;
            if (j1Var != null && zArr[1]) {
                aVar.i(1, j1Var.computeSize());
                this.f240843d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            j1 j1Var2 = this.f240843d;
            if (j1Var2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, j1Var2.computeSize());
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
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            j1 j1Var3 = new j1();
            if (bArr != null && bArr.length > 0) {
                j1Var3.parseFrom(bArr);
            }
            this.f240843d = j1Var3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i1) super.parseFrom(bArr);
    }
}
