package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class lr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public fr f242033d;

    /* renamed from: e, reason: collision with root package name */
    public fr f242034e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242035f = new boolean[3];

    static {
        new lr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lr parseFrom(byte[] bArr) {
        return (lr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lr)) {
            return false;
        }
        lr lrVar = (lr) fVar;
        return oy0.f.a(this.f242033d, lrVar.f242033d) && oy0.f.a(this.f242034e, lrVar.f242034e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242035f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fr frVar = this.f242033d;
            if (frVar != null && zArr[1]) {
                aVar.i(1, frVar.computeSize());
                this.f242033d.writeFields(aVar);
            }
            fr frVar2 = this.f242034e;
            if (frVar2 != null && zArr[2]) {
                aVar.i(2, frVar2.computeSize());
                this.f242034e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            fr frVar3 = this.f242033d;
            if (frVar3 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, frVar3.computeSize());
            }
            fr frVar4 = this.f242034e;
            return (frVar4 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, frVar4.computeSize());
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
                fr frVar5 = new fr();
                if (bArr != null && bArr.length > 0) {
                    frVar5.parseFrom(bArr);
                }
                this.f242033d = frVar5;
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
            fr frVar6 = new fr();
            if (bArr2 != null && bArr2.length > 0) {
                frVar6.parseFrom(bArr2);
            }
            this.f242034e = frVar6;
        }
        zArr[2] = true;
        return 0;
    }
}
