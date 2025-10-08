package com.tencent.mm.flutter.plugin.proto;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f63964d;

    /* renamed from: e, reason: collision with root package name */
    public a f63965e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f63966f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(Boolean.valueOf(this.f63964d), Boolean.valueOf(dVar.f63964d)) && oy0.f.a(this.f63965e, dVar.f63965e) && oy0.f.a(this.f63966f, dVar.f63966f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f63966f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f63964d);
            a aVar2 = this.f63965e;
            if (aVar2 != null) {
                aVar.i(2, aVar2.computeSize());
                this.f63965e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f63964d) + 0;
            a aVar3 = this.f63965e;
            if (aVar3 != null) {
                iA += gl5.a.i(2, aVar3.computeSize());
            }
            return iA + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar4 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        d dVar = (d) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dVar.f63964d = aVar5.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar5.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                a aVar6 = new a();
                if (bArr2 != null && bArr2.length > 0) {
                    aVar6.parseFrom(bArr2);
                }
                dVar.f63965e = aVar6;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar5.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            b bVar = new b();
            if (bArr3 != null && bArr3.length > 0) {
                bVar.parseFrom(bArr3);
            }
            dVar.f63966f.add(bVar);
        }
        return 0;
    }
}
