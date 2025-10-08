package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x23 extends yf5 {

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f413946e;

    /* renamed from: f */
    public int f413947f;

    /* renamed from: g */
    public int f413948g;

    /* renamed from: i */
    public bs5 f413950i;

    /* renamed from: m */
    public boolean f413951m;

    /* renamed from: d */
    public final LinkedList f413945d = new LinkedList();

    /* renamed from: h */
    public final LinkedList f413949h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x23)) {
            return false;
        }
        x23 x23Var = (x23) fVar;
        return oy0.f.a(this.BaseResponse, x23Var.BaseResponse) && oy0.f.a(this.f413945d, x23Var.f413945d) && oy0.f.a(this.f413946e, x23Var.f413946e) && oy0.f.a(Integer.valueOf(this.f413947f), Integer.valueOf(x23Var.f413947f)) && oy0.f.a(Integer.valueOf(this.f413948g), Integer.valueOf(x23Var.f413948g)) && oy0.f.a(this.f413949h, x23Var.f413949h) && oy0.f.a(this.f413950i, x23Var.f413950i) && oy0.f.a(Boolean.valueOf(this.f413951m), Boolean.valueOf(x23Var.f413951m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413949h;
        LinkedList linkedList2 = this.f413945d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar = this.f413946e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f413947f);
            aVar.e(5, this.f413948g);
            aVar.g(6, 8, linkedList);
            bs5 bs5Var = this.f413950i;
            if (bs5Var != null) {
                aVar.i(7, bs5Var.computeSize());
                this.f413950i.writeFields(aVar);
            }
            aVar.a(8, this.f413951m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar2 = this.f413946e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iE = i17 + gl5.a.e(4, this.f413947f) + gl5.a.e(5, this.f413948g) + gl5.a.g(6, 8, linkedList);
            bs5 bs5Var2 = this.f413950i;
            if (bs5Var2 != null) {
                iE += gl5.a.i(7, bs5Var2.computeSize());
            }
            return iE + gl5.a.a(8, this.f413951m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        x23 x23Var = (x23) objArr[1];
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
                    x23Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    gm6 gm6Var = new gm6();
                    if (bArr3 != null && bArr3.length > 0) {
                        gm6Var.parseFrom(bArr3);
                    }
                    x23Var.f413945d.add(gm6Var);
                }
                return 0;
            case 3:
                x23Var.f413946e = aVar3.d(iIntValue);
                return 0;
            case 4:
                x23Var.f413947f = aVar3.g(iIntValue);
                return 0;
            case 5:
                x23Var.f413948g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    bs5 bs5Var3 = new bs5();
                    if (bArr4 != null && bArr4.length > 0) {
                        bs5Var3.parseFrom(bArr4);
                    }
                    x23Var.f413949h.add(bs5Var3);
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    bs5 bs5Var4 = new bs5();
                    if (bArr5 != null && bArr5.length > 0) {
                        bs5Var4.parseFrom(bArr5);
                    }
                    x23Var.f413950i = bs5Var4;
                }
                return 0;
            case 8:
                x23Var.f413951m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
