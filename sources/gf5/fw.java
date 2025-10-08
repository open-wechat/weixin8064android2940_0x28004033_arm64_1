package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public qr f240127d;

    /* renamed from: e, reason: collision with root package name */
    public qr f240128e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f240129f = new boolean[3];

    static {
        new fw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fw parseFrom(byte[] bArr) {
        return (fw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fw)) {
            return false;
        }
        fw fwVar = (fw) fVar;
        return oy0.f.a(this.f240127d, fwVar.f240127d) && oy0.f.a(this.f240128e, fwVar.f240128e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240129f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            qr qrVar = this.f240127d;
            if (qrVar != null && zArr[1]) {
                aVar.i(1, qrVar.computeSize());
                this.f240127d.writeFields(aVar);
            }
            qr qrVar2 = this.f240128e;
            if (qrVar2 != null && zArr[2]) {
                aVar.i(2, qrVar2.computeSize());
                this.f240128e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            qr qrVar3 = this.f240127d;
            if (qrVar3 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, qrVar3.computeSize());
            }
            qr qrVar4 = this.f240128e;
            return (qrVar4 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, qrVar4.computeSize());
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
                qr qrVar5 = new qr();
                if (bArr != null && bArr.length > 0) {
                    qrVar5.parseFrom(bArr);
                }
                this.f240127d = qrVar5;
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
            qr qrVar6 = new qr();
            if (bArr2 != null && bArr2.length > 0) {
                qrVar6.parseFrom(bArr2);
            }
            this.f240128e = qrVar6;
        }
        zArr[2] = true;
        return 0;
    }
}
