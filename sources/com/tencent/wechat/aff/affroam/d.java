package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final d f202414g = new d();

    /* renamed from: d, reason: collision with root package name */
    public c f202415d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f202416e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f202417f = new boolean[3];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(this.f202415d, dVar.f202415d) && oy0.f.a(this.f202416e, dVar.f202416e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f202417f;
        LinkedList linkedList = this.f202416e;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c cVar = this.f202415d;
            if (cVar != null && zArr[1]) {
                aVar.i(1, cVar.computeSize());
                this.f202415d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            c cVar2 = this.f202415d;
            if (cVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, cVar2.computeSize());
            }
            return i17 + gl5.a.g(2, 8, linkedList);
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
                c cVar3 = new c();
                if (bArr != null && bArr.length > 0) {
                    cVar3.parseFrom(bArr);
                }
                this.f202415d = cVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            a aVar4 = new a();
            if (bArr2 != null && bArr2.length > 0) {
                aVar4.parseFrom(bArr2);
            }
            linkedList.add(aVar4);
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (d) super.parseFrom(bArr);
    }
}
