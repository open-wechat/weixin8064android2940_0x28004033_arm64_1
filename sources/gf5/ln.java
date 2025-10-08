package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ln extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242022d;

    /* renamed from: e, reason: collision with root package name */
    public nn f242023e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242024f = new boolean[3];

    static {
        new ln();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln parseFrom(byte[] bArr) {
        return (ln) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ln)) {
            return false;
        }
        ln lnVar = (ln) fVar;
        return oy0.f.a(Integer.valueOf(this.f242022d), Integer.valueOf(lnVar.f242022d)) && oy0.f.a(this.f242023e, lnVar.f242023e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ln();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242024f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242022d);
            }
            nn nnVar = this.f242023e;
            if (nnVar != null && zArr[2]) {
                aVar.i(2, nnVar.computeSize());
                this.f242023e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242022d) : 0;
            nn nnVar2 = this.f242023e;
            return (nnVar2 == null || !zArr[2]) ? iE : iE + gl5.a.i(2, nnVar2.computeSize());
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
            this.f242022d = aVar3.g(iIntValue);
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
            nn nnVar3 = new nn();
            if (bArr != null && bArr.length > 0) {
                nnVar3.parseFrom(bArr);
            }
            this.f242023e = nnVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
