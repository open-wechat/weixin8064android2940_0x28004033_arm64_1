package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class se extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f244251e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f244250d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244252f = new boolean[3];

    static {
        new se();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public se parseFrom(byte[] bArr) {
        return (se) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof se)) {
            return false;
        }
        se seVar = (se) fVar;
        return oy0.f.a(this.f244250d, seVar.f244250d) && oy0.f.a(Integer.valueOf(this.f244251e), Integer.valueOf(seVar.f244251e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new se();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244252f;
        LinkedList linkedList = this.f244250d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f244251e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            return zArr[2] ? iG + gl5.a.e(2, this.f244251e) : iG;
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
            if (iIntValue != 2) {
                return -1;
            }
            this.f244251e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            te teVar = new te();
            if (bArr != null && bArr.length > 0) {
                teVar.parseFrom(bArr);
            }
            linkedList.add(teVar);
        }
        zArr[1] = true;
        return 0;
    }
}
