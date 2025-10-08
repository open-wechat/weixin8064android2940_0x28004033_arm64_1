package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class n43 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405373d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f405374e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f405375f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f405376g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f405377h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n43)) {
            return false;
        }
        n43 n43Var = (n43) fVar;
        return oy0.f.a(this.BaseResponse, n43Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405373d), Integer.valueOf(n43Var.f405373d)) && oy0.f.a(this.f405374e, n43Var.f405374e) && oy0.f.a(this.f405375f, n43Var.f405375f) && oy0.f.a(this.f405376g, n43Var.f405376g) && oy0.f.a(this.f405377h, n43Var.f405377h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405377h;
        LinkedList linkedList2 = this.f405376g;
        LinkedList linkedList3 = this.f405374e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f405373d);
            aVar.g(3, 8, linkedList3);
            aVar.k(4, 2, this.f405375f);
            aVar.g(5, 8, linkedList2);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405373d) + gl5.a.g(3, 8, linkedList3) + gl5.a.k(4, 2, this.f405375f) + gl5.a.g(5, 8, linkedList2) + gl5.a.g(6, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            this.f405375f.clear();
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
        n43 n43Var = (n43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    n43Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                n43Var.f405373d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    uc4 uc4Var = new uc4();
                    if (bArr3 != null && bArr3.length > 0) {
                        uc4Var.parseFrom(bArr3);
                    }
                    n43Var.f405374e.add(uc4Var);
                }
                return 0;
            case 4:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList4 = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList4.add(Integer.valueOf(aVar4.f()));
                }
                n43Var.f405375f = linkedList4;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr5 = (byte[]) linkedListJ3.get(i19);
                    hl6 hl6Var = new hl6();
                    if (bArr5 != null && bArr5.length > 0) {
                        hl6Var.parseFrom(bArr5);
                    }
                    n43Var.f405376g.add(hl6Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr6 = (byte[]) linkedListJ4.get(i26);
                    sm5 sm5Var = new sm5();
                    if (bArr6 != null && bArr6.length > 0) {
                        sm5Var.parseFrom(bArr6);
                    }
                    n43Var.f405377h.add(sm5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
