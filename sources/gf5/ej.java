package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ej extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f239672d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239673e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239674f = new boolean[3];

    static {
        new ej();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ej parseFrom(byte[] bArr) {
        return (ej) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ej)) {
            return false;
        }
        ej ejVar = (ej) fVar;
        return oy0.f.a(this.f239672d, ejVar.f239672d) && oy0.f.a(this.f239673e, ejVar.f239673e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ej();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239673e;
        LinkedList linkedList2 = this.f239672d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList2) + 0 + gl5.a.g(2, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList2.clear();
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
        boolean[] zArr = this.f239674f;
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                vg vgVar = new vg();
                if (bArr != null && bArr.length > 0) {
                    vgVar.parseFrom(bArr);
                }
                linkedList2.add(vgVar);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            dj djVar = new dj();
            if (bArr2 != null && bArr2.length > 0) {
                djVar.parseFrom(bArr2);
            }
            linkedList.add(djVar);
        }
        zArr[2] = true;
        return 0;
    }
}
