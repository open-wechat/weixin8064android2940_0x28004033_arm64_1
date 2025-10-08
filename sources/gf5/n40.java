package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class n40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public m4 f242644d;

    /* renamed from: e, reason: collision with root package name */
    public m40 f242645e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242646f = new boolean[3];

    static {
        new n40();
    }

    public m4 b() {
        return this.f242646f[1] ? this.f242644d : new m4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public n40 parseFrom(byte[] bArr) {
        return (n40) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n40)) {
            return false;
        }
        n40 n40Var = (n40) fVar;
        return oy0.f.a(this.f242644d, n40Var.f242644d) && oy0.f.a(this.f242645e, n40Var.f242645e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242646f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            m4 m4Var = this.f242644d;
            if (m4Var != null && zArr[1]) {
                aVar.i(1, m4Var.computeSize());
                this.f242644d.writeFields(aVar);
            }
            m40 m40Var = this.f242645e;
            if (m40Var != null && zArr[2]) {
                aVar.i(2, m40Var.computeSize());
                this.f242645e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            m4 m4Var2 = this.f242644d;
            if (m4Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, m4Var2.computeSize());
            }
            m40 m40Var2 = this.f242645e;
            return (m40Var2 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, m40Var2.computeSize());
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
                m4 m4Var3 = new m4();
                if (bArr != null && bArr.length > 0) {
                    m4Var3.parseFrom(bArr);
                }
                this.f242644d = m4Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            m40 m40Var3 = new m40();
            if (bArr2 != null && bArr2.length > 0) {
                m40Var3.parseFrom(bArr2);
            }
            this.f242645e = m40Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
