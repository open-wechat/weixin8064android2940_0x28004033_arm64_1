package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class lh extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public long f241986e;

    /* renamed from: f, reason: collision with root package name */
    public int f241987f;

    /* renamed from: g, reason: collision with root package name */
    public long f241988g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f241985d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241989h = new boolean[5];

    static {
        new lh();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lh parseFrom(byte[] bArr) {
        return (lh) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lh)) {
            return false;
        }
        lh lhVar = (lh) fVar;
        return oy0.f.a(this.f241985d, lhVar.f241985d) && oy0.f.a(Long.valueOf(this.f241986e), Long.valueOf(lhVar.f241986e)) && oy0.f.a(Integer.valueOf(this.f241987f), Integer.valueOf(lhVar.f241987f)) && oy0.f.a(Long.valueOf(this.f241988g), Long.valueOf(lhVar.f241988g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lh();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241985d;
        boolean[] zArr = this.f241989h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.h(2, this.f241986e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241987f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f241988g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            if (zArr[2]) {
                iG += gl5.a.h(2, this.f241986e);
            }
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f241987f);
            }
            return zArr[4] ? iG + gl5.a.h(4, this.f241988g) : iG;
        }
        if (i16 == 2) {
            linkedList.clear();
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
                this.f241986e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f241987f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f241988g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kh khVar = new kh();
            if (bArr != null && bArr.length > 0) {
                khVar.parseFrom(bArr);
            }
            linkedList.add(khVar);
        }
        zArr[1] = true;
        return 0;
    }
}
