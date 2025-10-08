package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public x5 f242924d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f242925e = new boolean[2];

    static {
        new o6();
    }

    public x5 b() {
        return this.f242925e[1] ? this.f242924d : new x5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public o6 parseFrom(byte[] bArr) {
        return (o6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof o6) && oy0.f.a(this.f242924d, ((o6) fVar).f242924d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242925e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            x5 x5Var = this.f242924d;
            if (x5Var != null && zArr[1]) {
                aVar.i(1, x5Var.computeSize());
                this.f242924d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            x5 x5Var2 = this.f242924d;
            if (x5Var2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, x5Var2.computeSize());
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
            x5 x5Var3 = new x5();
            if (bArr != null && bArr.length > 0) {
                x5Var3.parseFrom(bArr);
            }
            this.f242924d = x5Var3;
        }
        zArr[1] = true;
        return 0;
    }
}
