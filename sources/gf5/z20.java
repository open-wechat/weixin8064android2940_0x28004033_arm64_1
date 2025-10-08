package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class z20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public e30 f246539d;

    /* renamed from: e */
    public final boolean[] f246540e = new boolean[2];

    static {
        new z20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public z20 parseFrom(byte[] bArr) {
        return (z20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof z20) && oy0.f.a(this.f246539d, ((z20) fVar).f246539d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246540e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            e30 e30Var = this.f246539d;
            if (e30Var != null && zArr[1]) {
                aVar.i(1, e30Var.computeSize());
                this.f246539d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            e30 e30Var2 = this.f246539d;
            if (e30Var2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, e30Var2.computeSize());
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
            e30 e30Var3 = new e30();
            if (bArr != null && bArr.length > 0) {
                e30Var3.parseFrom(bArr);
            }
            this.f246539d = e30Var3;
        }
        zArr[1] = true;
        return 0;
    }
}
