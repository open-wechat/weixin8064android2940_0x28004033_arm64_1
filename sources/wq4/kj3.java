package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class kj3 extends yf5 {

    /* renamed from: d */
    public xz6 f403180d;

    /* renamed from: g */
    public int f403183g;

    /* renamed from: i */
    public v20 f403185i;

    /* renamed from: e */
    public final LinkedList f403181e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f403182f = new LinkedList();

    /* renamed from: h */
    public final LinkedList f403184h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kj3)) {
            return false;
        }
        kj3 kj3Var = (kj3) fVar;
        return oy0.f.a(this.BaseResponse, kj3Var.BaseResponse) && oy0.f.a(this.f403180d, kj3Var.f403180d) && oy0.f.a(this.f403181e, kj3Var.f403181e) && oy0.f.a(this.f403182f, kj3Var.f403182f) && oy0.f.a(Integer.valueOf(this.f403183g), Integer.valueOf(kj3Var.f403183g)) && oy0.f.a(this.f403184h, kj3Var.f403184h) && oy0.f.a(this.f403185i, kj3Var.f403185i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403184h;
        LinkedList linkedList2 = this.f403182f;
        LinkedList linkedList3 = this.f403181e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            xz6 xz6Var = this.f403180d;
            if (xz6Var != null) {
                aVar.i(2, xz6Var.computeSize());
                this.f403180d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 8, linkedList2);
            aVar.e(5, this.f403183g);
            aVar.g(6, 8, linkedList);
            v20 v20Var = this.f403185i;
            if (v20Var != null) {
                aVar.i(7, v20Var.computeSize());
                this.f403185i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xz6 xz6Var2 = this.f403180d;
            if (xz6Var2 != null) {
                i17 += gl5.a.i(2, xz6Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 8, linkedList2) + gl5.a.e(5, this.f403183g) + gl5.a.g(6, 8, linkedList);
            v20 v20Var2 = this.f403185i;
            return v20Var2 != null ? iG + gl5.a.i(7, v20Var2.computeSize()) : iG;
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
        kj3 kj3Var = (kj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    kj3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    xz6 xz6Var3 = new xz6();
                    if (bArr3 != null && bArr3.length > 0) {
                        xz6Var3.parseFrom(bArr3);
                    }
                    kj3Var.f403180d = xz6Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    l07 l07Var = new l07();
                    if (bArr4 != null && bArr4.length > 0) {
                        l07Var.parseFrom(bArr4);
                    }
                    kj3Var.f403181e.add(l07Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    l07 l07Var2 = new l07();
                    if (bArr5 != null && bArr5.length > 0) {
                        l07Var2.parseFrom(bArr5);
                    }
                    kj3Var.f403182f.add(l07Var2);
                }
                return 0;
            case 5:
                kj3Var.f403183g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    l07 l07Var3 = new l07();
                    if (bArr6 != null && bArr6.length > 0) {
                        l07Var3.parseFrom(bArr6);
                    }
                    kj3Var.f403184h.add(l07Var3);
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    v20 v20Var3 = new v20();
                    if (bArr7 != null && bArr7.length > 0) {
                        v20Var3.parseFrom(bArr7);
                    }
                    kj3Var.f403185i = v20Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
