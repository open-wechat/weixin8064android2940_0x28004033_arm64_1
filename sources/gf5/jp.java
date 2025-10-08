package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sl f241395d;

    /* renamed from: e, reason: collision with root package name */
    public int f241396e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241397f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241398g = new boolean[4];

    static {
        new jp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jp parseFrom(byte[] bArr) {
        return (jp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jp)) {
            return false;
        }
        jp jpVar = (jp) fVar;
        return oy0.f.a(this.f241395d, jpVar.f241395d) && oy0.f.a(Integer.valueOf(this.f241396e), Integer.valueOf(jpVar.f241396e)) && oy0.f.a(this.f241397f, jpVar.f241397f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241398g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sl slVar = this.f241395d;
            if (slVar != null && zArr[1]) {
                aVar.i(1, slVar.computeSize());
                this.f241395d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241396e);
            }
            com.tencent.mm.protobuf.g gVar = this.f241397f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            sl slVar2 = this.f241395d;
            if (slVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, slVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241396e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241397f;
            return (gVar2 == null || !zArr[3]) ? iE : iE + gl5.a.b(3, gVar2);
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
                this.f241396e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f241397f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            sl slVar3 = new sl();
            if (bArr != null && bArr.length > 0) {
                slVar3.parseFrom(bArr);
            }
            this.f241395d = slVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
