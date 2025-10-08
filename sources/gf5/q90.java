package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243633d;

    /* renamed from: e, reason: collision with root package name */
    public k90 f243634e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243635f = new boolean[3];

    static {
        new q90();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q90)) {
            return false;
        }
        q90 q90Var = (q90) fVar;
        return oy0.f.a(this.f243633d, q90Var.f243633d) && oy0.f.a(this.f243634e, q90Var.f243634e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243635f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243633d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            k90 k90Var = this.f243634e;
            if (k90Var != null && zArr[2]) {
                aVar.i(2, k90Var.computeSize());
                this.f243634e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243633d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            k90 k90Var2 = this.f243634e;
            return (k90Var2 == null || !zArr[2]) ? iJ : iJ + gl5.a.i(2, k90Var2.computeSize());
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
        if (iIntValue == 1) {
            this.f243633d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            k90 k90Var3 = new k90();
            if (bArr != null && bArr.length > 0) {
                k90Var3.parseFrom(bArr);
            }
            this.f243634e = k90Var3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (q90) super.parseFrom(bArr);
    }
}
