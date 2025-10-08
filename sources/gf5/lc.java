package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class lc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public qd f241957d;

    /* renamed from: e, reason: collision with root package name */
    public qd f241958e;

    /* renamed from: f, reason: collision with root package name */
    public int f241959f;

    /* renamed from: g, reason: collision with root package name */
    public int f241960g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241961h = new boolean[5];

    static {
        new lc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lc parseFrom(byte[] bArr) {
        return (lc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lc)) {
            return false;
        }
        lc lcVar = (lc) fVar;
        return oy0.f.a(this.f241957d, lcVar.f241957d) && oy0.f.a(this.f241958e, lcVar.f241958e) && oy0.f.a(Integer.valueOf(this.f241959f), Integer.valueOf(lcVar.f241959f)) && oy0.f.a(Integer.valueOf(this.f241960g), Integer.valueOf(lcVar.f241960g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241961h;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            qd qdVar = this.f241957d;
            if (qdVar != null && zArr[1]) {
                aVar.i(1, qdVar.computeSize());
                this.f241957d.writeFields(aVar);
            }
            qd qdVar2 = this.f241958e;
            if (qdVar2 != null && zArr[2]) {
                aVar.i(2, qdVar2.computeSize());
                this.f241958e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241959f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241960g);
            }
            return 0;
        }
        if (i16 == 1) {
            qd qdVar3 = this.f241957d;
            if (qdVar3 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, qdVar3.computeSize());
            }
            qd qdVar4 = this.f241958e;
            if (qdVar4 != null && zArr[2]) {
                iE += gl5.a.i(2, qdVar4.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241959f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f241960g) : iE;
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
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                qd qdVar5 = new qd();
                if (bArr != null && bArr.length > 0) {
                    qdVar5.parseFrom(bArr);
                }
                this.f241957d = qdVar5;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f241959f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f241960g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            qd qdVar6 = new qd();
            if (bArr2 != null && bArr2.length > 0) {
                qdVar6.parseFrom(bArr2);
            }
            this.f241958e = qdVar6;
        }
        zArr[2] = true;
        return 0;
    }
}
