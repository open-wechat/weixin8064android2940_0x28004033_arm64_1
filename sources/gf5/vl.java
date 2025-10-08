package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public al f245563d;

    /* renamed from: e, reason: collision with root package name */
    public String f245564e;

    /* renamed from: f, reason: collision with root package name */
    public int f245565f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245566g = new boolean[4];

    static {
        new vl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vl parseFrom(byte[] bArr) {
        return (vl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vl)) {
            return false;
        }
        vl vlVar = (vl) fVar;
        return oy0.f.a(this.f245563d, vlVar.f245563d) && oy0.f.a(this.f245564e, vlVar.f245564e) && oy0.f.a(Integer.valueOf(this.f245565f), Integer.valueOf(vlVar.f245565f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245566g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            al alVar = this.f245563d;
            if (alVar != null && zArr[1]) {
                aVar.i(1, alVar.computeSize());
                this.f245563d.writeFields(aVar);
            }
            String str = this.f245564e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245565f);
            }
            return 0;
        }
        if (i16 == 1) {
            al alVar2 = this.f245563d;
            if (alVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, alVar2.computeSize());
            }
            String str2 = this.f245564e;
            if (str2 != null && zArr[2]) {
                iJ += gl5.a.j(2, str2);
            }
            return zArr[3] ? iJ + gl5.a.e(3, this.f245565f) : iJ;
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
            if (iIntValue == 2) {
                this.f245564e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f245565f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            al alVar3 = new al();
            if (bArr != null && bArr.length > 0) {
                alVar3.parseFrom(bArr);
            }
            this.f245563d = alVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
