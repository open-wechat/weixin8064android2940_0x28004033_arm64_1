package ug1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h f372817d;

    /* renamed from: e, reason: collision with root package name */
    public h f372818e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f372819f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(this.f372817d, tVar.f372817d) && oy0.f.a(this.f372818e, tVar.f372818e) && oy0.f.a(this.f372819f, tVar.f372819f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f372819f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h hVar = this.f372817d;
            if (hVar != null) {
                aVar.i(1, hVar.computeSize());
                this.f372817d.writeFields(aVar);
            }
            h hVar2 = this.f372818e;
            if (hVar2 != null) {
                aVar.i(2, hVar2.computeSize());
                this.f372818e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            h hVar3 = this.f372817d;
            int i17 = hVar3 != null ? 0 + gl5.a.i(1, hVar3.computeSize()) : 0;
            h hVar4 = this.f372818e;
            if (hVar4 != null) {
                i17 += gl5.a.i(2, hVar4.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList);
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
        t tVar = (t) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                h hVar5 = new h();
                if (bArr2 != null && bArr2.length > 0) {
                    hVar5.parseFrom(bArr2);
                }
                tVar.f372817d = hVar5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                h hVar6 = new h();
                if (bArr3 != null && bArr3.length > 0) {
                    hVar6.parseFrom(bArr3);
                }
                tVar.f372818e = hVar6;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            u uVar = new u();
            if (bArr4 != null && bArr4.length > 0) {
                uVar.parseFrom(bArr4);
            }
            tVar.f372819f.add(uVar);
        }
        return 0;
    }
}
