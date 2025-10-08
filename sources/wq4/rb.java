package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class rb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sb f408930d;

    /* renamed from: e, reason: collision with root package name */
    public pb f408931e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) fVar;
        return oy0.f.a(this.f408930d, rbVar.f408930d) && oy0.f.a(this.f408931e, rbVar.f408931e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sb sbVar = this.f408930d;
            if (sbVar != null) {
                aVar.i(1, sbVar.computeSize());
                this.f408930d.writeFields(aVar);
            }
            pb pbVar = this.f408931e;
            if (pbVar != null) {
                aVar.i(2, pbVar.computeSize());
                this.f408931e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            sb sbVar2 = this.f408930d;
            int i17 = sbVar2 != null ? 0 + gl5.a.i(1, sbVar2.computeSize()) : 0;
            pb pbVar2 = this.f408931e;
            return pbVar2 != null ? i17 + gl5.a.i(2, pbVar2.computeSize()) : i17;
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
        rb rbVar = (rb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                sb sbVar3 = new sb();
                if (bArr != null && bArr.length > 0) {
                    sbVar3.parseFrom(bArr);
                }
                rbVar.f408930d = sbVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            pb pbVar3 = new pb();
            if (bArr2 != null && bArr2.length > 0) {
                pbVar3.parseFrom(bArr2);
            }
            rbVar.f408931e = pbVar3;
        }
        return 0;
    }
}
