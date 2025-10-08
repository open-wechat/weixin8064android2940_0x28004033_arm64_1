package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bj f239010d;

    /* renamed from: e, reason: collision with root package name */
    public ej f239011e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239012f = new boolean[3];

    static {
        new cj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cj parseFrom(byte[] bArr) {
        return (cj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cj)) {
            return false;
        }
        cj cjVar = (cj) fVar;
        return oy0.f.a(this.f239010d, cjVar.f239010d) && oy0.f.a(this.f239011e, cjVar.f239011e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239012f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bj bjVar = this.f239010d;
            if (bjVar != null && zArr[1]) {
                aVar.i(1, bjVar.computeSize());
                this.f239010d.writeFields(aVar);
            }
            ej ejVar = this.f239011e;
            if (ejVar != null && zArr[2]) {
                aVar.i(2, ejVar.computeSize());
                this.f239011e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bj bjVar2 = this.f239010d;
            if (bjVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, bjVar2.computeSize());
            }
            ej ejVar2 = this.f239011e;
            return (ejVar2 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, ejVar2.computeSize());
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
                bj bjVar3 = new bj();
                if (bArr != null && bArr.length > 0) {
                    bjVar3.parseFrom(bArr);
                }
                this.f239010d = bjVar3;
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
            ej ejVar3 = new ej();
            if (bArr2 != null && bArr2.length > 0) {
                ejVar3.parseFrom(bArr2);
            }
            this.f239011e = ejVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
