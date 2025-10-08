package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class mc3 extends yf5 {

    /* renamed from: d */
    public nh5 f404833d;

    /* renamed from: e */
    public int f404834e;

    /* renamed from: f */
    public String f404835f;

    /* renamed from: g */
    public String f404836g;

    /* renamed from: h */
    public String f404837h;

    /* renamed from: i */
    public String f404838i;

    /* renamed from: m */
    public int f404839m;

    /* renamed from: n */
    public final LinkedList f404840n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mc3)) {
            return false;
        }
        mc3 mc3Var = (mc3) fVar;
        return oy0.f.a(this.BaseResponse, mc3Var.BaseResponse) && oy0.f.a(this.f404833d, mc3Var.f404833d) && oy0.f.a(Integer.valueOf(this.f404834e), Integer.valueOf(mc3Var.f404834e)) && oy0.f.a(this.f404835f, mc3Var.f404835f) && oy0.f.a(this.f404836g, mc3Var.f404836g) && oy0.f.a(this.f404837h, mc3Var.f404837h) && oy0.f.a(this.f404838i, mc3Var.f404838i) && oy0.f.a(Integer.valueOf(this.f404839m), Integer.valueOf(mc3Var.f404839m)) && oy0.f.a(this.f404840n, mc3Var.f404840n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404840n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            nh5 nh5Var = this.f404833d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f404833d.writeFields(aVar);
            }
            aVar.e(5, this.f404834e);
            String str = this.f404835f;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f404836g;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f404837h;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f404838i;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f404839m);
            aVar.g(11, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f404833d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f404834e);
            String str5 = this.f404835f;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            String str6 = this.f404836g;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            String str7 = this.f404837h;
            if (str7 != null) {
                iE += gl5.a.j(8, str7);
            }
            String str8 = this.f404838i;
            if (str8 != null) {
                iE += gl5.a.j(9, str8);
            }
            return iE + gl5.a.e(10, this.f404839m) + gl5.a.g(11, 8, linkedList);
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
        mc3 mc3Var = (mc3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                mc3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                nh5 nh5Var3 = new nh5();
                if (bArr3 != null && bArr3.length > 0) {
                    nh5Var3.b(bArr3);
                }
                mc3Var.f404833d = nh5Var3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 5:
                mc3Var.f404834e = aVar3.g(iIntValue);
                return 0;
            case 6:
                mc3Var.f404835f = aVar3.k(iIntValue);
                return 0;
            case 7:
                mc3Var.f404836g = aVar3.k(iIntValue);
                return 0;
            case 8:
                mc3Var.f404837h = aVar3.k(iIntValue);
                return 0;
            case 9:
                mc3Var.f404838i = aVar3.k(iIntValue);
                return 0;
            case 10:
                mc3Var.f404839m = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    x35 x35Var = new x35();
                    if (bArr4 != null && bArr4.length > 0) {
                        x35Var.parseFrom(bArr4);
                    }
                    mc3Var.f404840n.add(x35Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
