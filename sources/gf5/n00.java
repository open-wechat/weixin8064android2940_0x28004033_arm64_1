package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f242571d;

    /* renamed from: e */
    public int f242572e;

    /* renamed from: f */
    public m00 f242573f;

    /* renamed from: g */
    public final boolean[] f242574g = new boolean[4];

    static {
        new n00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public n00 parseFrom(byte[] bArr) {
        return (n00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n00)) {
            return false;
        }
        n00 n00Var = (n00) fVar;
        return oy0.f.a(this.f242571d, n00Var.f242571d) && oy0.f.a(Integer.valueOf(this.f242572e), Integer.valueOf(n00Var.f242572e)) && oy0.f.a(this.f242573f, n00Var.f242573f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242574g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f242571d;
            if (gVar != null && zArr[1]) {
                aVar.b(1, gVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242572e);
            }
            m00 m00Var = this.f242573f;
            if (m00Var != null && zArr[3]) {
                aVar.i(3, m00Var.computeSize());
                this.f242573f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f242571d;
            if (gVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.b(1, gVar2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242572e);
            }
            m00 m00Var2 = this.f242573f;
            return (m00Var2 == null || !zArr[3]) ? iE : iE + gl5.a.i(3, m00Var2.computeSize());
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
            this.f242571d = aVar3.d(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242572e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            m00 m00Var3 = new m00();
            if (bArr != null && bArr.length > 0) {
                m00Var3.parseFrom(bArr);
            }
            this.f242573f = m00Var3;
        }
        zArr[3] = true;
        return 0;
    }
}
