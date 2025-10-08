package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f400802d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f400803e;

    /* renamed from: f, reason: collision with root package name */
    public String f400804f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hi)) {
            return false;
        }
        hi hiVar = (hi) fVar;
        return oy0.f.a(this.f400802d, hiVar.f400802d) && oy0.f.a(Integer.valueOf(this.f400803e), Integer.valueOf(hiVar.f400803e)) && oy0.f.a(this.f400804f, hiVar.f400804f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400802d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f400803e);
            String str = this.f400804f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f400803e);
            String str2 = this.f400804f;
            return str2 != null ? iG + gl5.a.j(3, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        hi hiVar = (hi) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                hiVar.f400803e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            hiVar.f400804f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            gi giVar = new gi();
            if (bArr2 != null && bArr2.length > 0) {
                giVar.parseFrom(bArr2);
            }
            hiVar.f400802d.add(giVar);
        }
        return 0;
    }
}
