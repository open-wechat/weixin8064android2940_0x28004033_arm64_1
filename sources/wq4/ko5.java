package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class ko5 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public lo5 f403317h;

    /* renamed from: d, reason: collision with root package name */
    public boolean f403313d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f403314e = false;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f403315f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f403316g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f403318i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ko5)) {
            return false;
        }
        ko5 ko5Var = (ko5) fVar;
        return oy0.f.a(Boolean.valueOf(this.f403313d), Boolean.valueOf(ko5Var.f403313d)) && oy0.f.a(Boolean.valueOf(this.f403314e), Boolean.valueOf(ko5Var.f403314e)) && oy0.f.a(this.f403315f, ko5Var.f403315f) && oy0.f.a(this.f403316g, ko5Var.f403316g) && oy0.f.a(this.f403317h, ko5Var.f403317h) && oy0.f.a(this.f403318i, ko5Var.f403318i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403318i;
        LinkedList linkedList2 = this.f403316g;
        LinkedList linkedList3 = this.f403315f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f403313d);
            aVar.a(2, this.f403314e);
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 8, linkedList2);
            lo5 lo5Var = this.f403317h;
            if (lo5Var != null) {
                aVar.i(5, lo5Var.computeSize());
                this.f403317h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f403313d) + 0 + gl5.a.a(2, this.f403314e) + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 8, linkedList2);
            lo5 lo5Var2 = this.f403317h;
            if (lo5Var2 != null) {
                iA += gl5.a.i(5, lo5Var2.computeSize());
            }
            return iA + gl5.a.g(6, 8, linkedList);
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
        ko5 ko5Var = (ko5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ko5Var.f403313d = aVar3.c(iIntValue);
                return 0;
            case 2:
                ko5Var.f403314e = aVar3.c(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    mo5 mo5Var = new mo5();
                    if (bArr2 != null && bArr2.length > 0) {
                        mo5Var.parseFrom(bArr2);
                    }
                    ko5Var.f403315f.add(mo5Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    jo5 jo5Var = new jo5();
                    if (bArr3 != null && bArr3.length > 0) {
                        jo5Var.parseFrom(bArr3);
                    }
                    ko5Var.f403316g.add(jo5Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    lo5 lo5Var3 = new lo5();
                    if (bArr4 != null && bArr4.length > 0) {
                        lo5Var3.parseFrom(bArr4);
                    }
                    ko5Var.f403317h = lo5Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    oo5 oo5Var = new oo5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oo5Var.parseFrom(bArr5);
                    }
                    ko5Var.f403318i.add(oo5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
