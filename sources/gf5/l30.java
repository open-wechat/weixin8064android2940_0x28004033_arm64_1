package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public sl f241850d;

    /* renamed from: e */
    public x30 f241851e;

    /* renamed from: f */
    public int f241852f;

    /* renamed from: g */
    public final boolean[] f241853g = new boolean[4];

    static {
        new l30();
    }

    public sl b() {
        return this.f241853g[1] ? this.f241850d : new sl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public l30 parseFrom(byte[] bArr) {
        return (l30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l30)) {
            return false;
        }
        l30 l30Var = (l30) fVar;
        return oy0.f.a(this.f241850d, l30Var.f241850d) && oy0.f.a(this.f241851e, l30Var.f241851e) && oy0.f.a(Integer.valueOf(this.f241852f), Integer.valueOf(l30Var.f241852f));
    }

    public l30 d(sl slVar) {
        this.f241850d = slVar;
        this.f241853g[1] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241853g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sl slVar = this.f241850d;
            if (slVar != null && zArr[1]) {
                aVar.i(1, slVar.computeSize());
                this.f241850d.writeFields(aVar);
            }
            x30 x30Var = this.f241851e;
            if (x30Var != null && zArr[2]) {
                aVar.i(2, x30Var.computeSize());
                this.f241851e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241852f);
            }
            return 0;
        }
        if (i16 == 1) {
            sl slVar2 = this.f241850d;
            if (slVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, slVar2.computeSize());
            }
            x30 x30Var2 = this.f241851e;
            if (x30Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, x30Var2.computeSize());
            }
            return zArr[3] ? i17 + gl5.a.e(3, this.f241852f) : i17;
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
                sl slVar3 = new sl();
                if (bArr != null && bArr.length > 0) {
                    slVar3.parseFrom(bArr);
                }
                this.f241850d = slVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f241852f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            x30 x30Var3 = new x30();
            if (bArr2 != null && bArr2.length > 0) {
                x30Var3.parseFrom(bArr2);
            }
            this.f241851e = x30Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
