package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243429d;

    /* renamed from: f, reason: collision with root package name */
    public oq f243431f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243430e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243432g = new boolean[4];

    static {
        new pq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pq parseFrom(byte[] bArr) {
        return (pq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pq)) {
            return false;
        }
        pq pqVar = (pq) fVar;
        return oy0.f.a(this.f243429d, pqVar.f243429d) && oy0.f.a(this.f243430e, pqVar.f243430e) && oy0.f.a(this.f243431f, pqVar.f243431f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243430e;
        boolean[] zArr = this.f243432g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243429d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            oq oqVar = this.f243431f;
            if (oqVar != null && zArr[3]) {
                aVar.i(3, oqVar.computeSize());
                this.f243431f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243429d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            oq oqVar2 = this.f243431f;
            return (oqVar2 == null || !zArr[3]) ? iG : iG + gl5.a.i(3, oqVar2.computeSize());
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
        if (iIntValue == 1) {
            this.f243429d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                er erVar = new er();
                if (bArr != null && bArr.length > 0) {
                    erVar.parseFrom(bArr);
                }
                linkedList.add(erVar);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            oq oqVar3 = new oq();
            if (bArr2 != null && bArr2.length > 0) {
                oqVar3.parseFrom(bArr2);
            }
            this.f243431f = oqVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
