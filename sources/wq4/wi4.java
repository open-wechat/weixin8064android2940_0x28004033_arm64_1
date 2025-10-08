package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wi4 extends yf5 {

    /* renamed from: d */
    public nh5 f413448d;

    /* renamed from: e */
    public nh5 f413449e;

    /* renamed from: f */
    public int f413450f;

    /* renamed from: g */
    public int f413451g;

    /* renamed from: h */
    public int f413452h;

    /* renamed from: i */
    public final LinkedList f413453i = new LinkedList();

    /* renamed from: m */
    public int f413454m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wi4)) {
            return false;
        }
        wi4 wi4Var = (wi4) fVar;
        return oy0.f.a(this.BaseResponse, wi4Var.BaseResponse) && oy0.f.a(this.f413448d, wi4Var.f413448d) && oy0.f.a(this.f413449e, wi4Var.f413449e) && oy0.f.a(Integer.valueOf(this.f413450f), Integer.valueOf(wi4Var.f413450f)) && oy0.f.a(Integer.valueOf(this.f413451g), Integer.valueOf(wi4Var.f413451g)) && oy0.f.a(Integer.valueOf(this.f413452h), Integer.valueOf(wi4Var.f413452h)) && oy0.f.a(this.f413453i, wi4Var.f413453i) && oy0.f.a(Integer.valueOf(this.f413454m), Integer.valueOf(wi4Var.f413454m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413453i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            nh5 nh5Var = this.f413448d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f413448d.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f413449e;
            if (nh5Var2 != null) {
                aVar.i(3, nh5Var2.computeSize());
                this.f413449e.writeFields(aVar);
            }
            aVar.e(4, this.f413450f);
            aVar.e(5, this.f413451g);
            aVar.e(6, this.f413452h);
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f413454m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var3 = this.f413448d;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(2, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f413449e;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(3, nh5Var4.computeSize());
            }
            return i17 + gl5.a.e(4, this.f413450f) + gl5.a.e(5, this.f413451g) + gl5.a.e(6, this.f413452h) + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f413454m);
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
        wi4 wi4Var = (wi4) objArr[1];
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
                    wi4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var5.b(bArr3);
                    }
                    wi4Var.f413448d = nh5Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var6.b(bArr4);
                    }
                    wi4Var.f413449e = nh5Var6;
                }
                return 0;
            case 4:
                wi4Var.f413450f = aVar3.g(iIntValue);
                return 0;
            case 5:
                wi4Var.f413451g = aVar3.g(iIntValue);
                return 0;
            case 6:
                wi4Var.f413452h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    b20 b20Var = new b20();
                    if (bArr5 != null && bArr5.length > 0) {
                        b20Var.parseFrom(bArr5);
                    }
                    wi4Var.f413453i.add(b20Var);
                }
                return 0;
            case 8:
                wi4Var.f413454m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
