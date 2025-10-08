package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public static final o f242859g = new o();

    /* renamed from: d */
    public po f242860d;

    /* renamed from: e */
    public long f242861e;

    /* renamed from: f */
    public final boolean[] f242862f = new boolean[3];

    public po b() {
        return this.f242862f[1] ? this.f242860d : new po();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(this.f242860d, oVar.f242860d) && oy0.f.a(Long.valueOf(this.f242861e), Long.valueOf(oVar.f242861e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242862f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            po poVar = this.f242860d;
            if (poVar != null && zArr[1]) {
                aVar.i(1, poVar.computeSize());
                this.f242860d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f242861e);
            }
            return 0;
        }
        if (i16 == 1) {
            po poVar2 = this.f242860d;
            if (poVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, poVar2.computeSize());
            }
            return zArr[2] ? i17 + gl5.a.h(2, this.f242861e) : i17;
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
            this.f242861e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            po poVar3 = new po();
            if (bArr != null && bArr.length > 0) {
                poVar3.parseFrom(bArr);
            }
            this.f242860d = poVar3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (o) super.parseFrom(bArr);
    }
}
