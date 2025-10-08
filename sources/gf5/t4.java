package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class t4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244519d;

    /* renamed from: e, reason: collision with root package name */
    public x5 f244520e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244521f = new boolean[3];

    static {
        new t4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t4 parseFrom(byte[] bArr) {
        return (t4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t4)) {
            return false;
        }
        t4 t4Var = (t4) fVar;
        return oy0.f.a(this.f244519d, t4Var.f244519d) && oy0.f.a(this.f244520e, t4Var.f244520e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244521f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244519d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            x5 x5Var = this.f244520e;
            if (x5Var != null && zArr[2]) {
                aVar.i(2, x5Var.computeSize());
                this.f244520e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244519d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            x5 x5Var2 = this.f244520e;
            return (x5Var2 == null || !zArr[2]) ? iJ : iJ + gl5.a.i(2, x5Var2.computeSize());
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
            this.f244519d = aVar3.k(iIntValue);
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
            x5 x5Var3 = new x5();
            if (bArr != null && bArr.length > 0) {
                x5Var3.parseFrom(bArr);
            }
            this.f244520e = x5Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
