package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mu extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242529d;

    /* renamed from: e, reason: collision with root package name */
    public long f242530e;

    /* renamed from: f, reason: collision with root package name */
    public m4 f242531f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242532g = new boolean[4];

    static {
        new mu();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mu parseFrom(byte[] bArr) {
        return (mu) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mu)) {
            return false;
        }
        mu muVar = (mu) fVar;
        return oy0.f.a(Integer.valueOf(this.f242529d), Integer.valueOf(muVar.f242529d)) && oy0.f.a(Long.valueOf(this.f242530e), Long.valueOf(muVar.f242530e)) && oy0.f.a(this.f242531f, muVar.f242531f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242532g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242529d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f242530e);
            }
            m4 m4Var = this.f242531f;
            if (m4Var != null && zArr[3]) {
                aVar.i(3, m4Var.computeSize());
                this.f242531f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242529d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f242530e);
            }
            m4 m4Var2 = this.f242531f;
            return (m4Var2 == null || !zArr[3]) ? iE : iE + gl5.a.i(3, m4Var2.computeSize());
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
            this.f242529d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242530e = aVar3.i(iIntValue);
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
            m4 m4Var3 = new m4();
            if (bArr != null && bArr.length > 0) {
                m4Var3.parseFrom(bArr);
            }
            this.f242531f = m4Var3;
        }
        zArr[3] = true;
        return 0;
    }
}
