package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ub0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public tb0 f244976d;

    /* renamed from: e */
    public long f244977e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f244978f;

    /* renamed from: g */
    public ky f244979g;

    /* renamed from: h */
    public int f244980h;

    /* renamed from: i */
    public final boolean[] f244981i = new boolean[6];

    static {
        new ub0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ub0)) {
            return false;
        }
        ub0 ub0Var = (ub0) fVar;
        return oy0.f.a(this.f244976d, ub0Var.f244976d) && oy0.f.a(Long.valueOf(this.f244977e), Long.valueOf(ub0Var.f244977e)) && oy0.f.a(this.f244978f, ub0Var.f244978f) && oy0.f.a(this.f244979g, ub0Var.f244979g) && oy0.f.a(Integer.valueOf(this.f244980h), Integer.valueOf(ub0Var.f244980h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ub0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f244981i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            tb0 tb0Var = this.f244976d;
            if (tb0Var != null && zArr[1]) {
                aVar.i(1, tb0Var.computeSize());
                this.f244976d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244977e);
            }
            com.tencent.mm.protobuf.g gVar = this.f244978f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            ky kyVar = this.f244979g;
            if (kyVar != null && zArr[4]) {
                aVar.i(4, kyVar.computeSize());
                this.f244979g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244980h);
            }
            return 0;
        }
        if (i16 == 1) {
            tb0 tb0Var2 = this.f244976d;
            if (tb0Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, tb0Var2.computeSize());
            }
            if (zArr[2]) {
                i17 += gl5.a.h(2, this.f244977e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244978f;
            if (gVar2 != null && zArr[3]) {
                i17 += gl5.a.b(3, gVar2);
            }
            ky kyVar2 = this.f244979g;
            if (kyVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, kyVar2.computeSize());
            }
            return zArr[5] ? i17 + gl5.a.e(5, this.f244980h) : i17;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                tb0 tb0Var3 = new tb0();
                if (bArr != null && bArr.length > 0) {
                    tb0Var3.parseFrom(bArr);
                }
                this.f244976d = tb0Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244977e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244978f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f244980h = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ky kyVar3 = new ky();
            if (bArr2 != null && bArr2.length > 0) {
                kyVar3.parseFrom(bArr2);
            }
            this.f244979g = kyVar3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ub0) super.parseFrom(bArr);
    }
}
