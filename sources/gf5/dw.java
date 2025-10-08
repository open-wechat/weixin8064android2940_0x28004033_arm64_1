package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class dw extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public static final dw f239420g = new dw();

    /* renamed from: d */
    public v70 f239421d;

    /* renamed from: e */
    public int f239422e;

    /* renamed from: f */
    public final boolean[] f239423f = new boolean[3];

    public v70 b() {
        return this.f239423f[1] ? this.f239421d : new v70();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dw)) {
            return false;
        }
        dw dwVar = (dw) fVar;
        return oy0.f.a(this.f239421d, dwVar.f239421d) && oy0.f.a(Integer.valueOf(this.f239422e), Integer.valueOf(dwVar.f239422e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239423f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            v70 v70Var = this.f239421d;
            if (v70Var != null && zArr[1]) {
                aVar.i(1, v70Var.computeSize());
                this.f239421d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239422e);
            }
            return 0;
        }
        if (i16 == 1) {
            v70 v70Var2 = this.f239421d;
            if (v70Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, v70Var2.computeSize());
            }
            return zArr[2] ? i17 + gl5.a.e(2, this.f239422e) : i17;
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
            this.f239422e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            v70 v70Var3 = new v70();
            if (bArr != null && bArr.length > 0) {
                v70Var3.parseFrom(bArr);
            }
            this.f239421d = v70Var3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (dw) super.parseFrom(bArr);
    }
}
