package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class np extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f242808e;

    /* renamed from: f, reason: collision with root package name */
    public int f242809f;

    /* renamed from: g, reason: collision with root package name */
    public int f242810g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f242807d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f242811h = new boolean[5];

    static {
        new np();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public np parseFrom(byte[] bArr) {
        return (np) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof np)) {
            return false;
        }
        np npVar = (np) fVar;
        return oy0.f.a(this.f242807d, npVar.f242807d) && oy0.f.a(Integer.valueOf(this.f242808e), Integer.valueOf(npVar.f242808e)) && oy0.f.a(Integer.valueOf(this.f242809f), Integer.valueOf(npVar.f242809f)) && oy0.f.a(Integer.valueOf(this.f242810g), Integer.valueOf(npVar.f242810g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new np();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242807d;
        boolean[] zArr = this.f242811h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f242808e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242809f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242810g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            if (zArr[2]) {
                iG += gl5.a.e(2, this.f242808e);
            }
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f242809f);
            }
            return zArr[4] ? iG + gl5.a.e(4, this.f242810g) : iG;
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
                this.f242808e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f242809f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f242810g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            mp mpVar = new mp();
            if (bArr != null && bArr.length > 0) {
                mpVar.parseFrom(bArr);
            }
            linkedList.add(mpVar);
        }
        zArr[1] = true;
        return 0;
    }
}
