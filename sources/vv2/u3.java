package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u3 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public i4 f386813e;

    /* renamed from: g, reason: collision with root package name */
    public d4 f386815g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f386812d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f386814f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f386816h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) fVar;
        return oy0.f.a(this.f386812d, u3Var.f386812d) && oy0.f.a(this.f386813e, u3Var.f386813e) && oy0.f.a(this.f386814f, u3Var.f386814f) && oy0.f.a(this.f386815g, u3Var.f386815g) && oy0.f.a(this.f386816h, u3Var.f386816h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386816h;
        LinkedList linkedList2 = this.f386814f;
        LinkedList linkedList3 = this.f386812d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList3);
            i4 i4Var = this.f386813e;
            if (i4Var != null) {
                aVar.i(2, i4Var.computeSize());
                this.f386813e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList2);
            d4 d4Var = this.f386815g;
            if (d4Var != null) {
                aVar.i(4, d4Var.computeSize());
                this.f386815g.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList3) + 0;
            i4 i4Var2 = this.f386813e;
            if (i4Var2 != null) {
                iG += gl5.a.i(2, i4Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(3, 8, linkedList2);
            d4 d4Var2 = this.f386815g;
            if (d4Var2 != null) {
                iG2 += gl5.a.i(4, d4Var2.computeSize());
            }
            return iG2 + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        u3 u3Var = (u3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                d dVar = new d();
                if (bArr2 != null && bArr2.length > 0) {
                    dVar.parseFrom(bArr2);
                }
                u3Var.f386812d.add(dVar);
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                i4 i4Var3 = new i4();
                if (bArr3 != null && bArr3.length > 0) {
                    i4Var3.parseFrom(bArr3);
                }
                u3Var.f386813e = i4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                u uVar = new u();
                if (bArr4 != null && bArr4.length > 0) {
                    uVar.parseFrom(bArr4);
                }
                u3Var.f386814f.add(uVar);
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i26 = 0; i26 < size4; i26++) {
                byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                d4 d4Var3 = new d4();
                if (bArr5 != null && bArr5.length > 0) {
                    d4Var3.parseFrom(bArr5);
                }
                u3Var.f386815g = d4Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i27 = 0; i27 < size5; i27++) {
            byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
            g5 g5Var = new g5();
            if (bArr6 != null && bArr6.length > 0) {
                g5Var.parseFrom(bArr6);
            }
            u3Var.f386816h.add(g5Var);
        }
        return 0;
    }
}
