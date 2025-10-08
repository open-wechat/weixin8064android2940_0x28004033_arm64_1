package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ic6 extends yf5 {

    /* renamed from: d */
    public int f401486d;

    /* renamed from: e */
    public String f401487e;

    /* renamed from: f */
    public int f401488f;

    /* renamed from: g */
    public final LinkedList f401489g = new LinkedList();

    /* renamed from: h */
    public kt3 f401490h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ic6)) {
            return false;
        }
        ic6 ic6Var = (ic6) fVar;
        return oy0.f.a(this.BaseResponse, ic6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f401486d), Integer.valueOf(ic6Var.f401486d)) && oy0.f.a(this.f401487e, ic6Var.f401487e) && oy0.f.a(Integer.valueOf(this.f401488f), Integer.valueOf(ic6Var.f401488f)) && oy0.f.a(this.f401489g, ic6Var.f401489g) && oy0.f.a(this.f401490h, ic6Var.f401490h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401489g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f401486d);
            String str = this.f401487e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f401488f);
            aVar.g(5, 8, linkedList);
            kt3 kt3Var = this.f401490h;
            if (kt3Var != null) {
                aVar.i(6, kt3Var.computeSize());
                this.f401490h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401486d);
            String str2 = this.f401487e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f401488f) + gl5.a.g(5, 8, linkedList);
            kt3 kt3Var2 = this.f401490h;
            return kt3Var2 != null ? iE + gl5.a.i(6, kt3Var2.computeSize()) : iE;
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
        ic6 ic6Var = (ic6) objArr[1];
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
                    ic6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ic6Var.f401486d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ic6Var.f401487e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ic6Var.f401488f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    au3 au3Var = new au3();
                    if (bArr3 != null && bArr3.length > 0) {
                        au3Var.parseFrom(bArr3);
                    }
                    ic6Var.f401489g.add(au3Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    kt3 kt3Var3 = new kt3();
                    if (bArr4 != null && bArr4.length > 0) {
                        kt3Var3.parseFrom(bArr4);
                    }
                    ic6Var.f401490h = kt3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
