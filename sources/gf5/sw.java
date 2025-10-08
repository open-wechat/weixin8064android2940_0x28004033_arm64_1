package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public jx f244410d;

    /* renamed from: e, reason: collision with root package name */
    public oy f244411e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244412f = new boolean[3];

    static {
        new sw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sw parseFrom(byte[] bArr) {
        return (sw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sw)) {
            return false;
        }
        sw swVar = (sw) fVar;
        return oy0.f.a(this.f244410d, swVar.f244410d) && oy0.f.a(this.f244411e, swVar.f244411e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244412f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jx jxVar = this.f244410d;
            if (jxVar != null && zArr[1]) {
                aVar.i(1, jxVar.computeSize());
                this.f244410d.writeFields(aVar);
            }
            oy oyVar = this.f244411e;
            if (oyVar != null && zArr[2]) {
                aVar.i(2, oyVar.computeSize());
                this.f244411e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jx jxVar2 = this.f244410d;
            if (jxVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jxVar2.computeSize());
            }
            oy oyVar2 = this.f244411e;
            return (oyVar2 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, oyVar2.computeSize());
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
                jx jxVar3 = new jx();
                if (bArr != null && bArr.length > 0) {
                    jxVar3.parseFrom(bArr);
                }
                this.f244410d = jxVar3;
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
            oy oyVar3 = new oy();
            if (bArr2 != null && bArr2.length > 0) {
                oyVar3.parseFrom(bArr2);
            }
            this.f244411e = oyVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
