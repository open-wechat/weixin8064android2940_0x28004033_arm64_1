package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ex2 extends yf5 {

    /* renamed from: d */
    public String f398570d;

    /* renamed from: f */
    public String f398572f;

    /* renamed from: e */
    public final LinkedList f398571e = new LinkedList();

    /* renamed from: g */
    public final LinkedList f398573g = new LinkedList();

    /* renamed from: h */
    public final LinkedList f398574h = new LinkedList();

    /* renamed from: i */
    public final LinkedList f398575i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ex2)) {
            return false;
        }
        ex2 ex2Var = (ex2) fVar;
        return oy0.f.a(this.BaseResponse, ex2Var.BaseResponse) && oy0.f.a(this.f398570d, ex2Var.f398570d) && oy0.f.a(this.f398571e, ex2Var.f398571e) && oy0.f.a(this.f398572f, ex2Var.f398572f) && oy0.f.a(this.f398573g, ex2Var.f398573g) && oy0.f.a(this.f398574h, ex2Var.f398574h) && oy0.f.a(this.f398575i, ex2Var.f398575i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398575i;
        LinkedList linkedList2 = this.f398574h;
        LinkedList linkedList3 = this.f398573g;
        LinkedList linkedList4 = this.f398571e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f398570d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList4);
            String str2 = this.f398572f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 1, linkedList3);
            aVar.g(6, 1, linkedList2);
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f398570d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, linkedList4);
            String str4 = this.f398572f;
            if (str4 != null) {
                iG += gl5.a.j(4, str4);
            }
            return iG + gl5.a.g(5, 1, linkedList3) + gl5.a.g(6, 1, linkedList2) + gl5.a.g(7, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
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
        ex2 ex2Var = (ex2) objArr[1];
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
                    ex2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ex2Var.f398570d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ex2Var.f398571e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                ex2Var.f398572f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ex2Var.f398573g.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                ex2Var.f398574h.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fx2 fx2Var = new fx2();
                    if (bArr3 != null && bArr3.length > 0) {
                        fx2Var.parseFrom(bArr3);
                    }
                    ex2Var.f398575i.add(fx2Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
