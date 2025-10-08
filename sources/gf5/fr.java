package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fr extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public oq f240112e;

    /* renamed from: f, reason: collision with root package name */
    public oq f240113f;

    /* renamed from: g, reason: collision with root package name */
    public qq f240114g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f240111d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240115h = new boolean[5];

    static {
        new fr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fr parseFrom(byte[] bArr) {
        return (fr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fr)) {
            return false;
        }
        fr frVar = (fr) fVar;
        return oy0.f.a(this.f240111d, frVar.f240111d) && oy0.f.a(this.f240112e, frVar.f240112e) && oy0.f.a(this.f240113f, frVar.f240113f) && oy0.f.a(this.f240114g, frVar.f240114g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240111d;
        boolean[] zArr = this.f240115h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            oq oqVar = this.f240112e;
            if (oqVar != null && zArr[2]) {
                aVar.i(2, oqVar.computeSize());
                this.f240112e.writeFields(aVar);
            }
            oq oqVar2 = this.f240113f;
            if (oqVar2 != null && zArr[3]) {
                aVar.i(3, oqVar2.computeSize());
                this.f240113f.writeFields(aVar);
            }
            qq qqVar = this.f240114g;
            if (qqVar != null && zArr[4]) {
                aVar.i(4, qqVar.computeSize());
                this.f240114g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            oq oqVar3 = this.f240112e;
            if (oqVar3 != null && zArr[2]) {
                iG += gl5.a.i(2, oqVar3.computeSize());
            }
            oq oqVar4 = this.f240113f;
            if (oqVar4 != null && zArr[3]) {
                iG += gl5.a.i(3, oqVar4.computeSize());
            }
            qq qqVar2 = this.f240114g;
            return (qqVar2 == null || !zArr[4]) ? iG : iG + gl5.a.i(4, qqVar2.computeSize());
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
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                oq oqVar5 = new oq();
                if (bArr2 != null && bArr2.length > 0) {
                    oqVar5.parseFrom(bArr2);
                }
                this.f240112e = oqVar5;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                oq oqVar6 = new oq();
                if (bArr3 != null && bArr3.length > 0) {
                    oqVar6.parseFrom(bArr3);
                }
                this.f240113f = oqVar6;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
            qq qqVar3 = new qq();
            if (bArr4 != null && bArr4.length > 0) {
                qqVar3.parseFrom(bArr4);
            }
            this.f240114g = qqVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
