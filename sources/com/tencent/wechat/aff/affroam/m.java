package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public k f202494d = new k();

    /* renamed from: e, reason: collision with root package name */
    public k f202495e = new k();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f202496f = new LinkedList();

    static {
        new m();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m parseFrom(byte[] bArr) {
        return (m) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(this.f202494d, mVar.f202494d) && oy0.f.a(this.f202495e, mVar.f202495e) && oy0.f.a(this.f202496f, mVar.f202496f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202496f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            k kVar = this.f202494d;
            if (kVar != null) {
                aVar.i(1, kVar.computeSize());
                this.f202494d.writeFields(aVar);
            }
            k kVar2 = this.f202495e;
            if (kVar2 != null) {
                aVar.i(2, kVar2.computeSize());
                this.f202495e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            k kVar3 = this.f202494d;
            int i17 = kVar3 != null ? 0 + gl5.a.i(1, kVar3.computeSize()) : 0;
            k kVar4 = this.f202495e;
            if (kVar4 != null) {
                i17 += gl5.a.i(2, kVar4.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList);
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
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                k kVar5 = new k();
                if (bArr != null && bArr.length > 0) {
                    kVar5.parseFrom(bArr);
                }
                this.f202494d = kVar5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                k kVar6 = new k();
                if (bArr2 != null && bArr2.length > 0) {
                    kVar6.parseFrom(bArr2);
                }
                this.f202495e = kVar6;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            l lVar = new l();
            if (bArr3 != null && bArr3.length > 0) {
                lVar.parseFrom(bArr3);
            }
            linkedList.add(lVar);
        }
        return 0;
    }
}
