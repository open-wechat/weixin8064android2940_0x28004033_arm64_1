package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class my extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f242549e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f242548d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242550f = new boolean[3];

    static {
        new my();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public my parseFrom(byte[] bArr) {
        return (my) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof my)) {
            return false;
        }
        my myVar = (my) fVar;
        return oy0.f.a(this.f242548d, myVar.f242548d) && oy0.f.a(Integer.valueOf(this.f242549e), Integer.valueOf(myVar.f242549e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new my();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242550f;
        LinkedList linkedList = this.f242548d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f242549e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            return zArr[2] ? iG + gl5.a.e(2, this.f242549e) : iG;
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
            this.f242549e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ly lyVar = new ly();
            if (bArr != null && bArr.length > 0) {
                lyVar.parseFrom(bArr);
            }
            linkedList.add(lyVar);
        }
        zArr[1] = true;
        return 0;
    }
}
